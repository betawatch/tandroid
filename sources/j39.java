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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class j39 extends ck2 implements ax7 {
    public final PointF B0;
    public final int C0;
    public final a D0;
    public boolean E0;
    public boolean F0;
    public final ch9 G0;
    public final i39 H0;
    public long I0;
    public dxb J0;
    public final e39 K0;
    public boolean L0;
    public boolean M0;
    public final boolean N0;
    public au5 O0;
    public final int P0;
    Path Q0;
    public final RectF R0;
    public final float[] S0;
    public au5 T0;
    public au5 U0;
    public ncf V0;
    public vj7 W0;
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
    public go8 l1;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public a39 t1;
    public au5 u1;
    public au5 v1;

    public j39(Context context, long j, a aVar, g09 g09Var, p09 p09Var, e39 e39Var, a39 a39Var) {
        super(context);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = t9f.w0;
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
        this.t1 = a39Var;
        byte b = 0;
        setPadding(0, 0, 0, a39Var == null ? 0 : a39Var.n);
        if (a39Var != null) {
            a39Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.N0 = true;
        this.I0 = j;
        this.G0 = g09Var;
        this.D0 = aVar;
        i39 i39Var = new i39(this, getContext(), p09Var);
        this.H0 = i39Var;
        setAdapter((bk2) i39Var);
        this.C0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.K0 = e39Var;
        b(new c39((af5) this));
        ex7.f(i).b(this, ex7.d0);
        ex7.f(i).b(this, ex7.a2);
        ex7.f(i).b(this, ex7.Z1);
        ex7.f(i).b(this, ex7.e0);
        ex7.f(i).b(this, ex7.k3);
        vj7 W0 = mk7.w1(i).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new tj7(W0, b));
    }

    public final void A(au5 au5Var, au5 au5Var2) {
        this.T0 = au5Var;
        this.Y0.add(0, null);
        this.X0.add(0, null);
        this.b1.add(0, au5Var);
        this.c1.add(0, au5Var2);
        this.d1.add(0, null);
        this.a1.add(0, null);
        this.Z0.add(0, null);
        this.e1.add(0, -1);
        this.f1.add(0, Float.valueOf(0.0f));
        this.H0.g();
        L();
        this.u1 = au5Var;
        this.v1 = au5Var2;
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

    public final au5 C(au5 au5Var, au5 au5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (au5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.c1 : this.b1;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                au5 au5Var3 = (au5) arrayList.get(i2);
                if (au5Var3 != null && (tL_fileLocationToBeDeprecated = au5Var3.f) != null) {
                    int i3 = au5Var3.a;
                    if (i3 == au5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = au5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (au5) this.a1.get(i2);
                        }
                    }
                    if (i3 == au5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = au5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (au5) this.a1.get(i2);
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

    public final au5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i >= arrayList.size()) {
            return null;
        }
        au5 au5Var = (au5) this.a1.get(i);
        return au5Var != null ? au5Var : (au5) arrayList.get(i);
    }

    public final View E(int i) {
        i39 i39Var = this.H0;
        if (i39Var == null) {
            return null;
        }
        ArrayList arrayList = i39Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        f39 f39Var = (f39) arrayList.get(i);
        g39 g39Var = f39Var.b;
        return g39Var == null ? f39Var.c : g39Var;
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

    public final au5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i < arrayList.size()) {
            return (au5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(ncf ncfVar, au5 au5Var, au5 au5Var2, boolean z) {
        vj7 vj7Var;
        vj7 vj7Var2;
        if (au5Var != null && au5Var2 != null && this.g1 == 0) {
            au5 au5Var3 = this.T0;
            ArrayList arrayList = this.b1;
            if (au5Var3 == null || au5Var3.f.local_id != au5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                i39 i39Var = this.H0;
                if (!isEmpty) {
                    this.T0 = au5Var;
                    if (z && (vj7Var2 = this.W0) != null) {
                        vj7Var2.f();
                        this.W0.b(getCurrentItem() - (i39Var != null ? i39Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (vj7Var = this.W0) != null) {
                    vj7Var.f();
                    this.W0.b(getCurrentItem() - (i39Var != null ? i39Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.T0 = au5Var;
                this.U0 = au5Var2;
                this.V0 = ncfVar;
                this.Y0.add(null);
                this.X0.add(null);
                arrayList.add(au5Var);
                this.c1.add(au5Var2);
                this.d1.add(ncfVar);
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
        cg0 currentItemView;
        if (this.a1.get(this.m1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        rn l = currentItemView.getImageReceiver().l();
        return l == null || !l.s();
    }

    public final void K() {
        this.t1 = null;
        int i = this.P0;
        ex7.f(i).n(this, ex7.d0);
        ex7.f(i).n(this, ex7.a2);
        ex7 f = ex7.f(i);
        int i2 = ex7.Z1;
        f.n(this, i2);
        ex7.f(i).n(this, i2);
        ex7.f(i).n(this, ex7.e0);
        ex7.f(i).n(this, ex7.k3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof cg0) {
                cg0 cg0Var = (cg0) childAt;
                if (cg0Var.getImageReceiver().q0 != null) {
                    Drawable s = cg0Var.getImageReceiver().s();
                    if (s instanceof rn) {
                        ((rn) s).w(cg0Var);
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
        vj7 W0 = mk7.w1(this.P0).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new tj7(W0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        i39 i39Var = this.H0;
        if (i39Var != null) {
            ArrayList arrayList = i39Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((f39) arrayList.get(i3)).c != null) {
                    d39 d39Var = ((f39) arrayList.get(i3)).c;
                    int i4 = this.q1;
                    int i5 = this.r1;
                    d39Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(au5 au5Var, float f) {
        if (au5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b1;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == au5Var) {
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vj7 vj7Var;
        k2d k2dVar;
        ArrayList arrayList;
        au5 au5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        au5 au5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        boolean z3;
        k2d k2dVar2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = ex7.k3;
        ArrayList arrayList5 = this.Y0;
        ArrayList arrayList6 = this.X0;
        if (i != i6) {
            int i7 = ex7.a2;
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
            if (i != ex7.Z1) {
                if (i == ex7.e0 && this.g1 == 0 && (vj7Var = this.W0) != null) {
                    vj7Var.f();
                    vj7 vj7Var2 = this.W0;
                    int currentItem = getCurrentItem();
                    i39 i39Var = this.H0;
                    vj7Var2.b(currentItem - (i39Var != null ? i39Var.j() : 0), true);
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
        vj7 vj7Var3 = (vj7) objArr[0];
        if (this.W0 == vj7Var3) {
            ArrayList arrayList7 = new ArrayList(vj7Var3.b);
            if (arrayList7.isEmpty() && vj7Var3.c) {
                return;
            }
            this.n1 = -1;
            this.o1 = -1;
            int i10 = this.P0;
            k2d b2 = mk7.w1(i10).b2(Long.valueOf(this.I0));
            l2d c2 = mk7.w1(i10).c2(this.I0);
            if (c2 != null && (photo = c2.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.n1 = 0;
            }
            if (b2 != null && b2.self && faf.s(c2)) {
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
            if (gj3.y(this.I0)) {
                bxb O0 = mk7.w1(i10).O0(Long.valueOf(-this.I0));
                au5Var = au5.m(i10, 0, O0);
                arrayList = arrayList8;
                if (au5Var != null) {
                    arrayList.add(au5Var);
                    k2dVar = b2;
                    arrayList10.add(au5.m(i10, 1, O0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    dxb dxbVar = this.J0;
                    if (dxbVar == null || !pg4.X(au5Var.f, dxbVar.chat_photo)) {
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
                            TLRPC.VideoSize z6 = pg4.z(1000, this.J0.chat_photo.video_sizes);
                            arrayList9.add(au5.j(z6, this.J0.chat_photo));
                            z5 = false;
                            arrayList6.add(pg4.t(null, z6));
                        }
                    }
                    arrayList13.add(num2);
                    arrayList14.add(z5);
                } else {
                    k2dVar = b2;
                }
            } else {
                k2dVar = b2;
                arrayList = arrayList8;
                au5Var = null;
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
                    au5Var2 = au5Var;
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
                    TLRPC.PhotoSize y = pg4.y(arrayList4, 50, false, null, false);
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
                    if (au5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = au5Var.f;
                                au5Var2 = au5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, au5.j(pg4.z(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        au5Var = au5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                au5Var2 = au5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            au5Var = au5Var2;
                        }
                    }
                    au5Var2 = au5Var;
                    num = num2;
                    TLRPC.PhotoSize y2 = pg4.y(photo2.sizes, 640, false, null, false);
                    if (y2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = y2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        au5 i17 = au5.i(y2, photo2);
                        if (i17 != null) {
                            au5 au5Var3 = this.T0;
                            if (au5Var3 == null || au5Var3.s != i17.s || z || this.I0 == t9f.h(i3).e()) {
                                k2d k2dVar3 = k2dVar;
                                arrayList.add(i17);
                                arrayList5.add(pg4.t(null, y instanceof TLRPC.TL_photoStrippedSize ? y2 : y));
                                arrayList10.add(au5.i(y, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    k2dVar = k2dVar3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    TLRPC.VideoSize z7 = pg4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U = pg4.U(photo2);
                                    if (U != null) {
                                        k2dVar = k2dVar3;
                                        arrayList11.add(new ncf(U, k2dVar3 != null && k2dVar3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        k2dVar = k2dVar3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(au5.j(z7, photo2));
                                        arrayList6.add(pg4.t(null, z7));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(y2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.T0);
                                au5 au5Var4 = this.U0;
                                if (au5Var4 == null) {
                                    au5Var4 = au5.i(y, photo2);
                                }
                                arrayList10.add(au5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    k2dVar2 = k2dVar;
                                    z4 = false;
                                    arrayList11.add(this.V0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    TLRPC.VideoSize z8 = pg4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U2 = pg4.U(photo2);
                                    if (U2 != null) {
                                        k2dVar2 = k2dVar;
                                        arrayList11.add(new ncf(U2, k2dVar != null && k2dVar2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        k2dVar2 = k2dVar;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(au5.j(z8, photo2));
                                        arrayList6.add(pg4.t(null, z8));
                                    }
                                }
                                arrayList12.add(z4);
                                arrayList13.add(num);
                                arrayList3 = arrayList15;
                                arrayList3.add(z4);
                                k2dVar = k2dVar2;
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
                au5Var = au5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i18 = 0;
                while (true) {
                    if (i18 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    pg4.I(i3).Y((au5) arrayList10.get(i18 == 0 ? 1 : size4 - 1), null, null, 0, 1);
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
            e39 e39Var = this.K0;
            if (e39Var != null) {
                e39Var.c();
            }
            au5 au5Var5 = this.u1;
            if (au5Var5 != null) {
                A(au5Var5, this.v1);
            }
        }
    }

    public a39 getBlurDrawer() {
        return this.t1;
    }

    public float getCurrentItemProgress() {
        rn l;
        cg0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public cg0 getCurrentItemView() {
        i39 i39Var = this.H0;
        if (i39Var == null) {
            return null;
        }
        ArrayList arrayList = i39Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((f39) arrayList.get(getCurrentItem())).c;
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

    @Override // ajf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ajf, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a39 a39Var = this.t1;
        if (a39Var != null) {
            a39Var.setTranslationY(getHeight() - this.t1.getMeasuredHeight());
        }
    }

    @Override // ajf, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a39 a39Var = this.t1;
        if (a39Var != null) {
            a39Var.K = true;
            a39Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // ajf, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        i39 i39Var = this.H0;
        if (i39Var != null) {
            ch9 ch9Var = this.G0;
            if (ch9Var.getScrollState() != 0 && !this.E0 && this.F0) {
                this.F0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            go8 go8Var = this.l1;
            e39 e39Var = this.K0;
            if (go8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.M0) {
                    go8 go8Var2 = this.l1;
                    if (!go8Var2.n) {
                        go8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.l1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.M0) {
                        this.M0 = true;
                        if (e39Var != null) {
                            e39Var.a();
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
                if (i39Var.c.size() > 1 && e39Var != null) {
                    e39Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.M0 = false;
            } else if (action == 1) {
                if (!this.M0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = i39Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < i39Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (e39Var != null) {
                            e39Var.a();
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
                    if (e39Var != null) {
                        e39Var.a();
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
                                ch9Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.E0 ? ch9Var.onTouchEvent(motionEvent) : false;
            if (this.F0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    ug4.g(e, true);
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
        a39 a39Var = this.t1;
        if (a39Var != null) {
            a39Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(rn rnVar) {
        i39 i39Var;
        if (rnVar == null || (i39Var = this.H0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cg0) && i39Var.k(i39Var.d.indexOf(childAt)) == 0) {
                cg0 cg0Var = (cg0) childAt;
                rn l = cg0Var.getImageReceiver().l();
                if (l != rnVar) {
                    if (l != null) {
                        l.w(cg0Var);
                    }
                    cg0Var.setImageDrawable(rnVar);
                    rnVar.f(this);
                    rnVar.V = true;
                }
            }
        }
    }

    public void setChatInfo(dxb dxbVar) {
        this.J0 = dxbVar;
        ArrayList arrayList = this.Z0;
        if (arrayList.isEmpty() || arrayList.get(0) != null || this.J0 == null) {
            return;
        }
        ArrayList arrayList2 = this.b1;
        if (arrayList2.get(0) == null || !pg4.X(((au5) arrayList2.get(0)).f, this.J0.chat_photo)) {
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
            TLRPC.VideoSize z = pg4.z(1000, this.J0.chat_photo.video_sizes);
            arrayList4.set(0, au5.j(z, this.J0.chat_photo));
            arrayList3.set(0, pg4.t(null, z));
            e39 e39Var = this.K0;
            if (e39Var != null) {
                e39Var.c();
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

    public void setParentAvatarImage(cg0 cg0Var) {
        i39 i39Var = this.H0;
        if (i39Var != null) {
            i39Var.g = cg0Var;
        }
    }

    public void setPinchToZoomHelper(go8 go8Var) {
        this.l1 = go8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        a39 a39Var = this.t1;
        if (a39Var != null) {
            a39Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public j39(Activity activity, a aVar, ch9 ch9Var, td0 td0Var) {
        super(activity);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = t9f.w0;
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
        this.G0 = ch9Var;
        ConnectionsManager.generateClassGuid();
        this.D0 = aVar;
        this.C0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.K0 = td0Var;
        b(new b39(this));
        i39 i39Var = new i39(this, getContext(), null);
        this.H0 = i39Var;
        setAdapter((bk2) i39Var);
        ex7.f(i).b(this, ex7.d0);
        ex7.f(i).b(this, ex7.a2);
        ex7.f(i).b(this, ex7.Z1);
        ex7.f(i).b(this, ex7.e0);
        ex7.f(i).b(this, ex7.k3);
        this.W0 = null;
    }
}
