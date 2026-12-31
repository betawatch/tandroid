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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dy8 extends pi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public wf0 g;
    public final /* synthetic */ ey8 h;

    public dy8(ey8 ey8Var, Context context, ov8 ov8Var) {
        this.h = ey8Var;
        this.e = context;
        this.g = ov8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // y08
    public final void a(erf erfVar, Object obj) {
        by8 by8Var = (by8) obj;
        View view = by8Var.b;
        if (view != null) {
            erfVar.removeView(view);
        }
        if (by8Var.a) {
            return;
        }
        zx8 zx8Var = by8Var.c;
        if (zx8Var.getImageReceiver().q0 != null) {
            Drawable s = zx8Var.getImageReceiver().s();
            if (s instanceof tn) {
                ((tn) s).w(zx8Var);
            }
        }
        zx8Var.setRoundRadius(0);
        erfVar.removeView(zx8Var);
        zx8Var.getImageReceiver().c();
    }

    @Override // y08
    public final int b() {
        return this.c.size();
    }

    @Override // y08
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((by8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // y08
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // y08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(erf erfVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        by8 by8Var = (by8) this.c.get(i);
        int k = k(i);
        ey8 ey8Var = this.h;
        boolean z3 = ey8Var.m1;
        SparseArray sparseArray2 = ey8Var.h1;
        ArrayList arrayList = ey8Var.f1;
        ArrayList arrayList2 = ey8Var.e1;
        ArrayList arrayList3 = ey8Var.b1;
        ArrayList arrayList4 = ey8Var.c1;
        ArrayList arrayList5 = ey8Var.d1;
        ArrayList arrayList6 = ey8Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            by8Var.a = true;
            cy8 cy8Var = by8Var.b;
            if (cy8Var == null) {
                cy8Var = new cy8(context);
                by8Var.b = cy8Var;
            }
            if (cy8Var.getParent() == null) {
                erfVar.addView(by8Var.b);
            }
            return by8Var;
        }
        by8Var.a = false;
        cy8 cy8Var2 = by8Var.b;
        if (cy8Var2 != null && cy8Var2.getParent() != null) {
            erfVar.removeView(by8Var.b);
        }
        if (by8Var.c == null) {
            zx8 zx8Var = new zx8(ey8Var, context, i, this.f);
            by8Var.c = zx8Var;
            this.d.set(i, zx8Var);
        }
        if (by8Var.c.getParent() == null) {
            erfVar.addView(by8Var.c);
        }
        by8Var.c.getImageReceiver().A0 = true;
        int i3 = ey8Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                tq5 tq5Var = (tq5) arrayList6.get(i3);
                by8Var.c.P = tq5Var != null;
                z = arrayList5.get(i3) == null;
                tq5 tq5Var2 = (tq5) arrayList4.get(i3);
                String str2 = (tq5Var2 == null || !(tq5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + ey8Var.I0;
                zx8 zx8Var2 = by8Var.c;
                qkf qkfVar = (qkf) arrayList5.get(i3);
                tq5 tq5Var3 = (tq5) arrayList3.get(i3);
                tq5 tq5Var4 = (tq5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = zx8Var2.a;
                if (qkfVar != null) {
                    imageReceiver.e0(qkfVar);
                } else {
                    imageReceiver.W(tq5Var, null, tq5Var3, null, tq5Var4, str2, null, intValue, null, str3, 1);
                }
                zx8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
                by8Var.c.getImageReceiver().n1 = (byte) 2;
                zx8 zx8Var3 = by8Var.c;
                int i4 = ey8Var.q1;
                int i5 = ey8Var.r1;
                zx8Var3.t(i4, i4, i5, i5);
                by8Var.c.setTag(Integer.valueOf(i2));
                return by8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
            by8Var.c.getImageReceiver().n1 = (byte) 2;
            zx8 zx8Var32 = by8Var.c;
            int i42 = ey8Var.q1;
            int i52 = ey8Var.r1;
            zx8Var32.t(i42, i42, i52, i52);
            by8Var.c.setTag(Integer.valueOf(i2));
            return by8Var;
        }
        wf0 wf0Var = this.g;
        Drawable s = wf0Var == null ? null : wf0Var.getImageReceiver().s();
        if (s instanceof tn) {
            tn tnVar = (tn) s;
            if (tnVar.s()) {
                by8Var.c.setImageDrawable(s);
                tnVar.f(by8Var.c);
                tnVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    by8Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    zx8 zx8Var4 = by8Var.c;
                    if (zx8Var4.L == null) {
                        zx8Var4.L = new RadialProgress2(zx8Var4, null);
                        RadialProgress2 radialProgress2 = by8Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        by8Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, by8Var.c.L);
                    }
                    if (ey8Var.k1) {
                        ey8Var.invalidate();
                    } else {
                        ey8Var.postInvalidateOnAnimation();
                    }
                }
                by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
                by8Var.c.getImageReceiver().n1 = (byte) 2;
                zx8 zx8Var322 = by8Var.c;
                int i422 = ey8Var.q1;
                int i522 = ey8Var.r1;
                zx8Var322.t(i422, i422, i522, i522);
                by8Var.c.setTag(Integer.valueOf(i2));
                return by8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            tq5 tq5Var5 = (tq5) arrayList6.get(i3);
            by8Var.c.P = tq5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!ey8Var.N0 || tq5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (tq5Var5.p == 2) {
                    str = "avatar";
                    tq5 tq5Var6 = (tq5) arrayList4.get(i3);
                    wf0 wf0Var2 = this.g;
                    i2 = k;
                    m = (wf0Var2 == null && ey8Var.i1) ? wf0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(ey8Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        zx8 zx8Var5 = by8Var.c;
                        tq5 tq5Var7 = (tq5) arrayList6.get(i3);
                        tq5 tq5Var8 = (tq5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        zx8Var5.getClass();
                        zx8Var5.a.W(tq5Var7, str, tq5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        zx8Var5.f();
                    } else if (ey8Var.O0 == null) {
                        zx8 zx8Var6 = by8Var.c;
                        qkf qkfVar2 = (qkf) arrayList5.get(i3);
                        tq5 tq5Var9 = (tq5) arrayList6.get(i3);
                        tq5 tq5Var10 = (tq5) arrayList3.get(i3);
                        tq5 tq5Var11 = ey8Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = zx8Var6.a;
                        if (qkfVar2 != null) {
                            imageReceiver2.e0(qkfVar2);
                        } else {
                            imageReceiver2.W(tq5Var9, str, tq5Var10, null, tq5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        zx8Var6.f();
                    } else {
                        String str4 = (tq5Var6 == null || !(tq5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        zx8 zx8Var7 = by8Var.c;
                        qkf qkfVar3 = (qkf) arrayList5.get(i3);
                        tq5 tq5Var12 = (tq5) arrayList3.get(i3);
                        tq5 tq5Var13 = (tq5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = zx8Var7.a;
                        if (qkfVar3 != null) {
                            imageReceiver3.e0(qkfVar3);
                        } else {
                            imageReceiver3.W(tq5Var5, null, tq5Var12, null, tq5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        zx8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
                    by8Var.c.getImageReceiver().n1 = (byte) 2;
                    zx8 zx8Var3222 = by8Var.c;
                    int i4222 = ey8Var.q1;
                    int i5222 = ey8Var.r1;
                    zx8Var3222.t(i4222, i4222, i5222, i5222);
                    by8Var.c.setTag(Integer.valueOf(i2));
                    return by8Var;
                }
            }
            str = null;
            tq5 tq5Var62 = (tq5) arrayList4.get(i3);
            wf0 wf0Var22 = this.g;
            i2 = k;
            if (wf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(ey8Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (ey8Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
            by8Var.c.getImageReceiver().n1 = (byte) 2;
            zx8 zx8Var32222 = by8Var.c;
            int i42222 = ey8Var.q1;
            int i52222 = ey8Var.r1;
            zx8Var32222.t(i42222, i42222, i52222, i52222);
            by8Var.c.setTag(Integer.valueOf(i2));
            return by8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        by8Var.c.getImageReceiver().k1 = new ej4(this, (byte) 28);
        by8Var.c.getImageReceiver().n1 = (byte) 2;
        zx8 zx8Var322222 = by8Var.c;
        int i422222 = ey8Var.q1;
        int i522222 = ey8Var.r1;
        zx8Var322222.t(i422222, i422222, i522222, i522222);
        by8Var.c.setTag(Integer.valueOf(i2));
        return by8Var;
    }

    @Override // y08
    public final boolean f(View view, Object obj) {
        by8 by8Var = (by8) obj;
        return by8Var.a ? view == by8Var.b : view == by8Var.c;
    }

    @Override // y08
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((wf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        ey8 ey8Var = this.h;
        int size = ey8Var.b1.size();
        if (ey8Var.m1) {
            size++;
        }
        pf7 pf7Var = ey8Var.W0;
        int max = Math.max(pf7Var == null ? 0 : pf7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new by8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // pi2
    public final int j() {
        ey8 ey8Var = this.h;
        int size = ey8Var.b1.size();
        if (ey8Var.m1) {
            size++;
        }
        if (size >= 2) {
            return ey8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
