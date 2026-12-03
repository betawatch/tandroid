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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oy8 extends wj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public bf0 g;
    public final /* synthetic */ py8 h;

    public oy8(py8 py8Var, Context context, rv8 rv8Var) {
        this.h = py8Var;
        this.e = context;
        this.g = rv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        my8 my8Var = (my8) obj;
        View view = my8Var.b;
        if (view != null) {
            gocVar.removeView(view);
        }
        if (my8Var.a) {
            return;
        }
        ky8 ky8Var = my8Var.c;
        if (ky8Var.getImageReceiver().n0 != null) {
            Drawable t = ky8Var.getImageReceiver().t();
            if (t instanceof tm) {
                ((tm) t).w(ky8Var);
            }
        }
        ky8Var.setRoundRadius(0);
        gocVar.removeView(ky8Var);
        ky8Var.getImageReceiver().c();
    }

    @Override // tz7
    public final int b() {
        return this.c.size();
    }

    @Override // tz7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((my8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // tz7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // tz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(goc gocVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        my8 my8Var = (my8) this.c.get(i);
        int k = k(i);
        py8 py8Var = this.h;
        boolean z3 = py8Var.j1;
        SparseArray sparseArray2 = py8Var.e1;
        ArrayList arrayList = py8Var.c1;
        ArrayList arrayList2 = py8Var.b1;
        ArrayList arrayList3 = py8Var.Y0;
        ArrayList arrayList4 = py8Var.Z0;
        ArrayList arrayList5 = py8Var.a1;
        ArrayList arrayList6 = py8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            my8Var.a = true;
            ny8 ny8Var = my8Var.b;
            if (ny8Var == null) {
                ny8Var = new ny8(context);
                my8Var.b = ny8Var;
            }
            if (ny8Var.getParent() == null) {
                gocVar.addView(my8Var.b);
            }
            return my8Var;
        }
        my8Var.a = false;
        ny8 ny8Var2 = my8Var.b;
        if (ny8Var2 != null && ny8Var2.getParent() != null) {
            gocVar.removeView(my8Var.b);
        }
        if (my8Var.c == null) {
            ky8 ky8Var = new ky8(py8Var, context, i, this.f);
            my8Var.c = ky8Var;
            this.d.set(i, ky8Var);
        }
        if (my8Var.c.getParent() == null) {
            gocVar.addView(my8Var.c);
        }
        my8Var.c.getImageReceiver().x0 = true;
        int i3 = py8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                er5 er5Var = (er5) arrayList6.get(i3);
                my8Var.c.M = er5Var != null;
                z = arrayList5.get(i3) == null;
                er5 er5Var2 = (er5) arrayList4.get(i3);
                String str2 = (er5Var2 == null || !(er5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + py8Var.F0;
                ky8 ky8Var2 = my8Var.c;
                jjc jjcVar = (jjc) arrayList5.get(i3);
                er5 er5Var3 = (er5) arrayList3.get(i3);
                er5 er5Var4 = (er5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = ky8Var2.a;
                if (jjcVar != null) {
                    imageReceiver.g0(jjcVar);
                } else {
                    imageReceiver.Y(er5Var, null, er5Var3, null, er5Var4, str2, null, intValue, null, str3, 1);
                }
                ky8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                my8Var.c.getImageReceiver().l1 = (byte) 2;
                ky8 ky8Var3 = my8Var.c;
                int i4 = py8Var.n1;
                int i5 = py8Var.o1;
                ky8Var3.t(i4, i4, i5, i5);
                my8Var.c.setTag(Integer.valueOf(i2));
                return my8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
            my8Var.c.getImageReceiver().l1 = (byte) 2;
            ky8 ky8Var32 = my8Var.c;
            int i42 = py8Var.n1;
            int i52 = py8Var.o1;
            ky8Var32.t(i42, i42, i52, i52);
            my8Var.c.setTag(Integer.valueOf(i2));
            return my8Var;
        }
        bf0 bf0Var = this.g;
        Drawable t = bf0Var == null ? null : bf0Var.getImageReceiver().t();
        if (t instanceof tm) {
            tm tmVar = (tm) t;
            if (tmVar.s()) {
                my8Var.c.setImageDrawable(t);
                tmVar.f(my8Var.c);
                tmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    my8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    ky8 ky8Var4 = my8Var.c;
                    if (ky8Var4.I == null) {
                        ky8Var4.I = new RadialProgress2(ky8Var4, null);
                        RadialProgress2 radialProgress2 = my8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        my8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, my8Var.c.I);
                    }
                    if (py8Var.h1) {
                        py8Var.invalidate();
                    } else {
                        py8Var.postInvalidateOnAnimation();
                    }
                }
                my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                my8Var.c.getImageReceiver().l1 = (byte) 2;
                ky8 ky8Var322 = my8Var.c;
                int i422 = py8Var.n1;
                int i522 = py8Var.o1;
                ky8Var322.t(i422, i422, i522, i522);
                my8Var.c.setTag(Integer.valueOf(i2));
                return my8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            er5 er5Var5 = (er5) arrayList6.get(i3);
            my8Var.c.M = er5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!py8Var.K0 || er5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (er5Var5.p == 2) {
                    str = "avatar";
                    er5 er5Var6 = (er5) arrayList4.get(i3);
                    bf0 bf0Var2 = this.g;
                    i2 = k;
                    n = (bf0Var2 == null && py8Var.f1) ? bf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(py8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        ky8 ky8Var5 = my8Var.c;
                        er5 er5Var7 = (er5) arrayList6.get(i3);
                        er5 er5Var8 = (er5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        ky8Var5.getClass();
                        ky8Var5.a.Y(er5Var7, str, er5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        ky8Var5.f();
                    } else if (py8Var.L0 == null) {
                        ky8 ky8Var6 = my8Var.c;
                        jjc jjcVar2 = (jjc) arrayList5.get(i3);
                        er5 er5Var9 = (er5) arrayList6.get(i3);
                        er5 er5Var10 = (er5) arrayList3.get(i3);
                        er5 er5Var11 = py8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = ky8Var6.a;
                        if (jjcVar2 != null) {
                            imageReceiver2.g0(jjcVar2);
                        } else {
                            imageReceiver2.Y(er5Var9, str, er5Var10, null, er5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        ky8Var6.f();
                    } else {
                        String str4 = (er5Var6 == null || !(er5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        ky8 ky8Var7 = my8Var.c;
                        jjc jjcVar3 = (jjc) arrayList5.get(i3);
                        er5 er5Var12 = (er5) arrayList3.get(i3);
                        er5 er5Var13 = (er5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = ky8Var7.a;
                        if (jjcVar3 != null) {
                            imageReceiver3.g0(jjcVar3);
                        } else {
                            imageReceiver3.Y(er5Var5, null, er5Var12, null, er5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        ky8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                    my8Var.c.getImageReceiver().l1 = (byte) 2;
                    ky8 ky8Var3222 = my8Var.c;
                    int i4222 = py8Var.n1;
                    int i5222 = py8Var.o1;
                    ky8Var3222.t(i4222, i4222, i5222, i5222);
                    my8Var.c.setTag(Integer.valueOf(i2));
                    return my8Var;
                }
            }
            str = null;
            er5 er5Var62 = (er5) arrayList4.get(i3);
            bf0 bf0Var22 = this.g;
            i2 = k;
            if (bf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(py8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (py8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
            my8Var.c.getImageReceiver().l1 = (byte) 2;
            ky8 ky8Var32222 = my8Var.c;
            int i42222 = py8Var.n1;
            int i52222 = py8Var.o1;
            ky8Var32222.t(i42222, i42222, i52222, i52222);
            my8Var.c.setTag(Integer.valueOf(i2));
            return my8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        my8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
        my8Var.c.getImageReceiver().l1 = (byte) 2;
        ky8 ky8Var322222 = my8Var.c;
        int i422222 = py8Var.n1;
        int i522222 = py8Var.o1;
        ky8Var322222.t(i422222, i422222, i522222, i522222);
        my8Var.c.setTag(Integer.valueOf(i2));
        return my8Var;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        my8 my8Var = (my8) obj;
        return my8Var.a ? view == my8Var.b : view == my8Var.c;
    }

    @Override // tz7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((bf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        py8 py8Var = this.h;
        int size = py8Var.Y0.size();
        if (py8Var.j1) {
            size++;
        }
        jg7 jg7Var = py8Var.T0;
        int max = Math.max(jg7Var == null ? 0 : jg7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new my8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // wj2
    public final int j() {
        py8 py8Var = this.h;
        int size = py8Var.Y0.size();
        if (py8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return py8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
