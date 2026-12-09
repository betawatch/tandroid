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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o19 extends ek2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public lf0 g;
    public final /* synthetic */ p19 h;

    public o19(p19 p19Var, Context context, my8 my8Var) {
        this.h = p19Var;
        this.e = context;
        this.g = my8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // m28
    public final void a(wqc wqcVar, Object obj) {
        l19 l19Var = (l19) obj;
        View view = l19Var.b;
        if (view != null) {
            wqcVar.removeView(view);
        }
        if (l19Var.a) {
            return;
        }
        j19 j19Var = l19Var.c;
        if (j19Var.getImageReceiver().n0 != null) {
            Drawable t = j19Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(j19Var);
            }
        }
        j19Var.setRoundRadius(0);
        wqcVar.removeView(j19Var);
        j19Var.getImageReceiver().c();
    }

    @Override // m28
    public final int b() {
        return this.c.size();
    }

    @Override // m28
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((l19) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // m28
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // m28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(wqc wqcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        String str;
        Bitmap n;
        l19 l19Var = (l19) this.c.get(i);
        int k = k(i);
        p19 p19Var = this.h;
        boolean z2 = p19Var.j1;
        SparseArray sparseArray2 = p19Var.e1;
        ArrayList arrayList = p19Var.c1;
        ArrayList arrayList2 = p19Var.b1;
        ArrayList arrayList3 = p19Var.Y0;
        ArrayList arrayList4 = p19Var.Z0;
        ArrayList arrayList5 = p19Var.a1;
        ArrayList arrayList6 = p19Var.X0;
        Context context = this.e;
        if (z2 && k == 0) {
            l19Var.a = true;
            m19 m19Var = l19Var.b;
            if (m19Var == null) {
                m19Var = new m19(context);
                l19Var.b = m19Var;
            }
            if (m19Var.getParent() == null) {
                wqcVar.addView(l19Var.b);
            }
            return l19Var;
        }
        l19Var.a = false;
        m19 m19Var2 = l19Var.b;
        if (m19Var2 != null && m19Var2.getParent() != null) {
            wqcVar.removeView(l19Var.b);
        }
        if (l19Var.c == null) {
            j19 j19Var = new j19(p19Var, context, i, this.f);
            l19Var.c = j19Var;
            this.d.set(i, j19Var);
        }
        if (l19Var.c.getParent() == null) {
            wqcVar.addView(l19Var.c);
        }
        l19Var.c.getImageReceiver().x0 = true;
        int i3 = p19Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                ws5 ws5Var = (ws5) arrayList6.get(i3);
                l19Var.c.M = ws5Var != null;
                boolean z3 = arrayList5.get(i3) == null;
                ws5 ws5Var2 = (ws5) arrayList4.get(i3);
                String str2 = (ws5Var2 == null || !(ws5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + p19Var.F0;
                j19 j19Var2 = l19Var.c;
                zlc zlcVar = (zlc) arrayList5.get(i3);
                ws5 ws5Var3 = (ws5) arrayList3.get(i3);
                ws5 ws5Var4 = (ws5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = j19Var2.a;
                if (zlcVar != null) {
                    imageReceiver.g0(zlcVar);
                } else {
                    imageReceiver.Y(ws5Var, null, ws5Var3, null, ws5Var4, str2, null, intValue, null, str3, 1);
                }
                j19Var2.f();
                z = z3;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
                l19Var.c.getImageReceiver().l1 = (byte) 2;
                j19 j19Var3 = l19Var.c;
                int i4 = p19Var.n1;
                int i5 = p19Var.o1;
                j19Var3.t(i4, i4, i5, i5);
                l19Var.c.setTag(Integer.valueOf(i2));
                return l19Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
            l19Var.c.getImageReceiver().l1 = (byte) 2;
            j19 j19Var32 = l19Var.c;
            int i42 = p19Var.n1;
            int i52 = p19Var.o1;
            j19Var32.t(i42, i42, i52, i52);
            l19Var.c.setTag(Integer.valueOf(i2));
            return l19Var;
        }
        lf0 lf0Var = this.g;
        Drawable t = lf0Var == null ? null : lf0Var.getImageReceiver().t();
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            if (fnVar.s()) {
                l19Var.c.setImageDrawable(t);
                fnVar.f(l19Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    l19Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    j19 j19Var4 = l19Var.c;
                    if (j19Var4.I == null) {
                        j19Var4.I = new RadialProgress2(j19Var4, null);
                        RadialProgress2 radialProgress2 = l19Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        l19Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, l19Var.c.I);
                    }
                    if (p19Var.h1) {
                        p19Var.invalidate();
                    } else {
                        p19Var.postInvalidateOnAnimation();
                    }
                }
                l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
                l19Var.c.getImageReceiver().l1 = (byte) 2;
                j19 j19Var322 = l19Var.c;
                int i422 = p19Var.n1;
                int i522 = p19Var.o1;
                j19Var322.t(i422, i422, i522, i522);
                l19Var.c.setTag(Integer.valueOf(i2));
                return l19Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            ws5 ws5Var5 = (ws5) arrayList6.get(i3);
            l19Var.c.M = ws5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!p19Var.K0 || ws5Var5 == null) {
                z = z4;
            } else {
                z = z4;
                if (ws5Var5.p == 2) {
                    str = "avatar";
                    ws5 ws5Var6 = (ws5) arrayList4.get(i3);
                    lf0 lf0Var2 = this.g;
                    i2 = k;
                    n = (lf0Var2 == null && p19Var.f1) ? lf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(p19Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        j19 j19Var5 = l19Var.c;
                        ws5 ws5Var7 = (ws5) arrayList6.get(i3);
                        ws5 ws5Var8 = (ws5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        j19Var5.getClass();
                        j19Var5.a.Y(ws5Var7, str, ws5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        j19Var5.f();
                    } else if (p19Var.L0 == null) {
                        j19 j19Var6 = l19Var.c;
                        zlc zlcVar2 = (zlc) arrayList5.get(i3);
                        ws5 ws5Var9 = (ws5) arrayList6.get(i3);
                        ws5 ws5Var10 = (ws5) arrayList3.get(i3);
                        ws5 ws5Var11 = p19Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = j19Var6.a;
                        if (zlcVar2 != null) {
                            imageReceiver2.g0(zlcVar2);
                        } else {
                            imageReceiver2.Y(ws5Var9, str, ws5Var10, null, ws5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        j19Var6.f();
                    } else {
                        String str4 = (ws5Var6 == null || !(ws5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        j19 j19Var7 = l19Var.c;
                        zlc zlcVar3 = (zlc) arrayList5.get(i3);
                        ws5 ws5Var12 = (ws5) arrayList3.get(i3);
                        ws5 ws5Var13 = (ws5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = j19Var7.a;
                        if (zlcVar3 != null) {
                            imageReceiver3.g0(zlcVar3);
                        } else {
                            imageReceiver3.Y(ws5Var5, null, ws5Var12, null, ws5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        j19Var7.f();
                    }
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
                    l19Var.c.getImageReceiver().l1 = (byte) 2;
                    j19 j19Var3222 = l19Var.c;
                    int i4222 = p19Var.n1;
                    int i5222 = p19Var.o1;
                    j19Var3222.t(i4222, i4222, i5222, i5222);
                    l19Var.c.setTag(Integer.valueOf(i2));
                    return l19Var;
                }
            }
            str = null;
            ws5 ws5Var62 = (ws5) arrayList4.get(i3);
            lf0 lf0Var22 = this.g;
            i2 = k;
            if (lf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(p19Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (p19Var.L0 == null) {
            }
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
            l19Var.c.getImageReceiver().l1 = (byte) 2;
            j19 j19Var32222 = l19Var.c;
            int i42222 = p19Var.n1;
            int i52222 = p19Var.o1;
            j19Var32222.t(i42222, i42222, i52222, i52222);
            l19Var.c.setTag(Integer.valueOf(i2));
            return l19Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        l19Var.c.getImageReceiver().h1 = new n19(this, (byte) 0);
        l19Var.c.getImageReceiver().l1 = (byte) 2;
        j19 j19Var322222 = l19Var.c;
        int i422222 = p19Var.n1;
        int i522222 = p19Var.o1;
        j19Var322222.t(i422222, i422222, i522222, i522222);
        l19Var.c.setTag(Integer.valueOf(i2));
        return l19Var;
    }

    @Override // m28
    public final boolean f(View view, Object obj) {
        l19 l19Var = (l19) obj;
        return l19Var.a ? view == l19Var.b : view == l19Var.c;
    }

    @Override // m28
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
        p19 p19Var = this.h;
        int size = p19Var.Y0.size();
        if (p19Var.j1) {
            size++;
        }
        gi7 gi7Var = p19Var.T0;
        int max = Math.max(gi7Var == null ? 0 : gi7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new l19());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ek2
    public final int j() {
        p19 p19Var = this.h;
        int size = p19Var.Y0.size();
        if (p19Var.j1) {
            size++;
        }
        if (size >= 2) {
            return p19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
