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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jv8 extends oi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public de0 g;
    public final /* synthetic */ kv8 h;

    public jv8(kv8 kv8Var, Context context, ns8 ns8Var) {
        this.h = kv8Var;
        this.e = context;
        this.g = ns8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // rw7
    public final void a(wkc wkcVar, Object obj) {
        hv8 hv8Var = (hv8) obj;
        View view = hv8Var.b;
        if (view != null) {
            wkcVar.removeView(view);
        }
        if (hv8Var.a) {
            return;
        }
        fv8 fv8Var = hv8Var.c;
        if (fv8Var.getImageReceiver().n0 != null) {
            Drawable t = fv8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(fv8Var);
            }
        }
        fv8Var.setRoundRadius(0);
        wkcVar.removeView(fv8Var);
        fv8Var.getImageReceiver().c();
    }

    @Override // rw7
    public final int b() {
        return this.c.size();
    }

    @Override // rw7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((hv8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // rw7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // rw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(wkc wkcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        hv8 hv8Var = (hv8) this.c.get(i);
        int k = k(i);
        kv8 kv8Var = this.h;
        boolean z3 = kv8Var.j1;
        SparseArray sparseArray2 = kv8Var.e1;
        ArrayList arrayList = kv8Var.c1;
        ArrayList arrayList2 = kv8Var.b1;
        ArrayList arrayList3 = kv8Var.Y0;
        ArrayList arrayList4 = kv8Var.Z0;
        ArrayList arrayList5 = kv8Var.a1;
        ArrayList arrayList6 = kv8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            hv8Var.a = true;
            iv8 iv8Var = hv8Var.b;
            if (iv8Var == null) {
                iv8Var = new iv8(context);
                hv8Var.b = iv8Var;
            }
            if (iv8Var.getParent() == null) {
                wkcVar.addView(hv8Var.b);
            }
            return hv8Var;
        }
        hv8Var.a = false;
        iv8 iv8Var2 = hv8Var.b;
        if (iv8Var2 != null && iv8Var2.getParent() != null) {
            wkcVar.removeView(hv8Var.b);
        }
        if (hv8Var.c == null) {
            fv8 fv8Var = new fv8(kv8Var, context, i, this.f);
            hv8Var.c = fv8Var;
            this.d.set(i, fv8Var);
        }
        if (hv8Var.c.getParent() == null) {
            wkcVar.addView(hv8Var.c);
        }
        hv8Var.c.getImageReceiver().x0 = true;
        int i3 = kv8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                io5 io5Var = (io5) arrayList6.get(i3);
                hv8Var.c.M = io5Var != null;
                z = arrayList5.get(i3) == null;
                io5 io5Var2 = (io5) arrayList4.get(i3);
                String str2 = (io5Var2 == null || !(io5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + kv8Var.F0;
                fv8 fv8Var2 = hv8Var.c;
                zfc zfcVar = (zfc) arrayList5.get(i3);
                io5 io5Var3 = (io5) arrayList3.get(i3);
                io5 io5Var4 = (io5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = fv8Var2.a;
                if (zfcVar != null) {
                    imageReceiver.g0(zfcVar);
                } else {
                    imageReceiver.Y(io5Var, null, io5Var3, null, io5Var4, str2, null, intValue, null, str3, 1);
                }
                fv8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
                hv8Var.c.getImageReceiver().l1 = (byte) 2;
                fv8 fv8Var3 = hv8Var.c;
                int i4 = kv8Var.n1;
                int i5 = kv8Var.o1;
                fv8Var3.t(i4, i4, i5, i5);
                hv8Var.c.setTag(Integer.valueOf(i2));
                return hv8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
            hv8Var.c.getImageReceiver().l1 = (byte) 2;
            fv8 fv8Var32 = hv8Var.c;
            int i42 = kv8Var.n1;
            int i52 = kv8Var.o1;
            fv8Var32.t(i42, i42, i52, i52);
            hv8Var.c.setTag(Integer.valueOf(i2));
            return hv8Var;
        }
        de0 de0Var = this.g;
        Drawable t = de0Var == null ? null : de0Var.getImageReceiver().t();
        if (t instanceof km) {
            km kmVar = (km) t;
            if (kmVar.s()) {
                hv8Var.c.setImageDrawable(t);
                kmVar.f(hv8Var.c);
                kmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    hv8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    fv8 fv8Var4 = hv8Var.c;
                    if (fv8Var4.I == null) {
                        fv8Var4.I = new RadialProgress2(fv8Var4, null);
                        RadialProgress2 radialProgress2 = hv8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        hv8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, hv8Var.c.I);
                    }
                    if (kv8Var.h1) {
                        kv8Var.invalidate();
                    } else {
                        kv8Var.postInvalidateOnAnimation();
                    }
                }
                hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
                hv8Var.c.getImageReceiver().l1 = (byte) 2;
                fv8 fv8Var322 = hv8Var.c;
                int i422 = kv8Var.n1;
                int i522 = kv8Var.o1;
                fv8Var322.t(i422, i422, i522, i522);
                hv8Var.c.setTag(Integer.valueOf(i2));
                return hv8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            io5 io5Var5 = (io5) arrayList6.get(i3);
            hv8Var.c.M = io5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!kv8Var.K0 || io5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (io5Var5.p == 2) {
                    str = "avatar";
                    io5 io5Var6 = (io5) arrayList4.get(i3);
                    de0 de0Var2 = this.g;
                    i2 = k;
                    n = (de0Var2 == null && kv8Var.f1) ? de0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(kv8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        fv8 fv8Var5 = hv8Var.c;
                        io5 io5Var7 = (io5) arrayList6.get(i3);
                        io5 io5Var8 = (io5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        fv8Var5.getClass();
                        fv8Var5.a.Y(io5Var7, str, io5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        fv8Var5.f();
                    } else if (kv8Var.L0 == null) {
                        fv8 fv8Var6 = hv8Var.c;
                        zfc zfcVar2 = (zfc) arrayList5.get(i3);
                        io5 io5Var9 = (io5) arrayList6.get(i3);
                        io5 io5Var10 = (io5) arrayList3.get(i3);
                        io5 io5Var11 = kv8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = fv8Var6.a;
                        if (zfcVar2 != null) {
                            imageReceiver2.g0(zfcVar2);
                        } else {
                            imageReceiver2.Y(io5Var9, str, io5Var10, null, io5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        fv8Var6.f();
                    } else {
                        String str4 = (io5Var6 == null || !(io5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        fv8 fv8Var7 = hv8Var.c;
                        zfc zfcVar3 = (zfc) arrayList5.get(i3);
                        io5 io5Var12 = (io5) arrayList3.get(i3);
                        io5 io5Var13 = (io5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = fv8Var7.a;
                        if (zfcVar3 != null) {
                            imageReceiver3.g0(zfcVar3);
                        } else {
                            imageReceiver3.Y(io5Var5, null, io5Var12, null, io5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        fv8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
                    hv8Var.c.getImageReceiver().l1 = (byte) 2;
                    fv8 fv8Var3222 = hv8Var.c;
                    int i4222 = kv8Var.n1;
                    int i5222 = kv8Var.o1;
                    fv8Var3222.t(i4222, i4222, i5222, i5222);
                    hv8Var.c.setTag(Integer.valueOf(i2));
                    return hv8Var;
                }
            }
            str = null;
            io5 io5Var62 = (io5) arrayList4.get(i3);
            de0 de0Var22 = this.g;
            i2 = k;
            if (de0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(kv8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (kv8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
            hv8Var.c.getImageReceiver().l1 = (byte) 2;
            fv8 fv8Var32222 = hv8Var.c;
            int i42222 = kv8Var.n1;
            int i52222 = kv8Var.o1;
            fv8Var32222.t(i42222, i42222, i52222, i52222);
            hv8Var.c.setTag(Integer.valueOf(i2));
            return hv8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        hv8Var.c.getImageReceiver().h1 = new e44(this, (byte) 28);
        hv8Var.c.getImageReceiver().l1 = (byte) 2;
        fv8 fv8Var322222 = hv8Var.c;
        int i422222 = kv8Var.n1;
        int i522222 = kv8Var.o1;
        fv8Var322222.t(i422222, i422222, i522222, i522222);
        hv8Var.c.setTag(Integer.valueOf(i2));
        return hv8Var;
    }

    @Override // rw7
    public final boolean f(View view, Object obj) {
        hv8 hv8Var = (hv8) obj;
        return hv8Var.a ? view == hv8Var.b : view == hv8Var.c;
    }

    @Override // rw7
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((de0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        kv8 kv8Var = this.h;
        int size = kv8Var.Y0.size();
        if (kv8Var.j1) {
            size++;
        }
        ld7 ld7Var = kv8Var.T0;
        int max = Math.max(ld7Var == null ? 0 : ld7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new hv8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // oi2
    public final int j() {
        kv8 kv8Var = this.h;
        int size = kv8Var.Y0.size();
        if (kv8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return kv8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
