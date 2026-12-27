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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class m99 extends om2 implements m28 {
    public final PointF B0;
    public final int C0;
    public final a D0;
    public boolean E0;
    public boolean F0;
    public final pn9 G0;
    public final l99 H0;
    public long I0;
    public TLRPC.ChatFull J0;
    public final i99 K0;
    public boolean L0;
    public boolean M0;
    public final boolean N0;
    public mz5 O0;
    public final int P0;
    Path Q0;
    public final RectF R0;
    public final float[] S0;
    public mz5 T0;
    public mz5 U0;
    public xge V0;
    public fp7 W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public final ArrayList d1;
    public final ArrayList e1;
    public final ArrayList f1;
    public int g1;
    public final SparseArray h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public yt8 l1;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public e99 t1;
    public mz5 u1;
    public mz5 v1;

    public m99(Context context, long j, a aVar, d69 d69Var, o69 o69Var, i99 i99Var, e99 e99Var) {
        super(context);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = aee.w0;
        this.P0 = i;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        this.t1 = e99Var;
        byte b = 0;
        setPadding(0, 0, 0, e99Var == null ? 0 : e99Var.n);
        if (e99Var != null) {
            e99Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.N0 = true;
        this.I0 = j;
        this.G0 = d69Var;
        this.D0 = aVar;
        l99 l99Var = new l99(this, getContext(), o69Var);
        this.H0 = l99Var;
        setAdapter((nm2) l99Var);
        this.C0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.K0 = i99Var;
        b(new g99((p69) this));
        q28.f(i).b(this, q28.d0);
        q28.f(i).b(this, q28.a2);
        q28.f(i).b(this, q28.Z1);
        q28.f(i).b(this, q28.e0);
        q28.f(i).b(this, q28.k3);
        fp7 W0 = wp7.w1(i).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new dp7(W0, b));
    }

    public final void A(mz5 mz5Var, mz5 mz5Var2) {
        this.T0 = mz5Var;
        this.Y0.add(0, null);
        this.X0.add(0, null);
        this.b1.add(0, mz5Var);
        this.c1.add(0, mz5Var2);
        this.d1.add(0, null);
        this.a1.add(0, null);
        this.Z0.add(0, null);
        this.e1.add(0, -1);
        this.f1.add(0, Float.valueOf(0.0f));
        this.H0.g();
        L();
        this.u1 = mz5Var;
        this.v1 = mz5Var2;
    }

    public final void B(float f, int i) {
        int i2 = this.n1;
        float f2 = 0.0f;
        if (i2 >= 0 || this.o1 >= 0) {
            if (i2 < 0) {
                i2 = this.o1;
            }
            int k = this.H0.k(i);
            if (this.m1) {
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

    public final mz5 C(mz5 mz5Var, mz5 mz5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (mz5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.c1 : this.b1;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mz5 mz5Var3 = (mz5) arrayList.get(i2);
                if (mz5Var3 != null && (tL_fileLocationToBeDeprecated = mz5Var3.f) != null) {
                    int i3 = mz5Var3.a;
                    if (i3 == mz5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = mz5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (mz5) this.a1.get(i2);
                        }
                    }
                    if (i3 == mz5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = mz5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (mz5) this.a1.get(i2);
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

    public final mz5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i >= arrayList.size()) {
            return null;
        }
        mz5 mz5Var = (mz5) this.a1.get(i);
        return mz5Var != null ? mz5Var : (mz5) arrayList.get(i);
    }

    public final View E(int i) {
        l99 l99Var = this.H0;
        if (l99Var == null) {
            return null;
        }
        ArrayList arrayList = l99Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        j99 j99Var = (j99) arrayList.get(i);
        k99 k99Var = j99Var.b;
        return k99Var == null ? j99Var.c : k99Var;
    }

    public final TLRPC.Photo F(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Z0;
        if (i < arrayList.size()) {
            return (TLRPC.Photo) arrayList.get(i);
        }
        return null;
    }

    public final mz5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i < arrayList.size()) {
            return (mz5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(xge xgeVar, mz5 mz5Var, mz5 mz5Var2, boolean z) {
        fp7 fp7Var;
        fp7 fp7Var2;
        if (mz5Var != null && mz5Var2 != null && this.g1 == 0) {
            mz5 mz5Var3 = this.T0;
            ArrayList arrayList = this.b1;
            if (mz5Var3 == null || mz5Var3.f.local_id != mz5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                l99 l99Var = this.H0;
                if (!isEmpty) {
                    this.T0 = mz5Var;
                    if (z && (fp7Var2 = this.W0) != null) {
                        fp7Var2.f();
                        this.W0.b(getCurrentItem() - (l99Var != null ? l99Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (fp7Var = this.W0) != null) {
                    fp7Var.f();
                    this.W0.b(getCurrentItem() - (l99Var != null ? l99Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.T0 = mz5Var;
                this.U0 = mz5Var2;
                this.V0 = xgeVar;
                this.Y0.add(null);
                this.X0.add(null);
                arrayList.add(mz5Var);
                this.c1.add(mz5Var2);
                this.d1.add(xgeVar);
                this.a1.add(null);
                this.Z0.add(null);
                this.e1.add(-1);
                this.f1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.m1) {
            if (realPosition == 0) {
                return false;
            }
            realPosition--;
        }
        if (realPosition < 0) {
            return false;
        }
        ArrayList arrayList = this.a1;
        return realPosition < arrayList.size() && arrayList.get(realPosition) != null;
    }

    public final boolean J() {
        vg0 currentItemView;
        if (this.a1.get(this.m1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        fo l = currentItemView.getImageReceiver().l();
        return l == null || !l.s();
    }

    public final void K() {
        this.t1 = null;
        int i = this.P0;
        q28.f(i).n(this, q28.d0);
        q28.f(i).n(this, q28.a2);
        q28 f = q28.f(i);
        int i2 = q28.Z1;
        f.n(this, i2);
        q28.f(i).n(this, i2);
        q28.f(i).n(this, q28.e0);
        q28.f(i).n(this, q28.k3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof vg0) {
                vg0 vg0Var = (vg0) childAt;
                if (vg0Var.getImageReceiver().q0 != null) {
                    Drawable s = vg0Var.getImageReceiver().s();
                    if (s instanceof fo) {
                        ((fo) s).w(vg0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.H0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.I0 == j && !z) {
            L();
            return;
        }
        this.j1 = true;
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.a1.clear();
        this.b1.clear();
        this.c1.clear();
        this.e1.clear();
        this.f1.clear();
        this.H0.g();
        x(0, false);
        this.s1 = 0;
        this.O0 = null;
        this.T0 = null;
        this.I0 = j;
        fp7 W0 = wp7.w1(this.P0).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new dp7(W0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        l99 l99Var = this.H0;
        if (l99Var != null) {
            ArrayList arrayList = l99Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((j99) arrayList.get(i3)).c != null) {
                    h99 h99Var = ((j99) arrayList.get(i3)).c;
                    int i4 = this.q1;
                    int i5 = this.r1;
                    h99Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(mz5 mz5Var, float f) {
        if (mz5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b1;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == mz5Var) {
                    this.f1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.h1;
                    if (sparseArray.get(i) != null) {
                        ((RadialProgress2) sparseArray.get(i)).n(true, f);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fp7 fp7Var;
        TLRPC.User user;
        ArrayList arrayList;
        mz5 mz5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        mz5 mz5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        boolean z3;
        TLRPC.User user2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = q28.k3;
        ArrayList arrayList5 = this.Y0;
        ArrayList arrayList6 = this.X0;
        if (i != i6) {
            int i7 = q28.a2;
            SparseArray sparseArray = this.h1;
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
                            radialProgress2.n(true, 1.0f);
                        }
                        invalidate();
                    }
                }
                return;
            }
            if (i != q28.Z1) {
                if (i == q28.e0 && this.g1 == 0 && (fp7Var = this.W0) != null) {
                    fp7Var.f();
                    fp7 fp7Var2 = this.W0;
                    int currentItem = getCurrentItem();
                    l99 l99Var = this.H0;
                    fp7Var2.b(currentItem - (l99Var != null ? l99Var.j() : 0), true);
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
                        radialProgress22.n(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
                    }
                    invalidate();
                }
            }
            return;
        }
        fp7 fp7Var3 = (fp7) objArr[0];
        if (this.W0 == fp7Var3) {
            ArrayList arrayList7 = new ArrayList(fp7Var3.b);
            if (arrayList7.isEmpty() && fp7Var3.c) {
                return;
            }
            this.n1 = -1;
            this.o1 = -1;
            int i10 = this.P0;
            TLRPC.User b2 = wp7.w1(i10).b2(Long.valueOf(this.I0));
            TLRPC.UserFull c2 = wp7.w1(i10).c2(this.I0);
            if (c2 != null && (photo = c2.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.n1 = 0;
            }
            if (b2 != null && b2.self && nee.s(c2)) {
                arrayList7.add(c2.fallback_photo);
                this.o1 = arrayList7.size() - 1;
            }
            arrayList5.clear();
            arrayList6.clear();
            ArrayList arrayList8 = this.b1;
            arrayList8.clear();
            ArrayList arrayList9 = this.a1;
            arrayList9.clear();
            ArrayList arrayList10 = this.c1;
            arrayList10.clear();
            ArrayList arrayList11 = this.d1;
            arrayList11.clear();
            ArrayList arrayList12 = this.Z0;
            arrayList12.clear();
            ArrayList arrayList13 = this.e1;
            arrayList13.clear();
            ArrayList arrayList14 = this.f1;
            arrayList14.clear();
            if (cm3.y(this.I0)) {
                TLRPC.Chat O0 = wp7.w1(i10).O0(Long.valueOf(-this.I0));
                mz5Var = mz5.m(i10, 0, O0);
                arrayList = arrayList8;
                if (mz5Var != null) {
                    arrayList.add(mz5Var);
                    user = b2;
                    arrayList10.add(mz5.m(i10, 1, O0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    TLRPC.ChatFull chatFull = this.J0;
                    if (chatFull == null || !gk4.X(mz5Var.f, chatFull.chat_photo)) {
                        z5 = false;
                        arrayList12.add(null);
                        arrayList6.add(null);
                        arrayList9.add(null);
                    } else {
                        arrayList12.add(this.J0.chat_photo);
                        if (this.J0.chat_photo.video_sizes.isEmpty()) {
                            z5 = false;
                            arrayList9.add(null);
                            arrayList6.add(null);
                        } else {
                            TLRPC.VideoSize z6 = gk4.z(1000, this.J0.chat_photo.video_sizes);
                            arrayList9.add(mz5.j(z6, this.J0.chat_photo));
                            z5 = false;
                            arrayList6.add(gk4.t(null, z6));
                        }
                    }
                    arrayList13.add(num2);
                    arrayList14.add(z5);
                } else {
                    user = b2;
                }
            } else {
                user = b2;
                arrayList = arrayList8;
                mz5Var = null;
            }
            int i11 = 0;
            while (true) {
                int size = arrayList7.size();
                i3 = i10;
                z = this.N0;
                if (i11 >= size) {
                    break;
                }
                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i11);
                if (photo2 == null || (photo2 instanceof TLRPC.TL_photoEmpty) || (arrayList4 = photo2.sizes) == null) {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    arrayList3 = arrayList14;
                    mz5Var2 = mz5Var;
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
                    TLRPC.PhotoSize y = gk4.y(arrayList4, 50, false, null, false);
                    int size2 = photo2.sizes.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = photo2.sizes.get(i12);
                        TLRPC.PhotoSize photoSize2 = y;
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            y = photoSize;
                            break;
                        } else {
                            i12++;
                            y = photoSize2;
                        }
                    }
                    if (mz5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mz5Var.f;
                                mz5Var2 = mz5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, mz5.j(gk4.z(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        mz5Var = mz5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                mz5Var2 = mz5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            mz5Var = mz5Var2;
                        }
                    }
                    mz5Var2 = mz5Var;
                    num = num2;
                    TLRPC.PhotoSize y2 = gk4.y(photo2.sizes, 640, false, null, false);
                    if (y2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = y2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        mz5 i17 = mz5.i(y2, photo2);
                        if (i17 != null) {
                            mz5 mz5Var3 = this.T0;
                            if (mz5Var3 == null || mz5Var3.s != i17.s || z || this.I0 == aee.h(i3).e()) {
                                TLRPC.User user3 = user;
                                arrayList.add(i17);
                                arrayList5.add(gk4.t(null, y instanceof TLRPC.TL_photoStrippedSize ? y2 : y));
                                arrayList10.add(mz5.i(y, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    user = user3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    TLRPC.VideoSize z7 = gk4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U = gk4.U(photo2);
                                    if (U != null) {
                                        user = user3;
                                        arrayList11.add(new xge(U, user3 != null && user3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user = user3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(mz5.j(z7, photo2));
                                        arrayList6.add(gk4.t(null, z7));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(y2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.T0);
                                mz5 mz5Var4 = this.U0;
                                if (mz5Var4 == null) {
                                    mz5Var4 = mz5.i(y, photo2);
                                }
                                arrayList10.add(mz5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    user2 = user;
                                    z4 = false;
                                    arrayList11.add(this.V0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    TLRPC.VideoSize z8 = gk4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U2 = gk4.U(photo2);
                                    if (U2 != null) {
                                        user2 = user;
                                        arrayList11.add(new xge(U2, user != null && user2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user2 = user;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(mz5.j(z8, photo2));
                                        arrayList6.add(gk4.t(null, z8));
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
                mz5Var = mz5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i18 = 0;
                while (true) {
                    if (i18 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    gk4.I(i3).Y((mz5) arrayList10.get(i18 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                    i18++;
                }
            }
            getAdapter().g();
            boolean z9 = this.L0;
            if (z) {
                if (!z9 || this.j1) {
                    L();
                }
            } else if (!z9 || this.j1) {
                L();
                getAdapter().g();
                B(0.0f, getRealPosition());
            }
            if (this.o1 >= 0 || this.n1 >= 0) {
                z2 = false;
            } else {
                z2 = false;
                B(0.0f, 0);
            }
            this.j1 = z2;
            i99 i99Var = this.K0;
            if (i99Var != null) {
                i99Var.c();
            }
            mz5 mz5Var5 = this.u1;
            if (mz5Var5 != null) {
                A(mz5Var5, this.v1);
            }
        }
    }

    public e99 getBlurDrawer() {
        return this.t1;
    }

    public float getCurrentItemProgress() {
        fo l;
        vg0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public vg0 getCurrentItemView() {
        l99 l99Var = this.H0;
        if (l99Var == null) {
            return null;
        }
        ArrayList arrayList = l99Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((j99) arrayList.get(getCurrentItem())).c;
    }

    public long getDialogId() {
        return this.I0;
    }

    public int getRealCount() {
        int size = this.Z0.size();
        return this.m1 ? size + 1 : size;
    }

    public int getRealPosition() {
        return this.H0.k(getCurrentItem());
    }

    @Override // ane, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ane, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e99 e99Var = this.t1;
        if (e99Var != null) {
            e99Var.setTranslationY(getHeight() - this.t1.getMeasuredHeight());
        }
    }

    @Override // ane, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        e99 e99Var = this.t1;
        if (e99Var != null) {
            e99Var.K = true;
            e99Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // ane, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        l99 l99Var = this.H0;
        if (l99Var != null) {
            pn9 pn9Var = this.G0;
            if (pn9Var.getScrollState() != 0 && !this.E0 && this.F0) {
                this.F0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            yt8 yt8Var = this.l1;
            i99 i99Var = this.K0;
            if (yt8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.M0) {
                    yt8 yt8Var2 = this.l1;
                    if (!yt8Var2.n) {
                        yt8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.l1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.M0) {
                        this.M0 = true;
                        if (i99Var != null) {
                            i99Var.a();
                        }
                    }
                    return true;
                }
            }
            PointF pointF = this.B0;
            if (action == 0) {
                this.E0 = true;
                this.F0 = true;
                this.L0 = true;
                pointF.set(motionEvent.getX(), motionEvent.getY());
                if (l99Var.c.size() > 1 && i99Var != null) {
                    i99Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.M0 = false;
            } else if (action == 1) {
                if (!this.M0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = l99Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < l99Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (i99Var != null) {
                            i99Var.a();
                        }
                        x(i, false);
                    }
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - pointF.x;
                float y = motionEvent.getY() - pointF.y;
                float abs = Math.abs(y);
                float f = this.C0;
                boolean z = abs >= f || Math.abs(x) >= f;
                if (z) {
                    this.M0 = true;
                    if (i99Var != null) {
                        i99Var.a();
                    }
                }
                if (this.F0) {
                    if (this.E0) {
                        if (z) {
                            if (Math.abs(y) > Math.abs(x)) {
                                this.F0 = false;
                                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                obtain2.setAction(3);
                                super.onTouchEvent(obtain2);
                                obtain2.recycle();
                            } else {
                                this.E0 = false;
                                MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                                obtain3.setAction(3);
                                pn9Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.E0 ? pn9Var.onTouchEvent(motionEvent) : false;
            if (this.F0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
            if (action == 1 || action == 3) {
                this.E0 = false;
                this.F0 = false;
            }
            return onTouchEvent;
        }
        return false;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        e99 e99Var = this.t1;
        if (e99Var != null) {
            e99Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(fo foVar) {
        l99 l99Var;
        if (foVar == null || (l99Var = this.H0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof vg0) && l99Var.k(l99Var.d.indexOf(childAt)) == 0) {
                vg0 vg0Var = (vg0) childAt;
                fo l = vg0Var.getImageReceiver().l();
                if (l != foVar) {
                    if (l != null) {
                        l.w(vg0Var);
                    }
                    vg0Var.setImageDrawable(foVar);
                    foVar.f(this);
                    foVar.V = true;
                }
            }
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.J0 = chatFull;
        ArrayList arrayList = this.Z0;
        if (arrayList.isEmpty() || arrayList.get(0) != null || this.J0 == null) {
            return;
        }
        ArrayList arrayList2 = this.b1;
        if (arrayList2.get(0) == null || !gk4.X(((mz5) arrayList2.get(0)).f, this.J0.chat_photo)) {
            return;
        }
        arrayList.set(0, this.J0.chat_photo);
        boolean isEmpty = this.J0.chat_photo.video_sizes.isEmpty();
        ArrayList arrayList3 = this.X0;
        ArrayList arrayList4 = this.a1;
        if (isEmpty) {
            arrayList4.set(0, null);
            arrayList3.add(0, null);
        } else {
            TLRPC.VideoSize z = gk4.z(1000, this.J0.chat_photo.video_sizes);
            arrayList4.set(0, mz5.j(z, this.J0.chat_photo));
            arrayList3.set(0, gk4.t(null, z));
            i99 i99Var = this.K0;
            if (i99Var != null) {
                i99Var.c();
            }
        }
        this.f1.set(0, null);
        this.H0.g();
    }

    public void setCreateThumbFromParent(boolean z) {
        this.i1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.m1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.p1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.k1 = z;
    }

    public void setParentAvatarImage(vg0 vg0Var) {
        l99 l99Var = this.H0;
        if (l99Var != null) {
            l99Var.g = vg0Var;
        }
    }

    public void setPinchToZoomHelper(yt8 yt8Var) {
        this.l1 = yt8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        e99 e99Var = this.t1;
        if (e99Var != null) {
            e99Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public m99(Activity activity, a aVar, pn9 pn9Var, ke0 ke0Var) {
        super(activity);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = aee.w0;
        this.P0 = i;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        setOffscreenPageLimit(2);
        this.t1 = null;
        this.N0 = false;
        this.G0 = pn9Var;
        ConnectionsManager.generateClassGuid();
        this.D0 = aVar;
        this.C0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.K0 = ke0Var;
        b(new f99(this));
        l99 l99Var = new l99(this, getContext(), null);
        this.H0 = l99Var;
        setAdapter((nm2) l99Var);
        q28.f(i).b(this, q28.d0);
        q28.f(i).b(this, q28.a2);
        q28.f(i).b(this, q28.Z1);
        q28.f(i).b(this, q28.e0);
        q28.f(i).b(this, q28.k3);
        this.W0 = null;
    }
}
