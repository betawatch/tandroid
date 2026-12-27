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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ka9 extends om2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public vg0 g;
    public final /* synthetic */ la9 h;

    public ka9(la9 la9Var, Context context, n79 n79Var) {
        this.h = la9Var;
        this.e = context;
        this.g = n79Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // ib8
    public final void a(poe poeVar, Object obj) {
        ia9 ia9Var = (ia9) obj;
        View view = ia9Var.b;
        if (view != null) {
            poeVar.removeView(view);
        }
        if (ia9Var.a) {
            return;
        }
        ga9 ga9Var = ia9Var.c;
        if (ga9Var.getImageReceiver().q0 != null) {
            Drawable s = ga9Var.getImageReceiver().s();
            if (s instanceof fo) {
                ((fo) s).w(ga9Var);
            }
        }
        ga9Var.setRoundRadius(0);
        poeVar.removeView(ga9Var);
        ga9Var.getImageReceiver().c();
    }

    @Override // ib8
    public final int b() {
        return this.c.size();
    }

    @Override // ib8
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ia9) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // ib8
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // ib8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(poe poeVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        ia9 ia9Var = (ia9) this.c.get(i);
        int k = k(i);
        la9 la9Var = this.h;
        boolean z3 = la9Var.m1;
        SparseArray sparseArray2 = la9Var.h1;
        ArrayList arrayList = la9Var.f1;
        ArrayList arrayList2 = la9Var.e1;
        ArrayList arrayList3 = la9Var.b1;
        ArrayList arrayList4 = la9Var.c1;
        ArrayList arrayList5 = la9Var.d1;
        ArrayList arrayList6 = la9Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            ia9Var.a = true;
            ja9 ja9Var = ia9Var.b;
            if (ja9Var == null) {
                ja9Var = new ja9(context);
                ia9Var.b = ja9Var;
            }
            if (ja9Var.getParent() == null) {
                poeVar.addView(ia9Var.b);
            }
            return ia9Var;
        }
        ia9Var.a = false;
        ja9 ja9Var2 = ia9Var.b;
        if (ja9Var2 != null && ja9Var2.getParent() != null) {
            poeVar.removeView(ia9Var.b);
        }
        if (ia9Var.c == null) {
            ga9 ga9Var = new ga9(la9Var, context, i, this.f);
            ia9Var.c = ga9Var;
            this.d.set(i, ga9Var);
        }
        if (ia9Var.c.getParent() == null) {
            poeVar.addView(ia9Var.c);
        }
        ia9Var.c.getImageReceiver().A0 = true;
        int i3 = la9Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                oz5 oz5Var = (oz5) arrayList6.get(i3);
                ia9Var.c.P = oz5Var != null;
                z = arrayList5.get(i3) == null;
                oz5 oz5Var2 = (oz5) arrayList4.get(i3);
                String str2 = (oz5Var2 == null || !(oz5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + la9Var.I0;
                ga9 ga9Var2 = ia9Var.c;
                jie jieVar = (jie) arrayList5.get(i3);
                oz5 oz5Var3 = (oz5) arrayList3.get(i3);
                oz5 oz5Var4 = (oz5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = ga9Var2.a;
                if (jieVar != null) {
                    imageReceiver.f0(jieVar);
                } else {
                    imageReceiver.X(oz5Var, null, oz5Var3, null, oz5Var4, str2, null, intValue, null, str3, 1);
                }
                ga9Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
                ia9Var.c.getImageReceiver().n1 = (byte) 2;
                ga9 ga9Var3 = ia9Var.c;
                int i4 = la9Var.q1;
                int i5 = la9Var.r1;
                ga9Var3.t(i4, i4, i5, i5);
                ia9Var.c.setTag(Integer.valueOf(i2));
                return ia9Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
            ia9Var.c.getImageReceiver().n1 = (byte) 2;
            ga9 ga9Var32 = ia9Var.c;
            int i42 = la9Var.q1;
            int i52 = la9Var.r1;
            ga9Var32.t(i42, i42, i52, i52);
            ia9Var.c.setTag(Integer.valueOf(i2));
            return ia9Var;
        }
        vg0 vg0Var = this.g;
        Drawable s = vg0Var == null ? null : vg0Var.getImageReceiver().s();
        if (s instanceof fo) {
            fo foVar = (fo) s;
            if (foVar.s()) {
                ia9Var.c.setImageDrawable(s);
                foVar.f(ia9Var.c);
                foVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    ia9Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    ga9 ga9Var4 = ia9Var.c;
                    if (ga9Var4.L == null) {
                        ga9Var4.L = new RadialProgress2(ga9Var4, null);
                        RadialProgress2 radialProgress2 = ia9Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        ia9Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, ia9Var.c.L);
                    }
                    if (la9Var.k1) {
                        la9Var.invalidate();
                    } else {
                        la9Var.postInvalidateOnAnimation();
                    }
                }
                ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
                ia9Var.c.getImageReceiver().n1 = (byte) 2;
                ga9 ga9Var322 = ia9Var.c;
                int i422 = la9Var.q1;
                int i522 = la9Var.r1;
                ga9Var322.t(i422, i422, i522, i522);
                ia9Var.c.setTag(Integer.valueOf(i2));
                return ia9Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            oz5 oz5Var5 = (oz5) arrayList6.get(i3);
            ia9Var.c.P = oz5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!la9Var.N0 || oz5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (oz5Var5.p == 2) {
                    str = "avatar";
                    oz5 oz5Var6 = (oz5) arrayList4.get(i3);
                    vg0 vg0Var2 = this.g;
                    i2 = k;
                    m = (vg0Var2 == null && la9Var.i1) ? vg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(la9Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        ga9 ga9Var5 = ia9Var.c;
                        oz5 oz5Var7 = (oz5) arrayList6.get(i3);
                        oz5 oz5Var8 = (oz5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        ga9Var5.getClass();
                        ga9Var5.a.X(oz5Var7, str, oz5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        ga9Var5.f();
                    } else if (la9Var.O0 == null) {
                        ga9 ga9Var6 = ia9Var.c;
                        jie jieVar2 = (jie) arrayList5.get(i3);
                        oz5 oz5Var9 = (oz5) arrayList6.get(i3);
                        oz5 oz5Var10 = (oz5) arrayList3.get(i3);
                        oz5 oz5Var11 = la9Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = ga9Var6.a;
                        if (jieVar2 != null) {
                            imageReceiver2.f0(jieVar2);
                        } else {
                            imageReceiver2.X(oz5Var9, str, oz5Var10, null, oz5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        ga9Var6.f();
                    } else {
                        String str4 = (oz5Var6 == null || !(oz5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        ga9 ga9Var7 = ia9Var.c;
                        jie jieVar3 = (jie) arrayList5.get(i3);
                        oz5 oz5Var12 = (oz5) arrayList3.get(i3);
                        oz5 oz5Var13 = (oz5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = ga9Var7.a;
                        if (jieVar3 != null) {
                            imageReceiver3.f0(jieVar3);
                        } else {
                            imageReceiver3.X(oz5Var5, null, oz5Var12, null, oz5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        ga9Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
                    ia9Var.c.getImageReceiver().n1 = (byte) 2;
                    ga9 ga9Var3222 = ia9Var.c;
                    int i4222 = la9Var.q1;
                    int i5222 = la9Var.r1;
                    ga9Var3222.t(i4222, i4222, i5222, i5222);
                    ia9Var.c.setTag(Integer.valueOf(i2));
                    return ia9Var;
                }
            }
            str = null;
            oz5 oz5Var62 = (oz5) arrayList4.get(i3);
            vg0 vg0Var22 = this.g;
            i2 = k;
            if (vg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(la9Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (la9Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
            ia9Var.c.getImageReceiver().n1 = (byte) 2;
            ga9 ga9Var32222 = ia9Var.c;
            int i42222 = la9Var.q1;
            int i52222 = la9Var.r1;
            ga9Var32222.t(i42222, i42222, i52222, i52222);
            ia9Var.c.setTag(Integer.valueOf(i2));
            return ia9Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        ia9Var.c.getImageReceiver().k1 = new zl8(this, (byte) 8);
        ia9Var.c.getImageReceiver().n1 = (byte) 2;
        ga9 ga9Var322222 = ia9Var.c;
        int i422222 = la9Var.q1;
        int i522222 = la9Var.r1;
        ga9Var322222.t(i422222, i422222, i522222, i522222);
        ia9Var.c.setTag(Integer.valueOf(i2));
        return ia9Var;
    }

    @Override // ib8
    public final boolean f(View view, Object obj) {
        ia9 ia9Var = (ia9) obj;
        return ia9Var.a ? view == ia9Var.b : view == ia9Var.c;
    }

    @Override // ib8
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((vg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        la9 la9Var = this.h;
        int size = la9Var.b1.size();
        if (la9Var.m1) {
            size++;
        }
        tp7 tp7Var = la9Var.W0;
        int max = Math.max(tp7Var == null ? 0 : tp7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new ia9());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // om2
    public final int j() {
        la9 la9Var = this.h;
        int size = la9Var.b1.size();
        if (la9Var.m1) {
            size++;
        }
        if (size >= 2) {
            return la9Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
