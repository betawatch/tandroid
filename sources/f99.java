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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class f99 extends ul2 implements r18 {
    public final PointF B0;
    public final int C0;
    public final a D0;
    public boolean E0;
    public boolean F0;
    public final bn9 G0;
    public final e99 H0;
    public long I0;
    public TLRPC.ChatFull J0;
    public final a99 K0;
    public boolean L0;
    public boolean M0;
    public final boolean N0;
    public qy5 O0;
    public final int P0;
    Path Q0;
    public final RectF R0;
    public final float[] S0;
    public qy5 T0;
    public qy5 U0;
    public rwc V0;
    public no7 W0;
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
    public qt8 l1;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public w89 t1;
    public qy5 u1;
    public qy5 v1;

    public f99(Context context, long j, a aVar, u59 u59Var, d69 d69Var, a99 a99Var, w89 w89Var) {
        super(context);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = ztc.w0;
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
        this.t1 = w89Var;
        byte b = 0;
        setPadding(0, 0, 0, w89Var == null ? 0 : w89Var.n);
        if (w89Var != null) {
            w89Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.N0 = true;
        this.I0 = j;
        this.G0 = u59Var;
        this.D0 = aVar;
        e99 e99Var = new e99(this, getContext(), d69Var);
        this.H0 = e99Var;
        setAdapter((tl2) e99Var);
        this.C0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.K0 = a99Var;
        b(new y89((e69) this));
        v18.f(i).b(this, v18.d0);
        v18.f(i).b(this, v18.a2);
        v18.f(i).b(this, v18.Z1);
        v18.f(i).b(this, v18.e0);
        v18.f(i).b(this, v18.h3);
        no7 U0 = ep7.s1(i).U0(j);
        this.W0 = U0;
        U0.h.getMessagesStorage().a.b(new lo7(U0, b));
    }

    public final void A(qy5 qy5Var, qy5 qy5Var2) {
        this.T0 = qy5Var;
        this.Y0.add(0, null);
        this.X0.add(0, null);
        this.b1.add(0, qy5Var);
        this.c1.add(0, qy5Var2);
        this.d1.add(0, null);
        this.a1.add(0, null);
        this.Z0.add(0, null);
        this.e1.add(0, -1);
        this.f1.add(0, Float.valueOf(0.0f));
        this.H0.g();
        L();
        this.u1 = qy5Var;
        this.v1 = qy5Var2;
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

    public final qy5 C(qy5 qy5Var, qy5 qy5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (qy5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.c1 : this.b1;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                qy5 qy5Var3 = (qy5) arrayList.get(i2);
                if (qy5Var3 != null && (tL_fileLocationToBeDeprecated = qy5Var3.f) != null) {
                    int i3 = qy5Var3.a;
                    if (i3 == qy5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = qy5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (qy5) this.a1.get(i2);
                        }
                    }
                    if (i3 == qy5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = qy5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (qy5) this.a1.get(i2);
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

    public final qy5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i >= arrayList.size()) {
            return null;
        }
        qy5 qy5Var = (qy5) this.a1.get(i);
        return qy5Var != null ? qy5Var : (qy5) arrayList.get(i);
    }

    public final View E(int i) {
        e99 e99Var = this.H0;
        if (e99Var == null) {
            return null;
        }
        ArrayList arrayList = e99Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        b99 b99Var = (b99) arrayList.get(i);
        c99 c99Var = b99Var.b;
        return c99Var == null ? b99Var.c : c99Var;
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

    public final qy5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i < arrayList.size()) {
            return (qy5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(rwc rwcVar, qy5 qy5Var, qy5 qy5Var2, boolean z) {
        no7 no7Var;
        no7 no7Var2;
        if (qy5Var != null && qy5Var2 != null && this.g1 == 0) {
            qy5 qy5Var3 = this.T0;
            ArrayList arrayList = this.b1;
            if (qy5Var3 == null || qy5Var3.f.local_id != qy5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                e99 e99Var = this.H0;
                if (!isEmpty) {
                    this.T0 = qy5Var;
                    if (z && (no7Var2 = this.W0) != null) {
                        no7Var2.f();
                        this.W0.b(getCurrentItem() - (e99Var != null ? e99Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (no7Var = this.W0) != null) {
                    no7Var.f();
                    this.W0.b(getCurrentItem() - (e99Var != null ? e99Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.T0 = qy5Var;
                this.U0 = qy5Var2;
                this.V0 = rwcVar;
                this.Y0.add(null);
                this.X0.add(null);
                arrayList.add(qy5Var);
                this.c1.add(qy5Var2);
                this.d1.add(rwcVar);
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
        xf0 currentItemView;
        if (this.a1.get(this.m1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        gn l = currentItemView.getImageReceiver().l();
        return l == null || !l.s();
    }

    public final void K() {
        this.t1 = null;
        int i = this.P0;
        v18.f(i).n(this, v18.d0);
        v18.f(i).n(this, v18.a2);
        v18 f = v18.f(i);
        int i2 = v18.Z1;
        f.n(this, i2);
        v18.f(i).n(this, i2);
        v18.f(i).n(this, v18.e0);
        v18.f(i).n(this, v18.h3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof xf0) {
                xf0 xf0Var = (xf0) childAt;
                if (xf0Var.getImageReceiver().q0 != null) {
                    Drawable s = xf0Var.getImageReceiver().s();
                    if (s instanceof gn) {
                        ((gn) s).w(xf0Var);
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
        no7 U0 = ep7.s1(this.P0).U0(j);
        this.W0 = U0;
        U0.h.getMessagesStorage().a.b(new lo7(U0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        e99 e99Var = this.H0;
        if (e99Var != null) {
            ArrayList arrayList = e99Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((b99) arrayList.get(i3)).c != null) {
                    z89 z89Var = ((b99) arrayList.get(i3)).c;
                    int i4 = this.q1;
                    int i5 = this.r1;
                    z89Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(qy5 qy5Var, float f) {
        if (qy5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b1;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == qy5Var) {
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        no7 no7Var;
        TLRPC.User user;
        ArrayList arrayList;
        qy5 qy5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qy5 qy5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        boolean z3;
        TLRPC.User user2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = v18.h3;
        ArrayList arrayList5 = this.Y0;
        ArrayList arrayList6 = this.X0;
        if (i != i6) {
            int i7 = v18.a2;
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
            if (i != v18.Z1) {
                if (i == v18.e0 && this.g1 == 0 && (no7Var = this.W0) != null) {
                    no7Var.f();
                    no7 no7Var2 = this.W0;
                    int currentItem = getCurrentItem();
                    e99 e99Var = this.H0;
                    no7Var2.b(currentItem - (e99Var != null ? e99Var.j() : 0), true);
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
        no7 no7Var3 = (no7) objArr[0];
        if (this.W0 == no7Var3) {
            ArrayList arrayList7 = new ArrayList(no7Var3.b);
            if (arrayList7.isEmpty() && no7Var3.c) {
                return;
            }
            this.n1 = -1;
            this.o1 = -1;
            int i10 = this.P0;
            TLRPC.User X1 = ep7.s1(i10).X1(Long.valueOf(this.I0));
            TLRPC.UserFull Y1 = ep7.s1(i10).Y1(this.I0);
            if (Y1 != null && (photo = Y1.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.n1 = 0;
            }
            if (X1 != null && X1.self && muc.s(Y1)) {
                arrayList7.add(Y1.fallback_photo);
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
            if (gl3.y(this.I0)) {
                TLRPC.Chat M0 = ep7.s1(i10).M0(Long.valueOf(-this.I0));
                qy5Var = qy5.m(i10, 0, M0);
                arrayList = arrayList8;
                if (qy5Var != null) {
                    arrayList.add(qy5Var);
                    user = X1;
                    arrayList10.add(qy5.m(i10, 1, M0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    TLRPC.ChatFull chatFull = this.J0;
                    if (chatFull == null || !kj4.W(qy5Var.f, chatFull.chat_photo)) {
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
                            TLRPC.VideoSize y = kj4.y(1000, this.J0.chat_photo.video_sizes);
                            arrayList9.add(qy5.j(y, this.J0.chat_photo));
                            z5 = false;
                            arrayList6.add(kj4.s(null, y));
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
                qy5Var = null;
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
                    qy5Var2 = qy5Var;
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
                    TLRPC.PhotoSize x = kj4.x(arrayList4, 50, false, null, false);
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
                    if (qy5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = qy5Var.f;
                                qy5Var2 = qy5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, qy5.j(kj4.y(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        qy5Var = qy5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                qy5Var2 = qy5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            qy5Var = qy5Var2;
                        }
                    }
                    qy5Var2 = qy5Var;
                    num = num2;
                    TLRPC.PhotoSize x2 = kj4.x(photo2.sizes, 640, false, null, false);
                    if (x2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = x2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        qy5 i17 = qy5.i(x2, photo2);
                        if (i17 != null) {
                            qy5 qy5Var3 = this.T0;
                            if (qy5Var3 == null || qy5Var3.s != i17.s || z || this.I0 == ztc.h(i3).e()) {
                                TLRPC.User user3 = user;
                                arrayList.add(i17);
                                arrayList5.add(kj4.s(null, x instanceof TLRPC.TL_photoStrippedSize ? x2 : x));
                                arrayList10.add(qy5.i(x, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    user = user3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    TLRPC.VideoSize y2 = kj4.y(1000, photo2.video_sizes);
                                    TLRPC.VideoSize T = kj4.T(photo2);
                                    if (T != null) {
                                        user = user3;
                                        arrayList11.add(new rwc(T, user3 != null && user3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user = user3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(qy5.j(y2, photo2));
                                        arrayList6.add(kj4.s(null, y2));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(x2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.T0);
                                qy5 qy5Var4 = this.U0;
                                if (qy5Var4 == null) {
                                    qy5Var4 = qy5.i(x, photo2);
                                }
                                arrayList10.add(qy5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    user2 = user;
                                    z4 = false;
                                    arrayList11.add(this.V0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    TLRPC.VideoSize y3 = kj4.y(1000, photo2.video_sizes);
                                    TLRPC.VideoSize T2 = kj4.T(photo2);
                                    if (T2 != null) {
                                        user2 = user;
                                        arrayList11.add(new rwc(T2, user != null && user2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user2 = user;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(qy5.j(y3, photo2));
                                        arrayList6.add(kj4.s(null, y3));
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
                qy5Var = qy5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i18 = 0;
                while (true) {
                    if (i18 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    kj4.H(i3).X((qy5) arrayList10.get(i18 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                    i18++;
                }
            }
            getAdapter().g();
            boolean z6 = this.L0;
            if (z) {
                if (!z6 || this.j1) {
                    L();
                }
            } else if (!z6 || this.j1) {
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
            a99 a99Var = this.K0;
            if (a99Var != null) {
                a99Var.c();
            }
            qy5 qy5Var5 = this.u1;
            if (qy5Var5 != null) {
                A(qy5Var5, this.v1);
            }
        }
    }

    public w89 getBlurDrawer() {
        return this.t1;
    }

    public float getCurrentItemProgress() {
        gn l;
        xf0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public xf0 getCurrentItemView() {
        e99 e99Var = this.H0;
        if (e99Var == null) {
            return null;
        }
        ArrayList arrayList = e99Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((b99) arrayList.get(getCurrentItem())).c;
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

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // z2d, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        w89 w89Var = this.t1;
        if (w89Var != null) {
            w89Var.setTranslationY(getHeight() - this.t1.getMeasuredHeight());
        }
    }

    @Override // z2d, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w89 w89Var = this.t1;
        if (w89Var != null) {
            w89Var.K = true;
            w89Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // z2d, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        e99 e99Var = this.H0;
        if (e99Var != null) {
            bn9 bn9Var = this.G0;
            if (bn9Var.getScrollState() != 0 && !this.E0 && this.F0) {
                this.F0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            qt8 qt8Var = this.l1;
            a99 a99Var = this.K0;
            if (qt8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.M0) {
                    qt8 qt8Var2 = this.l1;
                    if (!qt8Var2.n) {
                        qt8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.l1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.M0) {
                        this.M0 = true;
                        if (a99Var != null) {
                            a99Var.a();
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
                if (e99Var.c.size() > 1 && a99Var != null) {
                    a99Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.M0 = false;
            } else if (action == 1) {
                if (!this.M0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = e99Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < e99Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (a99Var != null) {
                            a99Var.a();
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
                    if (a99Var != null) {
                        a99Var.a();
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
                                bn9Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.E0 ? bn9Var.onTouchEvent(motionEvent) : false;
            if (this.F0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    pj4.g(e, true);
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
        w89 w89Var = this.t1;
        if (w89Var != null) {
            w89Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(gn gnVar) {
        e99 e99Var;
        if (gnVar == null || (e99Var = this.H0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof xf0) && e99Var.k(e99Var.d.indexOf(childAt)) == 0) {
                xf0 xf0Var = (xf0) childAt;
                gn l = xf0Var.getImageReceiver().l();
                if (l != gnVar) {
                    if (l != null) {
                        l.w(xf0Var);
                    }
                    xf0Var.setImageDrawable(gnVar);
                    gnVar.f(this);
                    gnVar.V = true;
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
        if (arrayList2.get(0) == null || !kj4.W(((qy5) arrayList2.get(0)).f, this.J0.chat_photo)) {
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
            TLRPC.VideoSize y = kj4.y(1000, this.J0.chat_photo.video_sizes);
            arrayList4.set(0, qy5.j(y, this.J0.chat_photo));
            arrayList3.set(0, kj4.s(null, y));
            a99 a99Var = this.K0;
            if (a99Var != null) {
                a99Var.c();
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

    public void setParentAvatarImage(xf0 xf0Var) {
        e99 e99Var = this.H0;
        if (e99Var != null) {
            e99Var.g = xf0Var;
        }
    }

    public void setPinchToZoomHelper(qt8 qt8Var) {
        this.l1 = qt8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        w89 w89Var = this.t1;
        if (w89Var != null) {
            w89Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public f99(Activity activity, a aVar, bn9 bn9Var, md0 md0Var) {
        super(activity);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = ztc.w0;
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
        this.G0 = bn9Var;
        ConnectionsManager.generateClassGuid();
        this.D0 = aVar;
        this.C0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.K0 = md0Var;
        b(new x89(this));
        e99 e99Var = new e99(this, getContext(), null);
        this.H0 = e99Var;
        setAdapter((tl2) e99Var);
        v18.f(i).b(this, v18.d0);
        v18.f(i).b(this, v18.a2);
        v18.f(i).b(this, v18.Z1);
        v18.f(i).b(this, v18.e0);
        v18.f(i).b(this, v18.h3);
        this.W0 = null;
    }
}
