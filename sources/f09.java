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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f09 extends ak2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public gf0 g;
    public final /* synthetic */ g09 h;

    public f09(g09 g09Var, Context context, gx8 gx8Var) {
        this.h = g09Var;
        this.e = context;
        this.g = gx8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        d09 d09Var = (d09) obj;
        View view = d09Var.b;
        if (view != null) {
            cqcVar.removeView(view);
        }
        if (d09Var.a) {
            return;
        }
        b09 b09Var = d09Var.c;
        if (b09Var.getImageReceiver().n0 != null) {
            Drawable t = b09Var.getImageReceiver().t();
            if (t instanceof ym) {
                ((ym) t).w(b09Var);
            }
        }
        b09Var.setRoundRadius(0);
        cqcVar.removeView(b09Var);
        b09Var.getImageReceiver().c();
    }

    @Override // h18
    public final int b() {
        return this.c.size();
    }

    @Override // h18
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((d09) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // h18
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // h18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cqc cqcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        d09 d09Var = (d09) this.c.get(i);
        int k = k(i);
        g09 g09Var = this.h;
        boolean z3 = g09Var.j1;
        SparseArray sparseArray2 = g09Var.e1;
        ArrayList arrayList = g09Var.c1;
        ArrayList arrayList2 = g09Var.b1;
        ArrayList arrayList3 = g09Var.Y0;
        ArrayList arrayList4 = g09Var.Z0;
        ArrayList arrayList5 = g09Var.a1;
        ArrayList arrayList6 = g09Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            d09Var.a = true;
            e09 e09Var = d09Var.b;
            if (e09Var == null) {
                e09Var = new e09(context);
                d09Var.b = e09Var;
            }
            if (e09Var.getParent() == null) {
                cqcVar.addView(d09Var.b);
            }
            return d09Var;
        }
        d09Var.a = false;
        e09 e09Var2 = d09Var.b;
        if (e09Var2 != null && e09Var2.getParent() != null) {
            cqcVar.removeView(d09Var.b);
        }
        if (d09Var.c == null) {
            b09 b09Var = new b09(g09Var, context, i, this.f);
            d09Var.c = b09Var;
            this.d.set(i, b09Var);
        }
        if (d09Var.c.getParent() == null) {
            cqcVar.addView(d09Var.c);
        }
        d09Var.c.getImageReceiver().x0 = true;
        int i3 = g09Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                sr5 sr5Var = (sr5) arrayList6.get(i3);
                d09Var.c.M = sr5Var != null;
                z = arrayList5.get(i3) == null;
                sr5 sr5Var2 = (sr5) arrayList4.get(i3);
                String str2 = (sr5Var2 == null || !(sr5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + g09Var.F0;
                b09 b09Var2 = d09Var.c;
                flc flcVar = (flc) arrayList5.get(i3);
                sr5 sr5Var3 = (sr5) arrayList3.get(i3);
                sr5 sr5Var4 = (sr5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = b09Var2.a;
                if (flcVar != null) {
                    imageReceiver.g0(flcVar);
                } else {
                    imageReceiver.Y(sr5Var, null, sr5Var3, null, sr5Var4, str2, null, intValue, null, str3, 1);
                }
                b09Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
                d09Var.c.getImageReceiver().l1 = (byte) 2;
                b09 b09Var3 = d09Var.c;
                int i4 = g09Var.n1;
                int i5 = g09Var.o1;
                b09Var3.t(i4, i4, i5, i5);
                d09Var.c.setTag(Integer.valueOf(i2));
                return d09Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
            d09Var.c.getImageReceiver().l1 = (byte) 2;
            b09 b09Var32 = d09Var.c;
            int i42 = g09Var.n1;
            int i52 = g09Var.o1;
            b09Var32.t(i42, i42, i52, i52);
            d09Var.c.setTag(Integer.valueOf(i2));
            return d09Var;
        }
        gf0 gf0Var = this.g;
        Drawable t = gf0Var == null ? null : gf0Var.getImageReceiver().t();
        if (t instanceof ym) {
            ym ymVar = (ym) t;
            if (ymVar.s()) {
                d09Var.c.setImageDrawable(t);
                ymVar.f(d09Var.c);
                ymVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    d09Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    b09 b09Var4 = d09Var.c;
                    if (b09Var4.I == null) {
                        b09Var4.I = new RadialProgress2(b09Var4, null);
                        RadialProgress2 radialProgress2 = d09Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        d09Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, d09Var.c.I);
                    }
                    if (g09Var.h1) {
                        g09Var.invalidate();
                    } else {
                        g09Var.postInvalidateOnAnimation();
                    }
                }
                d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
                d09Var.c.getImageReceiver().l1 = (byte) 2;
                b09 b09Var322 = d09Var.c;
                int i422 = g09Var.n1;
                int i522 = g09Var.o1;
                b09Var322.t(i422, i422, i522, i522);
                d09Var.c.setTag(Integer.valueOf(i2));
                return d09Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            sr5 sr5Var5 = (sr5) arrayList6.get(i3);
            d09Var.c.M = sr5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!g09Var.K0 || sr5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (sr5Var5.p == 2) {
                    str = "avatar";
                    sr5 sr5Var6 = (sr5) arrayList4.get(i3);
                    gf0 gf0Var2 = this.g;
                    i2 = k;
                    n = (gf0Var2 == null && g09Var.f1) ? gf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(g09Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        b09 b09Var5 = d09Var.c;
                        sr5 sr5Var7 = (sr5) arrayList6.get(i3);
                        sr5 sr5Var8 = (sr5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        b09Var5.getClass();
                        b09Var5.a.Y(sr5Var7, str, sr5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        b09Var5.f();
                    } else if (g09Var.L0 == null) {
                        b09 b09Var6 = d09Var.c;
                        flc flcVar2 = (flc) arrayList5.get(i3);
                        sr5 sr5Var9 = (sr5) arrayList6.get(i3);
                        sr5 sr5Var10 = (sr5) arrayList3.get(i3);
                        sr5 sr5Var11 = g09Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = b09Var6.a;
                        if (flcVar2 != null) {
                            imageReceiver2.g0(flcVar2);
                        } else {
                            imageReceiver2.Y(sr5Var9, str, sr5Var10, null, sr5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        b09Var6.f();
                    } else {
                        String str4 = (sr5Var6 == null || !(sr5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        b09 b09Var7 = d09Var.c;
                        flc flcVar3 = (flc) arrayList5.get(i3);
                        sr5 sr5Var12 = (sr5) arrayList3.get(i3);
                        sr5 sr5Var13 = (sr5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = b09Var7.a;
                        if (flcVar3 != null) {
                            imageReceiver3.g0(flcVar3);
                        } else {
                            imageReceiver3.Y(sr5Var5, null, sr5Var12, null, sr5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        b09Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
                    d09Var.c.getImageReceiver().l1 = (byte) 2;
                    b09 b09Var3222 = d09Var.c;
                    int i4222 = g09Var.n1;
                    int i5222 = g09Var.o1;
                    b09Var3222.t(i4222, i4222, i5222, i5222);
                    d09Var.c.setTag(Integer.valueOf(i2));
                    return d09Var;
                }
            }
            str = null;
            sr5 sr5Var62 = (sr5) arrayList4.get(i3);
            gf0 gf0Var22 = this.g;
            i2 = k;
            if (gf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(g09Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (g09Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
            d09Var.c.getImageReceiver().l1 = (byte) 2;
            b09 b09Var32222 = d09Var.c;
            int i42222 = g09Var.n1;
            int i52222 = g09Var.o1;
            b09Var32222.t(i42222, i42222, i52222, i52222);
            d09Var.c.setTag(Integer.valueOf(i2));
            return d09Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        d09Var.c.getImageReceiver().h1 = new xu4((Object) this, (byte) 27);
        d09Var.c.getImageReceiver().l1 = (byte) 2;
        b09 b09Var322222 = d09Var.c;
        int i422222 = g09Var.n1;
        int i522222 = g09Var.o1;
        b09Var322222.t(i422222, i422222, i522222, i522222);
        d09Var.c.setTag(Integer.valueOf(i2));
        return d09Var;
    }

    @Override // h18
    public final boolean f(View view, Object obj) {
        d09 d09Var = (d09) obj;
        return d09Var.a ? view == d09Var.b : view == d09Var.c;
    }

    @Override // h18
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((gf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        g09 g09Var = this.h;
        int size = g09Var.Y0.size();
        if (g09Var.j1) {
            size++;
        }
        zg7 zg7Var = g09Var.T0;
        int max = Math.max(zg7Var == null ? 0 : zg7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new d09());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ak2
    public final int j() {
        g09 g09Var = this.h;
        int size = g09Var.Y0.size();
        if (g09Var.j1) {
            size++;
        }
        if (size >= 2) {
            return g09Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
