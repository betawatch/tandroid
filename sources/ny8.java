// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ny8 extends wj2 implements zr7 {
    public final a A0;
    public boolean B0;
    public boolean C0;
    public final lc9 D0;
    public final my8 E0;
    public long F0;
    public TLRPC.ChatFull G0;
    public final jy8 H0;
    public boolean I0;
    public boolean J0;
    public final boolean K0;
    public cr5 L0;
    public final int M0;
    Path N0;
    public final RectF O0;
    public final float[] P0;
    public cr5 Q0;
    public cr5 R0;
    public ijc S0;
    public hg7 T0;
    public final ArrayList U0;
    public final ArrayList V0;
    public final ArrayList W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public int d1;
    public final SparseArray e1;
    public boolean f1;
    public boolean g1;
    public boolean h1;
    public hj8 i1;
    public boolean j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public fy8 q1;
    public cr5 r1;
    public cr5 s1;
    public final PointF y0;
    public final int z0;

    public ny8(Context context, long j, a aVar, hv8 hv8Var, qv8 qv8Var, jy8 jy8Var, fy8 fy8Var) {
        super(context);
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i = xgc.t0;
        this.M0 = i;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        this.q1 = fy8Var;
        byte b = 0;
        setPadding(0, 0, 0, fy8Var == null ? 0 : fy8Var.n);
        if (fy8Var != null) {
            fy8Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.K0 = true;
        this.F0 = j;
        this.D0 = hv8Var;
        this.A0 = aVar;
        my8 my8Var = new my8(this, getContext(), qv8Var);
        this.E0 = my8Var;
        setAdapter((vj2) my8Var);
        this.z0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.H0 = jy8Var;
        b(new hy8((rv8) this));
        ds7.f(i).b(this, ds7.b0);
        ds7.f(i).b(this, ds7.Y1);
        ds7.f(i).b(this, ds7.X1);
        ds7.f(i).b(this, ds7.c0);
        ds7.f(i).b(this, ds7.f3);
        hg7 U0 = yg7.s1(i).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.c(new fg7(U0, b));
    }

    public final void A(cr5 cr5Var, cr5 cr5Var2) {
        this.Q0 = cr5Var;
        this.V0.add(0, null);
        this.U0.add(0, null);
        this.Y0.add(0, cr5Var);
        this.Z0.add(0, cr5Var2);
        this.a1.add(0, null);
        this.X0.add(0, null);
        this.W0.add(0, null);
        this.b1.add(0, -1);
        this.c1.add(0, Float.valueOf(0.0f));
        this.E0.g();
        L();
        this.r1 = cr5Var;
        this.s1 = cr5Var2;
    }

    public final void B(float f, int i) {
        int i2 = this.k1;
        float f2 = 0.0f;
        if (i2 >= 0 || this.l1 >= 0) {
            if (i2 < 0) {
                i2 = this.l1;
            }
            int k = this.E0.k(i);
            if (this.j1) {
                k--;
            }
            float f3 = k == i2 ? 1.0f - f : (getRealCount() <= 0 || (k + (-1)) % getRealCount() != i2) ? (getRealCount() <= 0 || (k + 1) % getRealCount() != i2) ? 0.0f : (1.0f - f) + 1.0f : (1.0f - f) - 1.0f;
            if (f3 > 1.0f) {
                f3 = 2.0f - f3;
            }
            f2 = Utilities.i(f3, 1.0f, 0.0f);
        }
        setCustomAvatarProgress(f2);
    }

    public final cr5 C(cr5 cr5Var, cr5 cr5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (cr5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.Z0 : this.Y0;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cr5 cr5Var3 = (cr5) arrayList.get(i2);
                if (cr5Var3 != null && (tL_fileLocationToBeDeprecated = cr5Var3.f) != null) {
                    int i3 = cr5Var3.a;
                    if (i3 == cr5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = cr5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (cr5) this.X0.get(i2);
                        }
                    }
                    if (i3 == cr5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = cr5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (cr5) this.X0.get(i2);
                        }
                    } else {
                        continue;
                    }
                }
            }
            i++;
        }
        return null;
    }

    public final cr5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Y0;
        if (i >= arrayList.size()) {
            return null;
        }
        cr5 cr5Var = (cr5) this.X0.get(i);
        return cr5Var != null ? cr5Var : (cr5) arrayList.get(i);
    }

    public final View E(int i) {
        my8 my8Var = this.E0;
        if (my8Var == null) {
            return null;
        }
        ArrayList arrayList = my8Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        ky8 ky8Var = (ky8) arrayList.get(i);
        ly8 ly8Var = ky8Var.b;
        return ly8Var == null ? ky8Var.c : ly8Var;
    }

    public final TLRPC.Photo F(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.W0;
        if (i < arrayList.size()) {
            return (TLRPC.Photo) arrayList.get(i);
        }
        return null;
    }

    public final cr5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Y0;
        if (i < arrayList.size()) {
            return (cr5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(ijc ijcVar, cr5 cr5Var, cr5 cr5Var2, boolean z) {
        hg7 hg7Var;
        hg7 hg7Var2;
        if (cr5Var != null && cr5Var2 != null && this.d1 == 0) {
            cr5 cr5Var3 = this.Q0;
            ArrayList arrayList = this.Y0;
            if (cr5Var3 == null || cr5Var3.f.local_id != cr5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                my8 my8Var = this.E0;
                if (!isEmpty) {
                    this.Q0 = cr5Var;
                    if (z && (hg7Var2 = this.T0) != null) {
                        hg7Var2.f();
                        this.T0.b(getCurrentItem() - (my8Var != null ? my8Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (hg7Var = this.T0) != null) {
                    hg7Var.f();
                    this.T0.b(getCurrentItem() - (my8Var != null ? my8Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.Q0 = cr5Var;
                this.R0 = cr5Var2;
                this.S0 = ijcVar;
                this.V0.add(null);
                this.U0.add(null);
                arrayList.add(cr5Var);
                this.Z0.add(cr5Var2);
                this.a1.add(ijcVar);
                this.X0.add(null);
                this.W0.add(null);
                this.b1.add(-1);
                this.c1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.j1) {
            if (realPosition == 0) {
                return false;
            }
            realPosition--;
        }
        if (realPosition < 0) {
            return false;
        }
        ArrayList arrayList = this.X0;
        return realPosition < arrayList.size() && arrayList.get(realPosition) != null;
    }

    public final boolean J() {
        af0 currentItemView;
        if (this.X0.get(this.j1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        sm m = currentItemView.getImageReceiver().m();
        return m == null || !m.s();
    }

    public final void K() {
        this.q1 = null;
        int i = this.M0;
        ds7.f(i).n(this, ds7.b0);
        ds7.f(i).n(this, ds7.Y1);
        ds7 f = ds7.f(i);
        int i2 = ds7.X1;
        f.n(this, i2);
        ds7.f(i).n(this, i2);
        ds7.f(i).n(this, ds7.c0);
        ds7.f(i).n(this, ds7.f3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof af0) {
                af0 af0Var = (af0) childAt;
                if (af0Var.getImageReceiver().n0 != null) {
                    Drawable t = af0Var.getImageReceiver().t();
                    if (t instanceof sm) {
                        ((sm) t).w(af0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.E0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.F0 == j && !z) {
            L();
            return;
        }
        this.g1 = true;
        this.U0.clear();
        this.V0.clear();
        this.W0.clear();
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.b1.clear();
        this.c1.clear();
        this.E0.g();
        x(0, false);
        this.p1 = 0;
        this.L0 = null;
        this.Q0 = null;
        this.F0 = j;
        hg7 U0 = yg7.s1(this.M0).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.c(new fg7(U0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.n1 = i;
        this.o1 = i2;
        my8 my8Var = this.E0;
        if (my8Var != null) {
            ArrayList arrayList = my8Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ky8) arrayList.get(i3)).c != null) {
                    iy8 iy8Var = ((ky8) arrayList.get(i3)).c;
                    int i4 = this.n1;
                    int i5 = this.o1;
                    iy8Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(cr5 cr5Var, float f) {
        if (cr5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.Y0;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == cr5Var) {
                    this.c1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.e1;
                    if (sparseArray.get(i) != null) {
                        ((RadialProgress2) sparseArray.get(i)).o(true, f);
                    }
                } else {
                    i++;
                }
            }
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                getChildAt(i2).invalidate();
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hg7 hg7Var;
        TLRPC.User user;
        ArrayList arrayList;
        cr5 cr5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        cr5 cr5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        boolean z3;
        TLRPC.User user2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = ds7.f3;
        ArrayList arrayList5 = this.V0;
        ArrayList arrayList6 = this.U0;
        if (i != i6) {
            int i7 = ds7.Y1;
            SparseArray sparseArray = this.e1;
            if (i == i7) {
                String str = (String) objArr[0];
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    String str2 = (String) arrayList6.get(i8);
                    if (str2 == null) {
                        str2 = (String) arrayList5.get(i8);
                    }
                    if (str2 != null && TextUtils.equals(str, str2)) {
                        RadialProgress2 radialProgress2 = (RadialProgress2) sparseArray.get(i8);
                        if (radialProgress2 != null) {
                            radialProgress2.o(true, 1.0f);
                        }
                        invalidate();
                    }
                }
                return;
            }
            if (i != ds7.X1) {
                if (i == ds7.c0 && this.d1 == 0 && (hg7Var = this.T0) != null) {
                    hg7Var.f();
                    hg7 hg7Var2 = this.T0;
                    int currentItem = getCurrentItem();
                    my8 my8Var = this.E0;
                    hg7Var2.b(currentItem - (my8Var != null ? my8Var.j() : 0), true);
                    return;
                }
                return;
            }
            String str3 = (String) objArr[0];
            for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                String str4 = (String) arrayList6.get(i9);
                if (str4 == null) {
                    str4 = (String) arrayList5.get(i9);
                }
                if (str4 != null && TextUtils.equals(str3, str4)) {
                    RadialProgress2 radialProgress22 = (RadialProgress2) sparseArray.get(i9);
                    if (radialProgress22 != null) {
                        radialProgress22.o(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
                    }
                    invalidate();
                }
            }
            return;
        }
        hg7 hg7Var3 = (hg7) objArr[0];
        if (this.T0 == hg7Var3) {
            ArrayList arrayList7 = new ArrayList(hg7Var3.b);
            if (arrayList7.isEmpty() && hg7Var3.c) {
                return;
            }
            this.k1 = -1;
            this.l1 = -1;
            int i10 = this.M0;
            TLRPC.User X1 = yg7.s1(i10).X1(Long.valueOf(this.F0));
            TLRPC.UserFull Y1 = yg7.s1(i10).Y1(this.F0);
            if (Y1 != null && (photo = Y1.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.k1 = 0;
            }
            if (X1 != null && X1.self && lhc.s(Y1)) {
                arrayList7.add(Y1.fallback_photo);
                this.l1 = arrayList7.size() - 1;
            }
            arrayList5.clear();
            arrayList6.clear();
            ArrayList arrayList8 = this.Y0;
            arrayList8.clear();
            ArrayList arrayList9 = this.X0;
            arrayList9.clear();
            ArrayList arrayList10 = this.Z0;
            arrayList10.clear();
            ArrayList arrayList11 = this.a1;
            arrayList11.clear();
            ArrayList arrayList12 = this.W0;
            arrayList12.clear();
            ArrayList arrayList13 = this.b1;
            arrayList13.clear();
            ArrayList arrayList14 = this.c1;
            arrayList14.clear();
            if (uh3.y(this.F0)) {
                TLRPC.Chat M0 = yg7.s1(i10).M0(Long.valueOf(-this.F0));
                cr5Var = cr5.m(i10, 0, M0);
                arrayList = arrayList8;
                if (cr5Var != null) {
                    arrayList.add(cr5Var);
                    user = X1;
                    arrayList10.add(cr5.m(i10, 1, M0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    TLRPC.ChatFull chatFull = this.G0;
                    if (chatFull == null || !pe4.W(cr5Var.f, chatFull.chat_photo)) {
                        z5 = false;
                        arrayList12.add(null);
                        arrayList6.add(null);
                        arrayList9.add(null);
                    } else {
                        arrayList12.add(this.G0.chat_photo);
                        if (this.G0.chat_photo.video_sizes.isEmpty()) {
                            z5 = false;
                            arrayList9.add(null);
                            arrayList6.add(null);
                        } else {
                            TLRPC.VideoSize y = pe4.y(1000, this.G0.chat_photo.video_sizes);
                            arrayList9.add(cr5.j(y, this.G0.chat_photo));
                            z5 = false;
                            arrayList6.add(pe4.s(null, y));
                        }
                    }
                    arrayList13.add(num2);
                    arrayList14.add(z5);
                } else {
                    user = X1;
                }
            } else {
                user = X1;
                arrayList = arrayList8;
                cr5Var = null;
            }
            int i11 = 0;
            while (true) {
                int size = arrayList7.size();
                i3 = i10;
                z = this.K0;
                if (i11 >= size) {
                    break;
                }
                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i11);
                if (photo2 == null || (photo2 instanceof TLRPC.TL_photoEmpty) || (arrayList4 = photo2.sizes) == null) {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    arrayList3 = arrayList14;
                    cr5Var2 = cr5Var;
                    num = num2;
                    arrayList12.add(null);
                    arrayList.add(null);
                    arrayList10.add(null);
                    arrayList11.add(null);
                    arrayList5.add(null);
                    arrayList9.add(null);
                    arrayList6.add(null);
                    arrayList13.add(num);
                    arrayList3.add(null);
                } else {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    ArrayList arrayList15 = arrayList14;
                    TLRPC.PhotoSize x = pe4.x(arrayList4, 50, false, null, false);
                    int size2 = photo2.sizes.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = photo2.sizes.get(i12);
                        TLRPC.PhotoSize photoSize2 = x;
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            x = photoSize;
                            break;
                        } else {
                            i12++;
                            x = photoSize2;
                        }
                    }
                    if (cr5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = cr5Var.f;
                                cr5Var2 = cr5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, cr5.j(pe4.y(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        cr5Var = cr5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                cr5Var2 = cr5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            cr5Var = cr5Var2;
                        }
                    }
                    cr5Var2 = cr5Var;
                    num = num2;
                    TLRPC.PhotoSize x2 = pe4.x(photo2.sizes, 640, false, null, false);
                    if (x2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = x2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        cr5 i17 = cr5.i(x2, photo2);
                        if (i17 != null) {
                            cr5 cr5Var3 = this.Q0;
                            if (cr5Var3 == null || cr5Var3.s != i17.s || z || this.F0 == xgc.h(i3).e()) {
                                TLRPC.User user3 = user;
                                arrayList.add(i17);
                                arrayList5.add(pe4.s(null, x instanceof TLRPC.TL_photoStrippedSize ? x2 : x));
                                arrayList10.add(cr5.i(x, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    user = user3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    TLRPC.VideoSize y2 = pe4.y(1000, photo2.video_sizes);
                                    TLRPC.VideoSize T = pe4.T(photo2);
                                    if (T != null) {
                                        user = user3;
                                        arrayList11.add(new ijc(T, user3 != null && user3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user = user3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(cr5.j(y2, photo2));
                                        arrayList6.add(pe4.s(null, y2));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(x2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.Q0);
                                cr5 cr5Var4 = this.R0;
                                if (cr5Var4 == null) {
                                    cr5Var4 = cr5.i(x, photo2);
                                }
                                arrayList10.add(cr5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    user2 = user;
                                    z4 = false;
                                    arrayList11.add(this.S0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    TLRPC.VideoSize y3 = pe4.y(1000, photo2.video_sizes);
                                    TLRPC.VideoSize T2 = pe4.T(photo2);
                                    if (T2 != null) {
                                        user2 = user;
                                        arrayList11.add(new ijc(T2, user != null && user2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user2 = user;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(cr5.j(y3, photo2));
                                        arrayList6.add(pe4.s(null, y3));
                                    }
                                }
                                arrayList12.add(z4);
                                arrayList13.add(num);
                                arrayList3 = arrayList15;
                                arrayList3.add(z4);
                                user = user2;
                            }
                        }
                    }
                    arrayList3 = arrayList15;
                }
                i11 = i4 + 1;
                arrayList14 = arrayList3;
                num2 = num;
                i10 = i3;
                arrayList7 = arrayList2;
                cr5Var = cr5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i18 = 0;
                while (true) {
                    if (i18 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    pe4.H(i3).X((cr5) arrayList10.get(i18 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                    i18++;
                }
            }
            getAdapter().g();
            boolean z6 = this.I0;
            if (z) {
                if (!z6 || this.g1) {
                    L();
                }
            } else if (!z6 || this.g1) {
                L();
                getAdapter().g();
                B(0.0f, getRealPosition());
            }
            if (this.l1 >= 0 || this.k1 >= 0) {
                z2 = false;
            } else {
                z2 = false;
                B(0.0f, 0);
            }
            this.g1 = z2;
            jy8 jy8Var = this.H0;
            if (jy8Var != null) {
                jy8Var.c();
            }
            cr5 cr5Var5 = this.r1;
            if (cr5Var5 != null) {
                A(cr5Var5, this.s1);
            }
        }
    }

    public fy8 getBlurDrawer() {
        return this.q1;
    }

    public float getCurrentItemProgress() {
        sm m;
        af0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (m = currentItemView.getImageReceiver().m()) == null) {
            return 0.0f;
        }
        return m.n();
    }

    public af0 getCurrentItemView() {
        my8 my8Var = this.E0;
        if (my8Var == null) {
            return null;
        }
        ArrayList arrayList = my8Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ky8) arrayList.get(getCurrentItem())).c;
    }

    public long getDialogId() {
        return this.F0;
    }

    public int getRealCount() {
        int size = this.W0.size();
        return this.j1 ? size + 1 : size;
    }

    public int getRealPosition() {
        return this.E0.k(getCurrentItem());
    }

    @Override // foc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.D0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // foc, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        fy8 fy8Var = this.q1;
        if (fy8Var != null) {
            fy8Var.setTranslationY(getHeight() - this.q1.getMeasuredHeight());
        }
    }

    @Override // foc, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        fy8 fy8Var = this.q1;
        if (fy8Var != null) {
            fy8Var.H = true;
            fy8Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // foc, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        my8 my8Var = this.E0;
        if (my8Var != null) {
            lc9 lc9Var = this.D0;
            if (lc9Var.getScrollState() != 0 && !this.B0 && this.C0) {
                this.C0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            hj8 hj8Var = this.i1;
            jy8 jy8Var = this.H0;
            if (hj8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.J0) {
                    hj8 hj8Var2 = this.i1;
                    if (!hj8Var2.n) {
                        hj8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.i1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.J0) {
                        this.J0 = true;
                        if (jy8Var != null) {
                            jy8Var.a();
                        }
                    }
                    return true;
                }
            }
            PointF pointF = this.y0;
            if (action == 0) {
                this.B0 = true;
                this.C0 = true;
                this.I0 = true;
                pointF.set(motionEvent.getX(), motionEvent.getY());
                if (my8Var.c.size() > 1 && jy8Var != null) {
                    jy8Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.J0 = false;
            } else if (action == 1) {
                if (!this.J0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = my8Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < my8Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (jy8Var != null) {
                            jy8Var.a();
                        }
                        x(i, false);
                    }
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - pointF.x;
                float y = motionEvent.getY() - pointF.y;
                float abs = Math.abs(y);
                float f = this.z0;
                boolean z = abs >= f || Math.abs(x) >= f;
                if (z) {
                    this.J0 = true;
                    if (jy8Var != null) {
                        jy8Var.a();
                    }
                }
                if (this.C0) {
                    if (this.B0) {
                        if (z) {
                            if (Math.abs(y) > Math.abs(x)) {
                                this.C0 = false;
                                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                obtain2.setAction(3);
                                super.onTouchEvent(obtain2);
                                obtain2.recycle();
                            } else {
                                this.B0 = false;
                                MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                                obtain3.setAction(3);
                                lc9Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.B0 ? lc9Var.onTouchEvent(motionEvent) : false;
            if (this.C0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
            if (action == 1 || action == 3) {
                this.B0 = false;
                this.C0 = false;
            }
            return onTouchEvent;
        }
        return false;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        fy8 fy8Var = this.q1;
        if (fy8Var != null) {
            fy8Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(sm smVar) {
        my8 my8Var;
        if (smVar == null || (my8Var = this.E0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof af0) && my8Var.k(my8Var.d.indexOf(childAt)) == 0) {
                af0 af0Var = (af0) childAt;
                sm m = af0Var.getImageReceiver().m();
                if (m != smVar) {
                    if (m != null) {
                        m.w(af0Var);
                    }
                    af0Var.setImageDrawable(smVar);
                    smVar.f(this);
                    smVar.S = true;
                }
            }
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.G0 = chatFull;
        ArrayList arrayList = this.W0;
        if (arrayList.isEmpty() || arrayList.get(0) != null || this.G0 == null) {
            return;
        }
        ArrayList arrayList2 = this.Y0;
        if (arrayList2.get(0) == null || !pe4.W(((cr5) arrayList2.get(0)).f, this.G0.chat_photo)) {
            return;
        }
        arrayList.set(0, this.G0.chat_photo);
        boolean isEmpty = this.G0.chat_photo.video_sizes.isEmpty();
        ArrayList arrayList3 = this.U0;
        ArrayList arrayList4 = this.X0;
        if (isEmpty) {
            arrayList4.set(0, null);
            arrayList3.add(0, null);
        } else {
            TLRPC.VideoSize y = pe4.y(1000, this.G0.chat_photo.video_sizes);
            arrayList4.set(0, cr5.j(y, this.G0.chat_photo));
            arrayList3.set(0, pe4.s(null, y));
            jy8 jy8Var = this.H0;
            if (jy8Var != null) {
                jy8Var.c();
            }
        }
        this.c1.set(0, null);
        this.E0.g();
    }

    public void setCreateThumbFromParent(boolean z) {
        this.f1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.j1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.m1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.h1 = z;
    }

    public void setParentAvatarImage(af0 af0Var) {
        my8 my8Var = this.E0;
        if (my8Var != null) {
            my8Var.g = af0Var;
        }
    }

    public void setPinchToZoomHelper(hj8 hj8Var) {
        this.i1 = hj8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        fy8 fy8Var = this.q1;
        if (fy8Var != null) {
            fy8Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public ny8(Activity activity, a aVar, lc9 lc9Var, pc0 pc0Var) {
        super(activity);
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i = xgc.t0;
        this.M0 = i;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        setOffscreenPageLimit(2);
        this.q1 = null;
        this.K0 = false;
        this.D0 = lc9Var;
        ConnectionsManager.generateClassGuid();
        this.A0 = aVar;
        this.z0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.H0 = pc0Var;
        b(new gy8(this));
        my8 my8Var = new my8(this, getContext(), null);
        this.E0 = my8Var;
        setAdapter((vj2) my8Var);
        ds7.f(i).b(this, ds7.b0);
        ds7.f(i).b(this, ds7.Y1);
        ds7.f(i).b(this, ds7.X1);
        ds7.f(i).b(this, ds7.c0);
        ds7.f(i).b(this, ds7.f3);
        this.T0 = null;
    }
}
