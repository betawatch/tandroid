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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g29 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final /* synthetic */ h29 h;

    public g29(h29 h29Var, Context context, dz8 dz8Var) {
        this.h = h29Var;
        this.e = context;
        this.g = dz8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // c38
    public final void a(fsc fscVar, Object obj) {
        e29 e29Var = (e29) obj;
        View view = e29Var.b;
        if (view != null) {
            fscVar.removeView(view);
        }
        if (e29Var.a) {
            return;
        }
        c29 c29Var = e29Var.c;
        if (c29Var.getImageReceiver().n0 != null) {
            Drawable t = c29Var.getImageReceiver().t();
            if (t instanceof fn) {
                ((fn) t).w(c29Var);
            }
        }
        c29Var.setRoundRadius(0);
        fscVar.removeView(c29Var);
        c29Var.getImageReceiver().c();
    }

    @Override // c38
    public final int b() {
        return this.c.size();
    }

    @Override // c38
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((e29) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // c38
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @Override // c38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fsc fscVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        e29 e29Var = (e29) this.c.get(i);
        int k = k(i);
        h29 h29Var = this.h;
        boolean z3 = h29Var.j1;
        SparseArray sparseArray2 = h29Var.e1;
        ArrayList arrayList = h29Var.c1;
        ArrayList arrayList2 = h29Var.b1;
        ArrayList arrayList3 = h29Var.Y0;
        ArrayList arrayList4 = h29Var.Z0;
        ArrayList arrayList5 = h29Var.a1;
        ArrayList arrayList6 = h29Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            e29Var.a = true;
            f29 f29Var = e29Var.b;
            if (f29Var == null) {
                f29Var = new f29(context);
                e29Var.b = f29Var;
            }
            if (f29Var.getParent() == null) {
                fscVar.addView(e29Var.b);
            }
            return e29Var;
        }
        e29Var.a = false;
        f29 f29Var2 = e29Var.b;
        if (f29Var2 != null && f29Var2.getParent() != null) {
            fscVar.removeView(e29Var.b);
        }
        if (e29Var.c == null) {
            c29 c29Var = new c29(h29Var, context, i, this.f);
            e29Var.c = c29Var;
            this.d.set(i, c29Var);
        }
        if (e29Var.c.getParent() == null) {
            fscVar.addView(e29Var.c);
        }
        e29Var.c.getImageReceiver().x0 = true;
        int i3 = h29Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                qt5 qt5Var = (qt5) arrayList6.get(i3);
                e29Var.c.M = qt5Var != null;
                z = arrayList5.get(i3) == null;
                qt5 qt5Var2 = (qt5) arrayList4.get(i3);
                String str2 = (qt5Var2 == null || !(qt5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + h29Var.F0;
                c29 c29Var2 = e29Var.c;
                jnc jncVar = (jnc) arrayList5.get(i3);
                qt5 qt5Var3 = (qt5) arrayList3.get(i3);
                qt5 qt5Var4 = (qt5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = c29Var2.a;
                if (jncVar != null) {
                    imageReceiver.g0(jncVar);
                } else {
                    imageReceiver.Y(qt5Var, null, qt5Var3, null, qt5Var4, str2, null, intValue, null, str3, 1);
                }
                c29Var2.f();
                if (i3 >= 0) {
                }
                if (z) {
                }
                e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
                e29Var.c.getImageReceiver().l1 = (byte) 2;
                c29 c29Var3 = e29Var.c;
                int i4 = h29Var.n1;
                int i5 = h29Var.o1;
                c29Var3.t(i4, i4, i5, i5);
                e29Var.c.setTag(Integer.valueOf(i2));
                return e29Var;
            }
            z = false;
            if (i3 >= 0) {
            }
            if (z) {
            }
            e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
            e29Var.c.getImageReceiver().l1 = (byte) 2;
            c29 c29Var32 = e29Var.c;
            int i42 = h29Var.n1;
            int i52 = h29Var.o1;
            c29Var32.t(i42, i42, i52, i52);
            e29Var.c.setTag(Integer.valueOf(i2));
            return e29Var;
        }
        mf0 mf0Var = this.g;
        Drawable t = mf0Var == null ? null : mf0Var.getImageReceiver().t();
        if (t instanceof fn) {
            fn fnVar = (fn) t;
            if (fnVar.s()) {
                e29Var.c.setImageDrawable(t);
                fnVar.f(e29Var.c);
                fnVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if (i3 >= 0 && i3 < arrayList.size() && arrayList.get(i3) != null) {
                    z = true;
                }
                if (z) {
                    SparseArray sparseArray3 = sparseArray;
                    e29Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    c29 c29Var4 = e29Var.c;
                    if (c29Var4.I == null) {
                        c29Var4.I = new RadialProgress2(c29Var4, null);
                        RadialProgress2 radialProgress2 = e29Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        e29Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, e29Var.c.I);
                    }
                    if (h29Var.h1) {
                        h29Var.invalidate();
                    } else {
                        h29Var.postInvalidateOnAnimation();
                    }
                }
                e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
                e29Var.c.getImageReceiver().l1 = (byte) 2;
                c29 c29Var322 = e29Var.c;
                int i422 = h29Var.n1;
                int i522 = h29Var.o1;
                c29Var322.t(i422, i422, i522, i522);
                e29Var.c.setTag(Integer.valueOf(i2));
                return e29Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            qt5 qt5Var5 = (qt5) arrayList6.get(i3);
            e29Var.c.M = qt5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!h29Var.K0 || qt5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (qt5Var5.p == 2) {
                    str = "avatar";
                    qt5 qt5Var6 = (qt5) arrayList4.get(i3);
                    mf0 mf0Var2 = this.g;
                    i2 = k;
                    n = (mf0Var2 == null && h29Var.f1) ? mf0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(h29Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        c29 c29Var5 = e29Var.c;
                        qt5 qt5Var7 = (qt5) arrayList6.get(i3);
                        qt5 qt5Var8 = (qt5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        c29Var5.getClass();
                        c29Var5.a.Y(qt5Var7, str, qt5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        c29Var5.f();
                    } else if (h29Var.L0 == null) {
                        c29 c29Var6 = e29Var.c;
                        jnc jncVar2 = (jnc) arrayList5.get(i3);
                        qt5 qt5Var9 = (qt5) arrayList6.get(i3);
                        qt5 qt5Var10 = (qt5) arrayList3.get(i3);
                        qt5 qt5Var11 = h29Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = c29Var6.a;
                        if (jncVar2 != null) {
                            imageReceiver2.g0(jncVar2);
                        } else {
                            imageReceiver2.Y(qt5Var9, str, qt5Var10, null, qt5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        c29Var6.f();
                    } else {
                        String str4 = (qt5Var6 == null || !(qt5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        c29 c29Var7 = e29Var.c;
                        jnc jncVar3 = (jnc) arrayList5.get(i3);
                        qt5 qt5Var12 = (qt5) arrayList3.get(i3);
                        qt5 qt5Var13 = (qt5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = c29Var7.a;
                        if (jncVar3 != null) {
                            imageReceiver3.g0(jncVar3);
                        } else {
                            imageReceiver3.Y(qt5Var5, null, qt5Var12, null, qt5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        c29Var7.f();
                    }
                    z = z2;
                    if (i3 >= 0) {
                        z = true;
                    }
                    if (z) {
                    }
                    e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
                    e29Var.c.getImageReceiver().l1 = (byte) 2;
                    c29 c29Var3222 = e29Var.c;
                    int i4222 = h29Var.n1;
                    int i5222 = h29Var.o1;
                    c29Var3222.t(i4222, i4222, i5222, i5222);
                    e29Var.c.setTag(Integer.valueOf(i2));
                    return e29Var;
                }
            }
            str = null;
            qt5 qt5Var62 = (qt5) arrayList4.get(i3);
            mf0 mf0Var22 = this.g;
            i2 = k;
            if (mf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(h29Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (h29Var.L0 == null) {
            }
            z = z2;
            if (i3 >= 0) {
            }
            if (z) {
            }
            e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
            e29Var.c.getImageReceiver().l1 = (byte) 2;
            c29 c29Var32222 = e29Var.c;
            int i42222 = h29Var.n1;
            int i52222 = h29Var.o1;
            c29Var32222.t(i42222, i42222, i52222, i52222);
            e29Var.c.setTag(Integer.valueOf(i2));
            return e29Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if (i3 >= 0) {
        }
        if (z) {
        }
        e29Var.c.getImageReceiver().h1 = new uz8(this, (byte) 1);
        e29Var.c.getImageReceiver().l1 = (byte) 2;
        c29 c29Var322222 = e29Var.c;
        int i422222 = h29Var.n1;
        int i522222 = h29Var.o1;
        c29Var322222.t(i422222, i422222, i522222, i522222);
        e29Var.c.setTag(Integer.valueOf(i2));
        return e29Var;
    }

    @Override // c38
    public final boolean f(View view, Object obj) {
        e29 e29Var = (e29) obj;
        return e29Var.a ? view == e29Var.b : view == e29Var.c;
    }

    @Override // c38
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
        h29 h29Var = this.h;
        int size = h29Var.Y0.size();
        if (h29Var.j1) {
            size++;
        }
        qi7 qi7Var = h29Var.T0;
        int max = Math.max(qi7Var == null ? 0 : qi7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new e29());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // qk2
    public final int j() {
        h29 h29Var = this.h;
        int size = h29Var.Y0.size();
        if (h29Var.j1) {
            size++;
        }
        if (size >= 2) {
            return h29Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
