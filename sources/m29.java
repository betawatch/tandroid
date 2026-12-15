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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final /* synthetic */ n29 h;

    public m29(n29 n29Var, Context context, kz8 kz8Var) {
        this.h = n29Var;
        this.e = context;
        this.g = kz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        k29 k29Var = (k29) obj;
        View view = k29Var.b;
        if (view != null) {
            rscVar.removeView(view);
        }
        if (k29Var.a) {
            return;
        }
        i29 i29Var = k29Var.c;
        if (i29Var.getImageReceiver().n0 != null) {
            Drawable t = i29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(i29Var);
            }
        }
        i29Var.setRoundRadius(0);
        rscVar.removeView(i29Var);
        i29Var.getImageReceiver().c();
    }

    @Override // k38
    public final int b() {
        return this.c.size();
    }

    @Override // k38
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((k29) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // k38
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // k38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(rsc rscVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        k29 k29Var = (k29) this.c.get(i);
        int k = k(i);
        n29 n29Var = this.h;
        boolean z3 = n29Var.j1;
        SparseArray sparseArray2 = n29Var.e1;
        ArrayList arrayList = n29Var.c1;
        ArrayList arrayList2 = n29Var.b1;
        ArrayList arrayList3 = n29Var.Y0;
        ArrayList arrayList4 = n29Var.Z0;
        ArrayList arrayList5 = n29Var.a1;
        ArrayList arrayList6 = n29Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            k29Var.a = true;
            l29 l29Var = k29Var.b;
            if (l29Var == null) {
                l29Var = new l29(context);
                k29Var.b = l29Var;
            }
            if (l29Var.getParent() == null) {
                rscVar.addView(k29Var.b);
            }
            return k29Var;
        }
        k29Var.a = false;
        l29 l29Var2 = k29Var.b;
        if (l29Var2 != null && l29Var2.getParent() != null) {
            rscVar.removeView(k29Var.b);
        }
        if (k29Var.c == null) {
            i29 i29Var = new i29(n29Var, context, i, this.f);
            k29Var.c = i29Var;
            this.d.set(i, i29Var);
        }
        if (k29Var.c.getParent() == null) {
            rscVar.addView(k29Var.c);
        }
        k29Var.c.getImageReceiver().x0 = true;
        int i3 = n29Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                vt5 vt5Var = (vt5) arrayList6.get(i3);
                k29Var.c.M = vt5Var != null;
                z = arrayList5.get(i3) == null;
                vt5 vt5Var2 = (vt5) arrayList4.get(i3);
                String str2 = (vt5Var2 == null || !(vt5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + n29Var.F0;
                i29 i29Var2 = k29Var.c;
                vnc vncVar = (vnc) arrayList5.get(i3);
                vt5 vt5Var3 = (vt5) arrayList3.get(i3);
                vt5 vt5Var4 = (vt5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = i29Var2.a;
                if (vncVar != null) {
                    imageReceiver.g0(vncVar);
                } else {
                    imageReceiver.Y(vt5Var, null, vt5Var3, null, vt5Var4, str2, null, intValue, null, str3, 1);
                }
                i29Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
                k29Var.c.getImageReceiver().l1 = (byte) 2;
                i29 i29Var3 = k29Var.c;
                int i4 = n29Var.n1;
                int i5 = n29Var.o1;
                i29Var3.t(i4, i4, i5, i5);
                k29Var.c.setTag(Integer.valueOf(i2));
                return k29Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
            k29Var.c.getImageReceiver().l1 = (byte) 2;
            i29 i29Var32 = k29Var.c;
            int i42 = n29Var.n1;
            int i52 = n29Var.o1;
            i29Var32.t(i42, i42, i52, i52);
            k29Var.c.setTag(Integer.valueOf(i2));
            return k29Var;
        }
        mf0 mf0Var = this.g;
        Drawable t = mf0Var == null ? null : mf0Var.getImageReceiver().t();
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            if (fnVar.s()) {
                k29Var.c.setImageDrawable(t);
                fnVar.f(k29Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    k29Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    i29 i29Var4 = k29Var.c;
                    if (i29Var4.I == null) {
                        i29Var4.I = new RadialProgress2(i29Var4, null);
                        RadialProgress2 radialProgress2 = k29Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        k29Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, k29Var.c.I);
                    }
                    if (n29Var.h1) {
                        n29Var.invalidate();
                    } else {
                        n29Var.postInvalidateOnAnimation();
                    }
                }
                k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
                k29Var.c.getImageReceiver().l1 = (byte) 2;
                i29 i29Var322 = k29Var.c;
                int i422 = n29Var.n1;
                int i522 = n29Var.o1;
                i29Var322.t(i422, i422, i522, i522);
                k29Var.c.setTag(Integer.valueOf(i2));
                return k29Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            vt5 vt5Var5 = (vt5) arrayList6.get(i3);
            k29Var.c.M = vt5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!n29Var.K0 || vt5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (vt5Var5.p == 2) {
                    str = "avatar";
                    vt5 vt5Var6 = (vt5) arrayList4.get(i3);
                    mf0 mf0Var2 = this.g;
                    i2 = k;
                    n = (mf0Var2 == null && n29Var.f1) ? mf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(n29Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        i29 i29Var5 = k29Var.c;
                        vt5 vt5Var7 = (vt5) arrayList6.get(i3);
                        vt5 vt5Var8 = (vt5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        i29Var5.getClass();
                        i29Var5.a.Y(vt5Var7, str, vt5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        i29Var5.f();
                    } else if (n29Var.L0 == null) {
                        i29 i29Var6 = k29Var.c;
                        vnc vncVar2 = (vnc) arrayList5.get(i3);
                        vt5 vt5Var9 = (vt5) arrayList6.get(i3);
                        vt5 vt5Var10 = (vt5) arrayList3.get(i3);
                        vt5 vt5Var11 = n29Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = i29Var6.a;
                        if (vncVar2 != null) {
                            imageReceiver2.g0(vncVar2);
                        } else {
                            imageReceiver2.Y(vt5Var9, str, vt5Var10, null, vt5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        i29Var6.f();
                    } else {
                        String str4 = (vt5Var6 == null || !(vt5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        i29 i29Var7 = k29Var.c;
                        vnc vncVar3 = (vnc) arrayList5.get(i3);
                        vt5 vt5Var12 = (vt5) arrayList3.get(i3);
                        vt5 vt5Var13 = (vt5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = i29Var7.a;
                        if (vncVar3 != null) {
                            imageReceiver3.g0(vncVar3);
                        } else {
                            imageReceiver3.Y(vt5Var5, null, vt5Var12, null, vt5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        i29Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
                    k29Var.c.getImageReceiver().l1 = (byte) 2;
                    i29 i29Var3222 = k29Var.c;
                    int i4222 = n29Var.n1;
                    int i5222 = n29Var.o1;
                    i29Var3222.t(i4222, i4222, i5222, i5222);
                    k29Var.c.setTag(Integer.valueOf(i2));
                    return k29Var;
                }
            }
            str = null;
            vt5 vt5Var62 = (vt5) arrayList4.get(i3);
            mf0 mf0Var22 = this.g;
            i2 = k;
            if (mf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(n29Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (n29Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
            k29Var.c.getImageReceiver().l1 = (byte) 2;
            i29 i29Var32222 = k29Var.c;
            int i42222 = n29Var.n1;
            int i52222 = n29Var.o1;
            i29Var32222.t(i42222, i42222, i52222, i52222);
            k29Var.c.setTag(Integer.valueOf(i2));
            return k29Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        k29Var.c.getImageReceiver().h1 = new c09(this, (byte) 1);
        k29Var.c.getImageReceiver().l1 = (byte) 2;
        i29 i29Var322222 = k29Var.c;
        int i422222 = n29Var.n1;
        int i522222 = n29Var.o1;
        i29Var322222.t(i422222, i422222, i522222, i522222);
        k29Var.c.setTag(Integer.valueOf(i2));
        return k29Var;
    }

    @Override // k38
    public final boolean f(View view, Object obj) {
        k29 k29Var = (k29) obj;
        return k29Var.a ? view == k29Var.b : view == k29Var.c;
    }

    @Override // k38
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
        n29 n29Var = this.h;
        int size = n29Var.Y0.size();
        if (n29Var.j1) {
            size++;
        }
        wi7 wi7Var = n29Var.T0;
        int max = Math.max(wi7Var == null ? 0 : wi7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new k29());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // qk2
    public final int j() {
        n29 n29Var = this.h;
        int size = n29Var.Y0.size();
        if (n29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return n29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
