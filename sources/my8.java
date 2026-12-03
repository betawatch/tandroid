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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class my8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public af0 g;
    public final /* synthetic */ ny8 h;

    public my8(ny8 ny8Var, Context context, qv8 qv8Var) {
        this.h = ny8Var;
        this.e = context;
        this.g = qv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        ky8 ky8Var = (ky8) obj;
        View view = ky8Var.b;
        if (view != null) {
            focVar.removeView(view);
        }
        if (ky8Var.a) {
            return;
        }
        iy8 iy8Var = ky8Var.c;
        if (iy8Var.getImageReceiver().n0 != null) {
            Drawable t = iy8Var.getImageReceiver().t();
            if (t instanceof sm) {
                ((sm) t).w(iy8Var);
            }
        }
        iy8Var.setRoundRadius(0);
        focVar.removeView(iy8Var);
        iy8Var.getImageReceiver().c();
    }

    @Override // sz7
    public final int b() {
        return this.c.size();
    }

    @Override // sz7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ky8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // sz7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // sz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(foc focVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        ky8 ky8Var = (ky8) this.c.get(i);
        int k = k(i);
        ny8 ny8Var = this.h;
        boolean z3 = ny8Var.j1;
        SparseArray sparseArray2 = ny8Var.e1;
        ArrayList arrayList = ny8Var.c1;
        ArrayList arrayList2 = ny8Var.b1;
        ArrayList arrayList3 = ny8Var.Y0;
        ArrayList arrayList4 = ny8Var.Z0;
        ArrayList arrayList5 = ny8Var.a1;
        ArrayList arrayList6 = ny8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            ky8Var.a = true;
            ly8 ly8Var = ky8Var.b;
            if (ly8Var == null) {
                ly8Var = new ly8(context);
                ky8Var.b = ly8Var;
            }
            if (ly8Var.getParent() == null) {
                focVar.addView(ky8Var.b);
            }
            return ky8Var;
        }
        ky8Var.a = false;
        ly8 ly8Var2 = ky8Var.b;
        if (ly8Var2 != null && ly8Var2.getParent() != null) {
            focVar.removeView(ky8Var.b);
        }
        if (ky8Var.c == null) {
            iy8 iy8Var = new iy8(ny8Var, context, i, this.f);
            ky8Var.c = iy8Var;
            this.d.set(i, iy8Var);
        }
        if (ky8Var.c.getParent() == null) {
            focVar.addView(ky8Var.c);
        }
        ky8Var.c.getImageReceiver().x0 = true;
        int i3 = ny8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                cr5 cr5Var = (cr5) arrayList6.get(i3);
                ky8Var.c.M = cr5Var != null;
                z = arrayList5.get(i3) == null;
                cr5 cr5Var2 = (cr5) arrayList4.get(i3);
                String str2 = (cr5Var2 == null || !(cr5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + ny8Var.F0;
                iy8 iy8Var2 = ky8Var.c;
                ijc ijcVar = (ijc) arrayList5.get(i3);
                cr5 cr5Var3 = (cr5) arrayList3.get(i3);
                cr5 cr5Var4 = (cr5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = iy8Var2.a;
                if (ijcVar != null) {
                    imageReceiver.g0(ijcVar);
                } else {
                    imageReceiver.Y(cr5Var, null, cr5Var3, null, cr5Var4, str2, null, intValue, null, str3, 1);
                }
                iy8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
                ky8Var.c.getImageReceiver().l1 = (byte) 2;
                iy8 iy8Var3 = ky8Var.c;
                int i4 = ny8Var.n1;
                int i5 = ny8Var.o1;
                iy8Var3.t(i4, i4, i5, i5);
                ky8Var.c.setTag(Integer.valueOf(i2));
                return ky8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
            ky8Var.c.getImageReceiver().l1 = (byte) 2;
            iy8 iy8Var32 = ky8Var.c;
            int i42 = ny8Var.n1;
            int i52 = ny8Var.o1;
            iy8Var32.t(i42, i42, i52, i52);
            ky8Var.c.setTag(Integer.valueOf(i2));
            return ky8Var;
        }
        af0 af0Var = this.g;
        Drawable t = af0Var == null ? null : af0Var.getImageReceiver().t();
        if (t instanceof sm) {
            sm smVar = (sm) t;
            if (smVar.s()) {
                ky8Var.c.setImageDrawable(t);
                smVar.f(ky8Var.c);
                smVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    ky8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    iy8 iy8Var4 = ky8Var.c;
                    if (iy8Var4.I == null) {
                        iy8Var4.I = new RadialProgress2(iy8Var4, null);
                        RadialProgress2 radialProgress2 = ky8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        ky8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, ky8Var.c.I);
                    }
                    if (ny8Var.h1) {
                        ny8Var.invalidate();
                    } else {
                        ny8Var.postInvalidateOnAnimation();
                    }
                }
                ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
                ky8Var.c.getImageReceiver().l1 = (byte) 2;
                iy8 iy8Var322 = ky8Var.c;
                int i422 = ny8Var.n1;
                int i522 = ny8Var.o1;
                iy8Var322.t(i422, i422, i522, i522);
                ky8Var.c.setTag(Integer.valueOf(i2));
                return ky8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            cr5 cr5Var5 = (cr5) arrayList6.get(i3);
            ky8Var.c.M = cr5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!ny8Var.K0 || cr5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (cr5Var5.p == 2) {
                    str = "avatar";
                    cr5 cr5Var6 = (cr5) arrayList4.get(i3);
                    af0 af0Var2 = this.g;
                    i2 = k;
                    n = (af0Var2 == null && ny8Var.f1) ? af0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(ny8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        iy8 iy8Var5 = ky8Var.c;
                        cr5 cr5Var7 = (cr5) arrayList6.get(i3);
                        cr5 cr5Var8 = (cr5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        iy8Var5.getClass();
                        iy8Var5.a.Y(cr5Var7, str, cr5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        iy8Var5.f();
                    } else if (ny8Var.L0 == null) {
                        iy8 iy8Var6 = ky8Var.c;
                        ijc ijcVar2 = (ijc) arrayList5.get(i3);
                        cr5 cr5Var9 = (cr5) arrayList6.get(i3);
                        cr5 cr5Var10 = (cr5) arrayList3.get(i3);
                        cr5 cr5Var11 = ny8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = iy8Var6.a;
                        if (ijcVar2 != null) {
                            imageReceiver2.g0(ijcVar2);
                        } else {
                            imageReceiver2.Y(cr5Var9, str, cr5Var10, null, cr5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        iy8Var6.f();
                    } else {
                        String str4 = (cr5Var6 == null || !(cr5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        iy8 iy8Var7 = ky8Var.c;
                        ijc ijcVar3 = (ijc) arrayList5.get(i3);
                        cr5 cr5Var12 = (cr5) arrayList3.get(i3);
                        cr5 cr5Var13 = (cr5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = iy8Var7.a;
                        if (ijcVar3 != null) {
                            imageReceiver3.g0(ijcVar3);
                        } else {
                            imageReceiver3.Y(cr5Var5, null, cr5Var12, null, cr5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        iy8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
                    ky8Var.c.getImageReceiver().l1 = (byte) 2;
                    iy8 iy8Var3222 = ky8Var.c;
                    int i4222 = ny8Var.n1;
                    int i5222 = ny8Var.o1;
                    iy8Var3222.t(i4222, i4222, i5222, i5222);
                    ky8Var.c.setTag(Integer.valueOf(i2));
                    return ky8Var;
                }
            }
            str = null;
            cr5 cr5Var62 = (cr5) arrayList4.get(i3);
            af0 af0Var22 = this.g;
            i2 = k;
            if (af0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(ny8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (ny8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
            ky8Var.c.getImageReceiver().l1 = (byte) 2;
            iy8 iy8Var32222 = ky8Var.c;
            int i42222 = ny8Var.n1;
            int i52222 = ny8Var.o1;
            iy8Var32222.t(i42222, i42222, i52222, i52222);
            ky8Var.c.setTag(Integer.valueOf(i2));
            return ky8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        ky8Var.c.getImageReceiver().h1 = new fj4((Object) this, (byte) 28);
        ky8Var.c.getImageReceiver().l1 = (byte) 2;
        iy8 iy8Var322222 = ky8Var.c;
        int i422222 = ny8Var.n1;
        int i522222 = ny8Var.o1;
        iy8Var322222.t(i422222, i422222, i522222, i522222);
        ky8Var.c.setTag(Integer.valueOf(i2));
        return ky8Var;
    }

    @Override // sz7
    public final boolean f(View view, Object obj) {
        ky8 ky8Var = (ky8) obj;
        return ky8Var.a ? view == ky8Var.b : view == ky8Var.c;
    }

    @Override // sz7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((af0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        ny8 ny8Var = this.h;
        int size = ny8Var.Y0.size();
        if (ny8Var.j1) {
            size++;
        }
        hg7 hg7Var = ny8Var.T0;
        int max = Math.max(hg7Var == null ? 0 : hg7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new ky8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // vj2
    public final int j() {
        ny8 ny8Var = this.h;
        int size = ny8Var.Y0.size();
        if (ny8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return ny8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
