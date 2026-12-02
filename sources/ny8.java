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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ny8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public af0 g;
    public final /* synthetic */ oy8 h;

    public ny8(oy8 oy8Var, Context context, rv8 rv8Var) {
        this.h = oy8Var;
        this.e = context;
        this.g = rv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        ly8 ly8Var = (ly8) obj;
        View view = ly8Var.b;
        if (view != null) {
            gocVar.removeView(view);
        }
        if (ly8Var.a) {
            return;
        }
        jy8 jy8Var = ly8Var.c;
        if (jy8Var.getImageReceiver().n0 != null) {
            Drawable t = jy8Var.getImageReceiver().t();
            if (t instanceof sm) {
                ((sm) t).w(jy8Var);
            }
        }
        jy8Var.setRoundRadius(0);
        gocVar.removeView(jy8Var);
        jy8Var.getImageReceiver().c();
    }

    @Override // tz7
    public final int b() {
        return this.c.size();
    }

    @Override // tz7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ly8) obj);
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
        ly8 ly8Var = (ly8) this.c.get(i);
        int k = k(i);
        oy8 oy8Var = this.h;
        boolean z3 = oy8Var.j1;
        SparseArray sparseArray2 = oy8Var.e1;
        ArrayList arrayList = oy8Var.c1;
        ArrayList arrayList2 = oy8Var.b1;
        ArrayList arrayList3 = oy8Var.Y0;
        ArrayList arrayList4 = oy8Var.Z0;
        ArrayList arrayList5 = oy8Var.a1;
        ArrayList arrayList6 = oy8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            ly8Var.a = true;
            my8 my8Var = ly8Var.b;
            if (my8Var == null) {
                my8Var = new my8(context);
                ly8Var.b = my8Var;
            }
            if (my8Var.getParent() == null) {
                gocVar.addView(ly8Var.b);
            }
            return ly8Var;
        }
        ly8Var.a = false;
        my8 my8Var2 = ly8Var.b;
        if (my8Var2 != null && my8Var2.getParent() != null) {
            gocVar.removeView(ly8Var.b);
        }
        if (ly8Var.c == null) {
            jy8 jy8Var = new jy8(oy8Var, context, i, this.f);
            ly8Var.c = jy8Var;
            this.d.set(i, jy8Var);
        }
        if (ly8Var.c.getParent() == null) {
            gocVar.addView(ly8Var.c);
        }
        ly8Var.c.getImageReceiver().x0 = true;
        int i3 = oy8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                dr5 dr5Var = (dr5) arrayList6.get(i3);
                ly8Var.c.M = dr5Var != null;
                z = arrayList5.get(i3) == null;
                dr5 dr5Var2 = (dr5) arrayList4.get(i3);
                String str2 = (dr5Var2 == null || !(dr5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + oy8Var.F0;
                jy8 jy8Var2 = ly8Var.c;
                jjc jjcVar = (jjc) arrayList5.get(i3);
                dr5 dr5Var3 = (dr5) arrayList3.get(i3);
                dr5 dr5Var4 = (dr5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = jy8Var2.a;
                if (jjcVar != null) {
                    imageReceiver.g0(jjcVar);
                } else {
                    imageReceiver.Y(dr5Var, null, dr5Var3, null, dr5Var4, str2, null, intValue, null, str3, 1);
                }
                jy8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                ly8Var.c.getImageReceiver().l1 = (byte) 2;
                jy8 jy8Var3 = ly8Var.c;
                int i4 = oy8Var.n1;
                int i5 = oy8Var.o1;
                jy8Var3.t(i4, i4, i5, i5);
                ly8Var.c.setTag(Integer.valueOf(i2));
                return ly8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
            ly8Var.c.getImageReceiver().l1 = (byte) 2;
            jy8 jy8Var32 = ly8Var.c;
            int i42 = oy8Var.n1;
            int i52 = oy8Var.o1;
            jy8Var32.t(i42, i42, i52, i52);
            ly8Var.c.setTag(Integer.valueOf(i2));
            return ly8Var;
        }
        af0 af0Var = this.g;
        Drawable t = af0Var == null ? null : af0Var.getImageReceiver().t();
        if (t instanceof sm) {
            sm smVar = (sm) t;
            if (smVar.s()) {
                ly8Var.c.setImageDrawable(t);
                smVar.f(ly8Var.c);
                smVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    ly8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    jy8 jy8Var4 = ly8Var.c;
                    if (jy8Var4.I == null) {
                        jy8Var4.I = new RadialProgress2(jy8Var4, null);
                        RadialProgress2 radialProgress2 = ly8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        ly8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, ly8Var.c.I);
                    }
                    if (oy8Var.h1) {
                        oy8Var.invalidate();
                    } else {
                        oy8Var.postInvalidateOnAnimation();
                    }
                }
                ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                ly8Var.c.getImageReceiver().l1 = (byte) 2;
                jy8 jy8Var322 = ly8Var.c;
                int i422 = oy8Var.n1;
                int i522 = oy8Var.o1;
                jy8Var322.t(i422, i422, i522, i522);
                ly8Var.c.setTag(Integer.valueOf(i2));
                return ly8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            dr5 dr5Var5 = (dr5) arrayList6.get(i3);
            ly8Var.c.M = dr5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!oy8Var.K0 || dr5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (dr5Var5.p == 2) {
                    str = "avatar";
                    dr5 dr5Var6 = (dr5) arrayList4.get(i3);
                    af0 af0Var2 = this.g;
                    i2 = k;
                    n = (af0Var2 == null && oy8Var.f1) ? af0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(oy8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        jy8 jy8Var5 = ly8Var.c;
                        dr5 dr5Var7 = (dr5) arrayList6.get(i3);
                        dr5 dr5Var8 = (dr5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        jy8Var5.getClass();
                        jy8Var5.a.Y(dr5Var7, str, dr5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        jy8Var5.f();
                    } else if (oy8Var.L0 == null) {
                        jy8 jy8Var6 = ly8Var.c;
                        jjc jjcVar2 = (jjc) arrayList5.get(i3);
                        dr5 dr5Var9 = (dr5) arrayList6.get(i3);
                        dr5 dr5Var10 = (dr5) arrayList3.get(i3);
                        dr5 dr5Var11 = oy8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = jy8Var6.a;
                        if (jjcVar2 != null) {
                            imageReceiver2.g0(jjcVar2);
                        } else {
                            imageReceiver2.Y(dr5Var9, str, dr5Var10, null, dr5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        jy8Var6.f();
                    } else {
                        String str4 = (dr5Var6 == null || !(dr5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        jy8 jy8Var7 = ly8Var.c;
                        jjc jjcVar3 = (jjc) arrayList5.get(i3);
                        dr5 dr5Var12 = (dr5) arrayList3.get(i3);
                        dr5 dr5Var13 = (dr5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = jy8Var7.a;
                        if (jjcVar3 != null) {
                            imageReceiver3.g0(jjcVar3);
                        } else {
                            imageReceiver3.Y(dr5Var5, null, dr5Var12, null, dr5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        jy8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
                    ly8Var.c.getImageReceiver().l1 = (byte) 2;
                    jy8 jy8Var3222 = ly8Var.c;
                    int i4222 = oy8Var.n1;
                    int i5222 = oy8Var.o1;
                    jy8Var3222.t(i4222, i4222, i5222, i5222);
                    ly8Var.c.setTag(Integer.valueOf(i2));
                    return ly8Var;
                }
            }
            str = null;
            dr5 dr5Var62 = (dr5) arrayList4.get(i3);
            af0 af0Var22 = this.g;
            i2 = k;
            if (af0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(oy8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (oy8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
            ly8Var.c.getImageReceiver().l1 = (byte) 2;
            jy8 jy8Var32222 = ly8Var.c;
            int i42222 = oy8Var.n1;
            int i52222 = oy8Var.o1;
            jy8Var32222.t(i42222, i42222, i52222, i52222);
            ly8Var.c.setTag(Integer.valueOf(i2));
            return ly8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        ly8Var.c.getImageReceiver().h1 = new gj4((Object) this, (byte) 28);
        ly8Var.c.getImageReceiver().l1 = (byte) 2;
        jy8 jy8Var322222 = ly8Var.c;
        int i422222 = oy8Var.n1;
        int i522222 = oy8Var.o1;
        jy8Var322222.t(i422222, i422222, i522222, i522222);
        ly8Var.c.setTag(Integer.valueOf(i2));
        return ly8Var;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        ly8 ly8Var = (ly8) obj;
        return ly8Var.a ? view == ly8Var.b : view == ly8Var.c;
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
                ((af0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        oy8 oy8Var = this.h;
        int size = oy8Var.Y0.size();
        if (oy8Var.j1) {
            size++;
        }
        ig7 ig7Var = oy8Var.T0;
        int max = Math.max(ig7Var == null ? 0 : ig7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new ly8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // vj2
    public final int j() {
        oy8 oy8Var = this.h;
        int size = oy8Var.Y0.size();
        if (oy8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return oy8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
