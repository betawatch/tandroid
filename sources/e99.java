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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e99 extends tl2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public xf0 g;
    public final /* synthetic */ f99 h;

    public e99(f99 f99Var, Context context, d69 d69Var) {
        this.h = f99Var;
        this.e = context;
        this.g = d69Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // x98
    public final void a(z2d z2dVar, Object obj) {
        b99 b99Var = (b99) obj;
        View view = b99Var.b;
        if (view != null) {
            z2dVar.removeView(view);
        }
        if (b99Var.a) {
            return;
        }
        z89 z89Var = b99Var.c;
        if (z89Var.getImageReceiver().q0 != null) {
            Drawable s = z89Var.getImageReceiver().s();
            if (s instanceof gn) {
                ((gn) s).w(z89Var);
            }
        }
        z89Var.setRoundRadius(0);
        z2dVar.removeView(z89Var);
        z89Var.getImageReceiver().c();
    }

    @Override // x98
    public final int b() {
        return this.c.size();
    }

    @Override // x98
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((b99) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // x98
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // x98
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(z2d z2dVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        String str;
        Bitmap m;
        b99 b99Var = (b99) this.c.get(i);
        int k = k(i);
        f99 f99Var = this.h;
        boolean z2 = f99Var.m1;
        SparseArray sparseArray2 = f99Var.h1;
        ArrayList arrayList = f99Var.f1;
        ArrayList arrayList2 = f99Var.e1;
        ArrayList arrayList3 = f99Var.b1;
        ArrayList arrayList4 = f99Var.c1;
        ArrayList arrayList5 = f99Var.d1;
        ArrayList arrayList6 = f99Var.a1;
        Context context = this.e;
        if (z2 && k == 0) {
            b99Var.a = true;
            c99 c99Var = b99Var.b;
            if (c99Var == null) {
                c99Var = new c99(context);
                b99Var.b = c99Var;
            }
            if (c99Var.getParent() == null) {
                z2dVar.addView(b99Var.b);
            }
            return b99Var;
        }
        b99Var.a = false;
        c99 c99Var2 = b99Var.b;
        if (c99Var2 != null && c99Var2.getParent() != null) {
            z2dVar.removeView(b99Var.b);
        }
        if (b99Var.c == null) {
            z89 z89Var = new z89(f99Var, context, i, this.f);
            b99Var.c = z89Var;
            this.d.set(i, z89Var);
        }
        if (b99Var.c.getParent() == null) {
            z2dVar.addView(b99Var.c);
        }
        b99Var.c.getImageReceiver().A0 = true;
        int i3 = f99Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                qy5 qy5Var = (qy5) arrayList6.get(i3);
                b99Var.c.P = qy5Var != null;
                boolean z3 = arrayList5.get(i3) == null;
                qy5 qy5Var2 = (qy5) arrayList4.get(i3);
                String str2 = (qy5Var2 == null || !(qy5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + f99Var.I0;
                z89 z89Var2 = b99Var.c;
                rwc rwcVar = (rwc) arrayList5.get(i3);
                qy5 qy5Var3 = (qy5) arrayList3.get(i3);
                qy5 qy5Var4 = (qy5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = z89Var2.a;
                if (rwcVar != null) {
                    imageReceiver.f0(rwcVar);
                } else {
                    imageReceiver.X(qy5Var, null, qy5Var3, null, qy5Var4, str2, null, intValue, null, str3, 1);
                }
                z89Var2.f();
                z = z3;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
                b99Var.c.getImageReceiver().n1 = (byte) 2;
                z89 z89Var3 = b99Var.c;
                int i4 = f99Var.q1;
                int i5 = f99Var.r1;
                z89Var3.t(i4, i4, i5, i5);
                b99Var.c.setTag(Integer.valueOf(i2));
                return b99Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
            b99Var.c.getImageReceiver().n1 = (byte) 2;
            z89 z89Var32 = b99Var.c;
            int i42 = f99Var.q1;
            int i52 = f99Var.r1;
            z89Var32.t(i42, i42, i52, i52);
            b99Var.c.setTag(Integer.valueOf(i2));
            return b99Var;
        }
        xf0 xf0Var = this.g;
        Drawable s = xf0Var == null ? null : xf0Var.getImageReceiver().s();
        if (s instanceof gn) {
            gn gnVar = (gn) s;
            if (gnVar.s()) {
                b99Var.c.setImageDrawable(s);
                gnVar.f(b99Var.c);
                gnVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    b99Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    z89 z89Var4 = b99Var.c;
                    if (z89Var4.L == null) {
                        z89Var4.L = new RadialProgress2(z89Var4, null);
                        RadialProgress2 radialProgress2 = b99Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        b99Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, b99Var.c.L);
                    }
                    if (f99Var.k1) {
                        f99Var.invalidate();
                    } else {
                        f99Var.postInvalidateOnAnimation();
                    }
                }
                b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
                b99Var.c.getImageReceiver().n1 = (byte) 2;
                z89 z89Var322 = b99Var.c;
                int i422 = f99Var.q1;
                int i522 = f99Var.r1;
                z89Var322.t(i422, i422, i522, i522);
                b99Var.c.setTag(Integer.valueOf(i2));
                return b99Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            qy5 qy5Var5 = (qy5) arrayList6.get(i3);
            b99Var.c.P = qy5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!f99Var.N0 || qy5Var5 == null) {
                z = z4;
            } else {
                z = z4;
                if (qy5Var5.p == 2) {
                    str = "avatar";
                    qy5 qy5Var6 = (qy5) arrayList4.get(i3);
                    xf0 xf0Var2 = this.g;
                    i2 = k;
                    m = (xf0Var2 == null && f99Var.i1) ? xf0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(f99Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        z89 z89Var5 = b99Var.c;
                        qy5 qy5Var7 = (qy5) arrayList6.get(i3);
                        qy5 qy5Var8 = (qy5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        z89Var5.getClass();
                        z89Var5.a.X(qy5Var7, str, qy5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        z89Var5.f();
                    } else if (f99Var.O0 == null) {
                        z89 z89Var6 = b99Var.c;
                        rwc rwcVar2 = (rwc) arrayList5.get(i3);
                        qy5 qy5Var9 = (qy5) arrayList6.get(i3);
                        qy5 qy5Var10 = (qy5) arrayList3.get(i3);
                        qy5 qy5Var11 = f99Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = z89Var6.a;
                        if (rwcVar2 != null) {
                            imageReceiver2.f0(rwcVar2);
                        } else {
                            imageReceiver2.X(qy5Var9, str, qy5Var10, null, qy5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        z89Var6.f();
                    } else {
                        String str4 = (qy5Var6 == null || !(qy5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        z89 z89Var7 = b99Var.c;
                        rwc rwcVar3 = (rwc) arrayList5.get(i3);
                        qy5 qy5Var12 = (qy5) arrayList3.get(i3);
                        qy5 qy5Var13 = (qy5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = z89Var7.a;
                        if (rwcVar3 != null) {
                            imageReceiver3.f0(rwcVar3);
                        } else {
                            imageReceiver3.X(qy5Var5, null, qy5Var12, null, qy5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        z89Var7.f();
                    }
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
                    b99Var.c.getImageReceiver().n1 = (byte) 2;
                    z89 z89Var3222 = b99Var.c;
                    int i4222 = f99Var.q1;
                    int i5222 = f99Var.r1;
                    z89Var3222.t(i4222, i4222, i5222, i5222);
                    b99Var.c.setTag(Integer.valueOf(i2));
                    return b99Var;
                }
            }
            str = null;
            qy5 qy5Var62 = (qy5) arrayList4.get(i3);
            xf0 xf0Var22 = this.g;
            i2 = k;
            if (xf0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(f99Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (f99Var.O0 == null) {
            }
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
            b99Var.c.getImageReceiver().n1 = (byte) 2;
            z89 z89Var32222 = b99Var.c;
            int i42222 = f99Var.q1;
            int i52222 = f99Var.r1;
            z89Var32222.t(i42222, i42222, i52222, i52222);
            b99Var.c.setTag(Integer.valueOf(i2));
            return b99Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        b99Var.c.getImageReceiver().k1 = new d99((Object) this, (byte) 0);
        b99Var.c.getImageReceiver().n1 = (byte) 2;
        z89 z89Var322222 = b99Var.c;
        int i422222 = f99Var.q1;
        int i522222 = f99Var.r1;
        z89Var322222.t(i422222, i422222, i522222, i522222);
        b99Var.c.setTag(Integer.valueOf(i2));
        return b99Var;
    }

    @Override // x98
    public final boolean f(View view, Object obj) {
        b99 b99Var = (b99) obj;
        return b99Var.a ? view == b99Var.b : view == b99Var.c;
    }

    @Override // x98
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((xf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        f99 f99Var = this.h;
        int size = f99Var.b1.size();
        if (f99Var.m1) {
            size++;
        }
        no7 no7Var = f99Var.W0;
        int max = Math.max(no7Var == null ? 0 : no7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new b99());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // tl2
    public final int j() {
        f99 f99Var = this.h;
        int size = f99Var.b1.size();
        if (f99Var.m1) {
            size++;
        }
        if (size >= 2) {
            return f99Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
