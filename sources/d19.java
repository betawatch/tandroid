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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d19 extends ek2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public lf0 g;
    public final /* synthetic */ e19 h;

    public d19(e19 e19Var, Context context, dy8 dy8Var) {
        this.h = e19Var;
        this.e = context;
        this.g = dy8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // b28
    public final void a(mqc mqcVar, Object obj) {
        b19 b19Var = (b19) obj;
        View view = b19Var.b;
        if (view != null) {
            mqcVar.removeView(view);
        }
        if (b19Var.a) {
            return;
        }
        z09 z09Var = b19Var.c;
        if (z09Var.getImageReceiver().n0 != null) {
            Drawable t = z09Var.getImageReceiver().t();
            if (t instanceof en) {
                ((en) t).w(z09Var);
            }
        }
        z09Var.setRoundRadius(0);
        mqcVar.removeView(z09Var);
        z09Var.getImageReceiver().c();
    }

    @Override // b28
    public final int b() {
        return this.c.size();
    }

    @Override // b28
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((b19) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // b28
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // b28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(mqc mqcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        b19 b19Var = (b19) this.c.get(i);
        int k = k(i);
        e19 e19Var = this.h;
        boolean z3 = e19Var.j1;
        SparseArray sparseArray2 = e19Var.e1;
        ArrayList arrayList = e19Var.c1;
        ArrayList arrayList2 = e19Var.b1;
        ArrayList arrayList3 = e19Var.Y0;
        ArrayList arrayList4 = e19Var.Z0;
        ArrayList arrayList5 = e19Var.a1;
        ArrayList arrayList6 = e19Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            b19Var.a = true;
            c19 c19Var = b19Var.b;
            if (c19Var == null) {
                c19Var = new c19(context);
                b19Var.b = c19Var;
            }
            if (c19Var.getParent() == null) {
                mqcVar.addView(b19Var.b);
            }
            return b19Var;
        }
        b19Var.a = false;
        c19 c19Var2 = b19Var.b;
        if (c19Var2 != null && c19Var2.getParent() != null) {
            mqcVar.removeView(b19Var.b);
        }
        if (b19Var.c == null) {
            z09 z09Var = new z09(e19Var, context, i, this.f);
            b19Var.c = z09Var;
            this.d.set(i, z09Var);
        }
        if (b19Var.c.getParent() == null) {
            mqcVar.addView(b19Var.c);
        }
        b19Var.c.getImageReceiver().x0 = true;
        int i3 = e19Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                vs5 vs5Var = (vs5) arrayList6.get(i3);
                b19Var.c.M = vs5Var != null;
                z = arrayList5.get(i3) == null;
                vs5 vs5Var2 = (vs5) arrayList4.get(i3);
                String str2 = (vs5Var2 == null || !(vs5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + e19Var.F0;
                z09 z09Var2 = b19Var.c;
                qlc qlcVar = (qlc) arrayList5.get(i3);
                vs5 vs5Var3 = (vs5) arrayList3.get(i3);
                vs5 vs5Var4 = (vs5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = z09Var2.a;
                if (qlcVar != null) {
                    imageReceiver.g0(qlcVar);
                } else {
                    imageReceiver.Y(vs5Var, null, vs5Var3, null, vs5Var4, str2, null, intValue, null, str3, 1);
                }
                z09Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
                b19Var.c.getImageReceiver().l1 = (byte) 2;
                z09 z09Var3 = b19Var.c;
                int i4 = e19Var.n1;
                int i5 = e19Var.o1;
                z09Var3.t(i4, i4, i5, i5);
                b19Var.c.setTag(Integer.valueOf(i2));
                return b19Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
            b19Var.c.getImageReceiver().l1 = (byte) 2;
            z09 z09Var32 = b19Var.c;
            int i42 = e19Var.n1;
            int i52 = e19Var.o1;
            z09Var32.t(i42, i42, i52, i52);
            b19Var.c.setTag(Integer.valueOf(i2));
            return b19Var;
        }
        lf0 lf0Var = this.g;
        Drawable t = lf0Var == null ? null : lf0Var.getImageReceiver().t();
        if (t instanceof en) {
            en enVar = (en) t;
            if (enVar.s()) {
                b19Var.c.setImageDrawable(t);
                enVar.f(b19Var.c);
                enVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    b19Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    z09 z09Var4 = b19Var.c;
                    if (z09Var4.I == null) {
                        z09Var4.I = new RadialProgress2(z09Var4, null);
                        RadialProgress2 radialProgress2 = b19Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        b19Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, b19Var.c.I);
                    }
                    if (e19Var.h1) {
                        e19Var.invalidate();
                    } else {
                        e19Var.postInvalidateOnAnimation();
                    }
                }
                b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
                b19Var.c.getImageReceiver().l1 = (byte) 2;
                z09 z09Var322 = b19Var.c;
                int i422 = e19Var.n1;
                int i522 = e19Var.o1;
                z09Var322.t(i422, i422, i522, i522);
                b19Var.c.setTag(Integer.valueOf(i2));
                return b19Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            vs5 vs5Var5 = (vs5) arrayList6.get(i3);
            b19Var.c.M = vs5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!e19Var.K0 || vs5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (vs5Var5.p == 2) {
                    str = "avatar";
                    vs5 vs5Var6 = (vs5) arrayList4.get(i3);
                    lf0 lf0Var2 = this.g;
                    i2 = k;
                    n = (lf0Var2 == null && e19Var.f1) ? lf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(e19Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        z09 z09Var5 = b19Var.c;
                        vs5 vs5Var7 = (vs5) arrayList6.get(i3);
                        vs5 vs5Var8 = (vs5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        z09Var5.getClass();
                        z09Var5.a.Y(vs5Var7, str, vs5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        z09Var5.f();
                    } else if (e19Var.L0 == null) {
                        z09 z09Var6 = b19Var.c;
                        qlc qlcVar2 = (qlc) arrayList5.get(i3);
                        vs5 vs5Var9 = (vs5) arrayList6.get(i3);
                        vs5 vs5Var10 = (vs5) arrayList3.get(i3);
                        vs5 vs5Var11 = e19Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = z09Var6.a;
                        if (qlcVar2 != null) {
                            imageReceiver2.g0(qlcVar2);
                        } else {
                            imageReceiver2.Y(vs5Var9, str, vs5Var10, null, vs5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        z09Var6.f();
                    } else {
                        String str4 = (vs5Var6 == null || !(vs5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        z09 z09Var7 = b19Var.c;
                        qlc qlcVar3 = (qlc) arrayList5.get(i3);
                        vs5 vs5Var12 = (vs5) arrayList3.get(i3);
                        vs5 vs5Var13 = (vs5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = z09Var7.a;
                        if (qlcVar3 != null) {
                            imageReceiver3.g0(qlcVar3);
                        } else {
                            imageReceiver3.Y(vs5Var5, null, vs5Var12, null, vs5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        z09Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
                    b19Var.c.getImageReceiver().l1 = (byte) 2;
                    z09 z09Var3222 = b19Var.c;
                    int i4222 = e19Var.n1;
                    int i5222 = e19Var.o1;
                    z09Var3222.t(i4222, i4222, i5222, i5222);
                    b19Var.c.setTag(Integer.valueOf(i2));
                    return b19Var;
                }
            }
            str = null;
            vs5 vs5Var62 = (vs5) arrayList4.get(i3);
            lf0 lf0Var22 = this.g;
            i2 = k;
            if (lf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(e19Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (e19Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
            b19Var.c.getImageReceiver().l1 = (byte) 2;
            z09 z09Var32222 = b19Var.c;
            int i42222 = e19Var.n1;
            int i52222 = e19Var.o1;
            z09Var32222.t(i42222, i42222, i52222, i52222);
            b19Var.c.setTag(Integer.valueOf(i2));
            return b19Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        b19Var.c.getImageReceiver().h1 = new fu8(this, (byte) 2);
        b19Var.c.getImageReceiver().l1 = (byte) 2;
        z09 z09Var322222 = b19Var.c;
        int i422222 = e19Var.n1;
        int i522222 = e19Var.o1;
        z09Var322222.t(i422222, i422222, i522222, i522222);
        b19Var.c.setTag(Integer.valueOf(i2));
        return b19Var;
    }

    @Override // b28
    public final boolean f(View view, Object obj) {
        b19 b19Var = (b19) obj;
        return b19Var.a ? view == b19Var.b : view == b19Var.c;
    }

    @Override // b28
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((lf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        e19 e19Var = this.h;
        int size = e19Var.Y0.size();
        if (e19Var.j1) {
            size++;
        }
        th7 th7Var = e19Var.T0;
        int max = Math.max(th7Var == null ? 0 : th7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new b19());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ek2
    public final int j() {
        e19 e19Var = this.h;
        int size = e19Var.Y0.size();
        if (e19Var.j1) {
            size++;
        }
        if (size >= 2) {
            return e19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
