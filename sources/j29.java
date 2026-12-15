// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final /* synthetic */ k29 h;

    public j29(k29 k29Var, Context context, hz8 hz8Var) {
        this.h = k29Var;
        this.e = context;
        this.g = hz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        h29 h29Var = (h29) obj;
        View view = h29Var.b;
        if (view != null) {
            nscVar.removeView(view);
        }
        if (h29Var.a) {
            return;
        }
        f29 f29Var = h29Var.c;
        if (f29Var.getImageReceiver().n0 != null) {
            Drawable t = f29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(f29Var);
            }
        }
        f29Var.setRoundRadius(0);
        nscVar.removeView(f29Var);
        f29Var.getImageReceiver().c();
    }

    @Override // g38
    public final int b() {
        return this.c.size();
    }

    @Override // g38
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((h29) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // g38
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // g38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(nsc nscVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        h29 h29Var = (h29) this.c.get(i);
        int k = k(i);
        k29 k29Var = this.h;
        boolean z3 = k29Var.j1;
        SparseArray sparseArray2 = k29Var.e1;
        ArrayList arrayList = k29Var.c1;
        ArrayList arrayList2 = k29Var.b1;
        ArrayList arrayList3 = k29Var.Y0;
        ArrayList arrayList4 = k29Var.Z0;
        ArrayList arrayList5 = k29Var.a1;
        ArrayList arrayList6 = k29Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            h29Var.a = true;
            i29 i29Var = h29Var.b;
            if (i29Var == null) {
                i29Var = new i29(context);
                h29Var.b = i29Var;
            }
            if (i29Var.getParent() == null) {
                nscVar.addView(h29Var.b);
            }
            return h29Var;
        }
        h29Var.a = false;
        i29 i29Var2 = h29Var.b;
        if (i29Var2 != null && i29Var2.getParent() != null) {
            nscVar.removeView(h29Var.b);
        }
        if (h29Var.c == null) {
            f29 f29Var = new f29(k29Var, context, i, this.f);
            h29Var.c = f29Var;
            this.d.set(i, f29Var);
        }
        if (h29Var.c.getParent() == null) {
            nscVar.addView(h29Var.c);
        }
        h29Var.c.getImageReceiver().x0 = true;
        int i3 = k29Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                st5 st5Var = (st5) arrayList6.get(i3);
                h29Var.c.M = st5Var != null;
                z = arrayList5.get(i3) == null;
                st5 st5Var2 = (st5) arrayList4.get(i3);
                String str2 = (st5Var2 == null || !(st5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + k29Var.F0;
                f29 f29Var2 = h29Var.c;
                qnc qncVar = (qnc) arrayList5.get(i3);
                st5 st5Var3 = (st5) arrayList3.get(i3);
                st5 st5Var4 = (st5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = f29Var2.a;
                if (qncVar != null) {
                    imageReceiver.g0(qncVar);
                } else {
                    imageReceiver.Y(st5Var, null, st5Var3, null, st5Var4, str2, null, intValue, null, str3, 1);
                }
                f29Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
                h29Var.c.getImageReceiver().l1 = (byte) 2;
                f29 f29Var3 = h29Var.c;
                int i4 = k29Var.n1;
                int i5 = k29Var.o1;
                f29Var3.t(i4, i4, i5, i5);
                h29Var.c.setTag(Integer.valueOf(i2));
                return h29Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
            h29Var.c.getImageReceiver().l1 = (byte) 2;
            f29 f29Var32 = h29Var.c;
            int i42 = k29Var.n1;
            int i52 = k29Var.o1;
            f29Var32.t(i42, i42, i52, i52);
            h29Var.c.setTag(Integer.valueOf(i2));
            return h29Var;
        }
        mf0 mf0Var = this.g;
        Drawable t = mf0Var == null ? null : mf0Var.getImageReceiver().t();
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            if (fnVar.s()) {
                h29Var.c.setImageDrawable(t);
                fnVar.f(h29Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    h29Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    f29 f29Var4 = h29Var.c;
                    if (f29Var4.I == null) {
                        f29Var4.I = new RadialProgress2(f29Var4, null);
                        RadialProgress2 radialProgress2 = h29Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        h29Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, h29Var.c.I);
                    }
                    if (k29Var.h1) {
                        k29Var.invalidate();
                    } else {
                        k29Var.postInvalidateOnAnimation();
                    }
                }
                h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
                h29Var.c.getImageReceiver().l1 = (byte) 2;
                f29 f29Var322 = h29Var.c;
                int i422 = k29Var.n1;
                int i522 = k29Var.o1;
                f29Var322.t(i422, i422, i522, i522);
                h29Var.c.setTag(Integer.valueOf(i2));
                return h29Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            st5 st5Var5 = (st5) arrayList6.get(i3);
            h29Var.c.M = st5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!k29Var.K0 || st5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (st5Var5.p == 2) {
                    str = "avatar";
                    st5 st5Var6 = (st5) arrayList4.get(i3);
                    mf0 mf0Var2 = this.g;
                    i2 = k;
                    n = (mf0Var2 == null && k29Var.f1) ? mf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(k29Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        f29 f29Var5 = h29Var.c;
                        st5 st5Var7 = (st5) arrayList6.get(i3);
                        st5 st5Var8 = (st5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        f29Var5.getClass();
                        f29Var5.a.Y(st5Var7, str, st5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        f29Var5.f();
                    } else if (k29Var.L0 == null) {
                        f29 f29Var6 = h29Var.c;
                        qnc qncVar2 = (qnc) arrayList5.get(i3);
                        st5 st5Var9 = (st5) arrayList6.get(i3);
                        st5 st5Var10 = (st5) arrayList3.get(i3);
                        st5 st5Var11 = k29Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = f29Var6.a;
                        if (qncVar2 != null) {
                            imageReceiver2.g0(qncVar2);
                        } else {
                            imageReceiver2.Y(st5Var9, str, st5Var10, null, st5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        f29Var6.f();
                    } else {
                        String str4 = (st5Var6 == null || !(st5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        f29 f29Var7 = h29Var.c;
                        qnc qncVar3 = (qnc) arrayList5.get(i3);
                        st5 st5Var12 = (st5) arrayList3.get(i3);
                        st5 st5Var13 = (st5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = f29Var7.a;
                        if (qncVar3 != null) {
                            imageReceiver3.g0(qncVar3);
                        } else {
                            imageReceiver3.Y(st5Var5, null, st5Var12, null, st5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        f29Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
                    h29Var.c.getImageReceiver().l1 = (byte) 2;
                    f29 f29Var3222 = h29Var.c;
                    int i4222 = k29Var.n1;
                    int i5222 = k29Var.o1;
                    f29Var3222.t(i4222, i4222, i5222, i5222);
                    h29Var.c.setTag(Integer.valueOf(i2));
                    return h29Var;
                }
            }
            str = null;
            st5 st5Var62 = (st5) arrayList4.get(i3);
            mf0 mf0Var22 = this.g;
            i2 = k;
            if (mf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(k29Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (k29Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
            h29Var.c.getImageReceiver().l1 = (byte) 2;
            f29 f29Var32222 = h29Var.c;
            int i42222 = k29Var.n1;
            int i52222 = k29Var.o1;
            f29Var32222.t(i42222, i42222, i52222, i52222);
            h29Var.c.setTag(Integer.valueOf(i2));
            return h29Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        h29Var.c.getImageReceiver().h1 = new zz8(this, (byte) 1);
        h29Var.c.getImageReceiver().l1 = (byte) 2;
        f29 f29Var322222 = h29Var.c;
        int i422222 = k29Var.n1;
        int i522222 = k29Var.o1;
        f29Var322222.t(i422222, i422222, i522222, i522222);
        h29Var.c.setTag(Integer.valueOf(i2));
        return h29Var;
    }

    @Override // g38
    public final boolean f(View view, Object obj) {
        h29 h29Var = (h29) obj;
        return h29Var.a ? view == h29Var.b : view == h29Var.c;
    }

    @Override // g38
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((mf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        k29 k29Var = this.h;
        int size = k29Var.Y0.size();
        if (k29Var.j1) {
            size++;
        }
        ti7 ti7Var = k29Var.T0;
        int max = Math.max(ti7Var == null ? 0 : ti7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new h29());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // qk2
    public final int j() {
        k29 k29Var = this.h;
        int size = k29Var.Y0.size();
        if (k29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return k29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
