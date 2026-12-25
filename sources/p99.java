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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p99 extends um2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public yg0 g;
    public final /* synthetic */ q99 h;

    public p99(q99 q99Var, Context context, t69 t69Var) {
        this.h = q99Var;
        this.e = context;
        this.g = t69Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // na8
    public final void a(y3d y3dVar, Object obj) {
        n99 n99Var = (n99) obj;
        View view = n99Var.b;
        if (view != null) {
            y3dVar.removeView(view);
        }
        if (n99Var.a) {
            return;
        }
        l99 l99Var = n99Var.c;
        if (l99Var.getImageReceiver().q0 != null) {
            Drawable s = l99Var.getImageReceiver().s();
            if (s instanceof ho) {
                ((ho) s).w(l99Var);
            }
        }
        l99Var.setRoundRadius(0);
        y3dVar.removeView(l99Var);
        l99Var.getImageReceiver().c();
    }

    @Override // na8
    public final int b() {
        return this.c.size();
    }

    @Override // na8
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((n99) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // na8
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // na8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(y3d y3dVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        n99 n99Var = (n99) this.c.get(i);
        int k = k(i);
        q99 q99Var = this.h;
        boolean z3 = q99Var.m1;
        SparseArray sparseArray2 = q99Var.h1;
        ArrayList arrayList = q99Var.f1;
        ArrayList arrayList2 = q99Var.e1;
        ArrayList arrayList3 = q99Var.b1;
        ArrayList arrayList4 = q99Var.c1;
        ArrayList arrayList5 = q99Var.d1;
        ArrayList arrayList6 = q99Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            n99Var.a = true;
            o99 o99Var = n99Var.b;
            if (o99Var == null) {
                o99Var = new o99(context);
                n99Var.b = o99Var;
            }
            if (o99Var.getParent() == null) {
                y3dVar.addView(n99Var.b);
            }
            return n99Var;
        }
        n99Var.a = false;
        o99 o99Var2 = n99Var.b;
        if (o99Var2 != null && o99Var2.getParent() != null) {
            y3dVar.removeView(n99Var.b);
        }
        if (n99Var.c == null) {
            l99 l99Var = new l99(q99Var, context, i, this.f);
            n99Var.c = l99Var;
            this.d.set(i, l99Var);
        }
        if (n99Var.c.getParent() == null) {
            y3dVar.addView(n99Var.c);
        }
        n99Var.c.getImageReceiver().A0 = true;
        int i3 = q99Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                tz5 tz5Var = (tz5) arrayList6.get(i3);
                n99Var.c.P = tz5Var != null;
                z = arrayList5.get(i3) == null;
                tz5 tz5Var2 = (tz5) arrayList4.get(i3);
                String str2 = (tz5Var2 == null || !(tz5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + q99Var.I0;
                l99 l99Var2 = n99Var.c;
                vxc vxcVar = (vxc) arrayList5.get(i3);
                tz5 tz5Var3 = (tz5) arrayList3.get(i3);
                tz5 tz5Var4 = (tz5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = l99Var2.a;
                if (vxcVar != null) {
                    imageReceiver.f0(vxcVar);
                } else {
                    imageReceiver.X(tz5Var, null, tz5Var3, null, tz5Var4, str2, null, intValue, null, str3, 1);
                }
                l99Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
                n99Var.c.getImageReceiver().n1 = (byte) 2;
                l99 l99Var3 = n99Var.c;
                int i4 = q99Var.q1;
                int i5 = q99Var.r1;
                l99Var3.t(i4, i4, i5, i5);
                n99Var.c.setTag(Integer.valueOf(i2));
                return n99Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
            n99Var.c.getImageReceiver().n1 = (byte) 2;
            l99 l99Var32 = n99Var.c;
            int i42 = q99Var.q1;
            int i52 = q99Var.r1;
            l99Var32.t(i42, i42, i52, i52);
            n99Var.c.setTag(Integer.valueOf(i2));
            return n99Var;
        }
        yg0 yg0Var = this.g;
        Drawable s = yg0Var == null ? null : yg0Var.getImageReceiver().s();
        if (s instanceof ho) {
            ho hoVar = (ho) s;
            if (hoVar.s()) {
                n99Var.c.setImageDrawable(s);
                hoVar.f(n99Var.c);
                hoVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    n99Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    l99 l99Var4 = n99Var.c;
                    if (l99Var4.L == null) {
                        l99Var4.L = new RadialProgress2(l99Var4, null);
                        RadialProgress2 radialProgress2 = n99Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        n99Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, n99Var.c.L);
                    }
                    if (q99Var.k1) {
                        q99Var.invalidate();
                    } else {
                        q99Var.postInvalidateOnAnimation();
                    }
                }
                n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
                n99Var.c.getImageReceiver().n1 = (byte) 2;
                l99 l99Var322 = n99Var.c;
                int i422 = q99Var.q1;
                int i522 = q99Var.r1;
                l99Var322.t(i422, i422, i522, i522);
                n99Var.c.setTag(Integer.valueOf(i2));
                return n99Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            tz5 tz5Var5 = (tz5) arrayList6.get(i3);
            n99Var.c.P = tz5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!q99Var.N0 || tz5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (tz5Var5.p == 2) {
                    str = "avatar";
                    tz5 tz5Var6 = (tz5) arrayList4.get(i3);
                    yg0 yg0Var2 = this.g;
                    i2 = k;
                    m = (yg0Var2 == null && q99Var.i1) ? yg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(q99Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        l99 l99Var5 = n99Var.c;
                        tz5 tz5Var7 = (tz5) arrayList6.get(i3);
                        tz5 tz5Var8 = (tz5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        l99Var5.getClass();
                        l99Var5.a.X(tz5Var7, str, tz5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        l99Var5.f();
                    } else if (q99Var.O0 == null) {
                        l99 l99Var6 = n99Var.c;
                        vxc vxcVar2 = (vxc) arrayList5.get(i3);
                        tz5 tz5Var9 = (tz5) arrayList6.get(i3);
                        tz5 tz5Var10 = (tz5) arrayList3.get(i3);
                        tz5 tz5Var11 = q99Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = l99Var6.a;
                        if (vxcVar2 != null) {
                            imageReceiver2.f0(vxcVar2);
                        } else {
                            imageReceiver2.X(tz5Var9, str, tz5Var10, null, tz5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        l99Var6.f();
                    } else {
                        String str4 = (tz5Var6 == null || !(tz5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        l99 l99Var7 = n99Var.c;
                        vxc vxcVar3 = (vxc) arrayList5.get(i3);
                        tz5 tz5Var12 = (tz5) arrayList3.get(i3);
                        tz5 tz5Var13 = (tz5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = l99Var7.a;
                        if (vxcVar3 != null) {
                            imageReceiver3.f0(vxcVar3);
                        } else {
                            imageReceiver3.X(tz5Var5, null, tz5Var12, null, tz5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        l99Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
                    n99Var.c.getImageReceiver().n1 = (byte) 2;
                    l99 l99Var3222 = n99Var.c;
                    int i4222 = q99Var.q1;
                    int i5222 = q99Var.r1;
                    l99Var3222.t(i4222, i4222, i5222, i5222);
                    n99Var.c.setTag(Integer.valueOf(i2));
                    return n99Var;
                }
            }
            str = null;
            tz5 tz5Var62 = (tz5) arrayList4.get(i3);
            yg0 yg0Var22 = this.g;
            i2 = k;
            if (yg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(q99Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (q99Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
            n99Var.c.getImageReceiver().n1 = (byte) 2;
            l99 l99Var32222 = n99Var.c;
            int i42222 = q99Var.q1;
            int i52222 = q99Var.r1;
            l99Var32222.t(i42222, i42222, i52222, i52222);
            n99Var.c.setTag(Integer.valueOf(i2));
            return n99Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        n99Var.c.getImageReceiver().k1 = new r29((Object) this, (byte) 2);
        n99Var.c.getImageReceiver().n1 = (byte) 2;
        l99 l99Var322222 = n99Var.c;
        int i422222 = q99Var.q1;
        int i522222 = q99Var.r1;
        l99Var322222.t(i422222, i422222, i522222, i522222);
        n99Var.c.setTag(Integer.valueOf(i2));
        return n99Var;
    }

    @Override // na8
    public final boolean f(View view, Object obj) {
        n99 n99Var = (n99) obj;
        return n99Var.a ? view == n99Var.b : view == n99Var.c;
    }

    @Override // na8
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((yg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        q99 q99Var = this.h;
        int size = q99Var.b1.size();
        if (q99Var.m1) {
            size++;
        }
        lp7 lp7Var = q99Var.W0;
        int max = Math.max(lp7Var == null ? 0 : lp7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new n99());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // um2
    public final int j() {
        q99 q99Var = this.h;
        int size = q99Var.b1.size();
        if (q99Var.m1) {
            size++;
        }
        if (size >= 2) {
            return q99Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
