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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final /* synthetic */ l29 h;

    public k29(l29 l29Var, Context context, iz8 iz8Var) {
        this.h = l29Var;
        this.e = context;
        this.g = iz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // h38
    public final void a(psc pscVar, Object obj) {
        i29 i29Var = (i29) obj;
        View view = i29Var.b;
        if (view != null) {
            pscVar.removeView(view);
        }
        if (i29Var.a) {
            return;
        }
        g29 g29Var = i29Var.c;
        if (g29Var.getImageReceiver().n0 != null) {
            Drawable t = g29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(g29Var);
            }
        }
        g29Var.setRoundRadius(0);
        pscVar.removeView(g29Var);
        g29Var.getImageReceiver().c();
    }

    @Override // h38
    public final int b() {
        return this.c.size();
    }

    @Override // h38
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((i29) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // h38
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // h38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(psc pscVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        i29 i29Var = (i29) this.c.get(i);
        int k = k(i);
        l29 l29Var = this.h;
        boolean z3 = l29Var.j1;
        SparseArray sparseArray2 = l29Var.e1;
        ArrayList arrayList = l29Var.c1;
        ArrayList arrayList2 = l29Var.b1;
        ArrayList arrayList3 = l29Var.Y0;
        ArrayList arrayList4 = l29Var.Z0;
        ArrayList arrayList5 = l29Var.a1;
        ArrayList arrayList6 = l29Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            i29Var.a = true;
            j29 j29Var = i29Var.b;
            if (j29Var == null) {
                j29Var = new j29(context);
                i29Var.b = j29Var;
            }
            if (j29Var.getParent() == null) {
                pscVar.addView(i29Var.b);
            }
            return i29Var;
        }
        i29Var.a = false;
        j29 j29Var2 = i29Var.b;
        if (j29Var2 != null && j29Var2.getParent() != null) {
            pscVar.removeView(i29Var.b);
        }
        if (i29Var.c == null) {
            g29 g29Var = new g29(l29Var, context, i, this.f);
            i29Var.c = g29Var;
            this.d.set(i, g29Var);
        }
        if (i29Var.c.getParent() == null) {
            pscVar.addView(i29Var.c);
        }
        i29Var.c.getImageReceiver().x0 = true;
        int i3 = l29Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                tt5 tt5Var = (tt5) arrayList6.get(i3);
                i29Var.c.M = tt5Var != null;
                z = arrayList5.get(i3) == null;
                tt5 tt5Var2 = (tt5) arrayList4.get(i3);
                String str2 = (tt5Var2 == null || !(tt5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + l29Var.F0;
                g29 g29Var2 = i29Var.c;
                snc sncVar = (snc) arrayList5.get(i3);
                tt5 tt5Var3 = (tt5) arrayList3.get(i3);
                tt5 tt5Var4 = (tt5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = g29Var2.a;
                if (sncVar != null) {
                    imageReceiver.g0(sncVar);
                } else {
                    imageReceiver.Y(tt5Var, null, tt5Var3, null, tt5Var4, str2, null, intValue, null, str3, 1);
                }
                g29Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
                i29Var.c.getImageReceiver().l1 = (byte) 2;
                g29 g29Var3 = i29Var.c;
                int i4 = l29Var.n1;
                int i5 = l29Var.o1;
                g29Var3.t(i4, i4, i5, i5);
                i29Var.c.setTag(Integer.valueOf(i2));
                return i29Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
            i29Var.c.getImageReceiver().l1 = (byte) 2;
            g29 g29Var32 = i29Var.c;
            int i42 = l29Var.n1;
            int i52 = l29Var.o1;
            g29Var32.t(i42, i42, i52, i52);
            i29Var.c.setTag(Integer.valueOf(i2));
            return i29Var;
        }
        mf0 mf0Var = this.g;
        Drawable t = mf0Var == null ? null : mf0Var.getImageReceiver().t();
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            if (fnVar.s()) {
                i29Var.c.setImageDrawable(t);
                fnVar.f(i29Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    i29Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    g29 g29Var4 = i29Var.c;
                    if (g29Var4.I == null) {
                        g29Var4.I = new RadialProgress2(g29Var4, null);
                        RadialProgress2 radialProgress2 = i29Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        i29Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, i29Var.c.I);
                    }
                    if (l29Var.h1) {
                        l29Var.invalidate();
                    } else {
                        l29Var.postInvalidateOnAnimation();
                    }
                }
                i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
                i29Var.c.getImageReceiver().l1 = (byte) 2;
                g29 g29Var322 = i29Var.c;
                int i422 = l29Var.n1;
                int i522 = l29Var.o1;
                g29Var322.t(i422, i422, i522, i522);
                i29Var.c.setTag(Integer.valueOf(i2));
                return i29Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            tt5 tt5Var5 = (tt5) arrayList6.get(i3);
            i29Var.c.M = tt5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!l29Var.K0 || tt5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (tt5Var5.p == 2) {
                    str = "avatar";
                    tt5 tt5Var6 = (tt5) arrayList4.get(i3);
                    mf0 mf0Var2 = this.g;
                    i2 = k;
                    n = (mf0Var2 == null && l29Var.f1) ? mf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(l29Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        g29 g29Var5 = i29Var.c;
                        tt5 tt5Var7 = (tt5) arrayList6.get(i3);
                        tt5 tt5Var8 = (tt5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        g29Var5.getClass();
                        g29Var5.a.Y(tt5Var7, str, tt5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        g29Var5.f();
                    } else if (l29Var.L0 == null) {
                        g29 g29Var6 = i29Var.c;
                        snc sncVar2 = (snc) arrayList5.get(i3);
                        tt5 tt5Var9 = (tt5) arrayList6.get(i3);
                        tt5 tt5Var10 = (tt5) arrayList3.get(i3);
                        tt5 tt5Var11 = l29Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = g29Var6.a;
                        if (sncVar2 != null) {
                            imageReceiver2.g0(sncVar2);
                        } else {
                            imageReceiver2.Y(tt5Var9, str, tt5Var10, null, tt5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        g29Var6.f();
                    } else {
                        String str4 = (tt5Var6 == null || !(tt5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        g29 g29Var7 = i29Var.c;
                        snc sncVar3 = (snc) arrayList5.get(i3);
                        tt5 tt5Var12 = (tt5) arrayList3.get(i3);
                        tt5 tt5Var13 = (tt5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = g29Var7.a;
                        if (sncVar3 != null) {
                            imageReceiver3.g0(sncVar3);
                        } else {
                            imageReceiver3.Y(tt5Var5, null, tt5Var12, null, tt5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        g29Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
                    i29Var.c.getImageReceiver().l1 = (byte) 2;
                    g29 g29Var3222 = i29Var.c;
                    int i4222 = l29Var.n1;
                    int i5222 = l29Var.o1;
                    g29Var3222.t(i4222, i4222, i5222, i5222);
                    i29Var.c.setTag(Integer.valueOf(i2));
                    return i29Var;
                }
            }
            str = null;
            tt5 tt5Var62 = (tt5) arrayList4.get(i3);
            mf0 mf0Var22 = this.g;
            i2 = k;
            if (mf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(l29Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (l29Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
            i29Var.c.getImageReceiver().l1 = (byte) 2;
            g29 g29Var32222 = i29Var.c;
            int i42222 = l29Var.n1;
            int i52222 = l29Var.o1;
            g29Var32222.t(i42222, i42222, i52222, i52222);
            i29Var.c.setTag(Integer.valueOf(i2));
            return i29Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        i29Var.c.getImageReceiver().h1 = new a09(this, (byte) 1);
        i29Var.c.getImageReceiver().l1 = (byte) 2;
        g29 g29Var322222 = i29Var.c;
        int i422222 = l29Var.n1;
        int i522222 = l29Var.o1;
        g29Var322222.t(i422222, i422222, i522222, i522222);
        i29Var.c.setTag(Integer.valueOf(i2));
        return i29Var;
    }

    @Override // h38
    public final boolean f(View view, Object obj) {
        i29 i29Var = (i29) obj;
        return i29Var.a ? view == i29Var.b : view == i29Var.c;
    }

    @Override // h38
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
        l29 l29Var = this.h;
        int size = l29Var.Y0.size();
        if (l29Var.j1) {
            size++;
        }
        ui7 ui7Var = l29Var.T0;
        int max = Math.max(ui7Var == null ? 0 : ui7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new i29());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // qk2
    public final int j() {
        l29 l29Var = this.h;
        int size = l29Var.Y0.size();
        if (l29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return l29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
