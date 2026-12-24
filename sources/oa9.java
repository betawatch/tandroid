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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oa9 extends wm2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public yg0 g;
    public final /* synthetic */ pa9 h;

    public oa9(pa9 pa9Var, Context context, q79 q79Var) {
        this.h = pa9Var;
        this.e = context;
        this.g = q79Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // mb8
    public final void a(j5d j5dVar, Object obj) {
        ma9 ma9Var = (ma9) obj;
        View view = ma9Var.b;
        if (view != null) {
            j5dVar.removeView(view);
        }
        if (ma9Var.a) {
            return;
        }
        ka9 ka9Var = ma9Var.c;
        if (ka9Var.getImageReceiver().q0 != null) {
            Drawable s = ka9Var.getImageReceiver().s();
            if (s instanceof ho) {
                ((ho) s).w(ka9Var);
            }
        }
        ka9Var.setRoundRadius(0);
        j5dVar.removeView(ka9Var);
        ka9Var.getImageReceiver().c();
    }

    @Override // mb8
    public final int b() {
        return this.c.size();
    }

    @Override // mb8
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ma9) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // mb8
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // mb8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(j5d j5dVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        ma9 ma9Var = (ma9) this.c.get(i);
        int k = k(i);
        pa9 pa9Var = this.h;
        boolean z3 = pa9Var.m1;
        SparseArray sparseArray2 = pa9Var.h1;
        ArrayList arrayList = pa9Var.f1;
        ArrayList arrayList2 = pa9Var.e1;
        ArrayList arrayList3 = pa9Var.b1;
        ArrayList arrayList4 = pa9Var.c1;
        ArrayList arrayList5 = pa9Var.d1;
        ArrayList arrayList6 = pa9Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            ma9Var.a = true;
            na9 na9Var = ma9Var.b;
            if (na9Var == null) {
                na9Var = new na9(context);
                ma9Var.b = na9Var;
            }
            if (na9Var.getParent() == null) {
                j5dVar.addView(ma9Var.b);
            }
            return ma9Var;
        }
        ma9Var.a = false;
        na9 na9Var2 = ma9Var.b;
        if (na9Var2 != null && na9Var2.getParent() != null) {
            j5dVar.removeView(ma9Var.b);
        }
        if (ma9Var.c == null) {
            ka9 ka9Var = new ka9(pa9Var, context, i, this.f);
            ma9Var.c = ka9Var;
            this.d.set(i, ka9Var);
        }
        if (ma9Var.c.getParent() == null) {
            j5dVar.addView(ma9Var.c);
        }
        ma9Var.c.getImageReceiver().A0 = true;
        int i3 = pa9Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                xz5 xz5Var = (xz5) arrayList6.get(i3);
                ma9Var.c.P = xz5Var != null;
                z = arrayList5.get(i3) == null;
                xz5 xz5Var2 = (xz5) arrayList4.get(i3);
                String str2 = (xz5Var2 == null || !(xz5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + pa9Var.I0;
                ka9 ka9Var2 = ma9Var.c;
                dzc dzcVar = (dzc) arrayList5.get(i3);
                xz5 xz5Var3 = (xz5) arrayList3.get(i3);
                xz5 xz5Var4 = (xz5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = ka9Var2.a;
                if (dzcVar != null) {
                    imageReceiver.f0(dzcVar);
                } else {
                    imageReceiver.X(xz5Var, null, xz5Var3, null, xz5Var4, str2, null, intValue, null, str3, 1);
                }
                ka9Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
                ma9Var.c.getImageReceiver().n1 = (byte) 2;
                ka9 ka9Var3 = ma9Var.c;
                int i4 = pa9Var.q1;
                int i5 = pa9Var.r1;
                ka9Var3.t(i4, i4, i5, i5);
                ma9Var.c.setTag(Integer.valueOf(i2));
                return ma9Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
            ma9Var.c.getImageReceiver().n1 = (byte) 2;
            ka9 ka9Var32 = ma9Var.c;
            int i42 = pa9Var.q1;
            int i52 = pa9Var.r1;
            ka9Var32.t(i42, i42, i52, i52);
            ma9Var.c.setTag(Integer.valueOf(i2));
            return ma9Var;
        }
        yg0 yg0Var = this.g;
        Drawable s = yg0Var == null ? null : yg0Var.getImageReceiver().s();
        if (s instanceof ho) {
            ho hoVar = (ho) s;
            if (hoVar.s()) {
                ma9Var.c.setImageDrawable(s);
                hoVar.f(ma9Var.c);
                hoVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    ma9Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    ka9 ka9Var4 = ma9Var.c;
                    if (ka9Var4.L == null) {
                        ka9Var4.L = new RadialProgress2(ka9Var4, null);
                        RadialProgress2 radialProgress2 = ma9Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        ma9Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, ma9Var.c.L);
                    }
                    if (pa9Var.k1) {
                        pa9Var.invalidate();
                    } else {
                        pa9Var.postInvalidateOnAnimation();
                    }
                }
                ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
                ma9Var.c.getImageReceiver().n1 = (byte) 2;
                ka9 ka9Var322 = ma9Var.c;
                int i422 = pa9Var.q1;
                int i522 = pa9Var.r1;
                ka9Var322.t(i422, i422, i522, i522);
                ma9Var.c.setTag(Integer.valueOf(i2));
                return ma9Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            xz5 xz5Var5 = (xz5) arrayList6.get(i3);
            ma9Var.c.P = xz5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!pa9Var.N0 || xz5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (xz5Var5.p == 2) {
                    str = "avatar";
                    xz5 xz5Var6 = (xz5) arrayList4.get(i3);
                    yg0 yg0Var2 = this.g;
                    i2 = k;
                    m = (yg0Var2 == null && pa9Var.i1) ? yg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(pa9Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        ka9 ka9Var5 = ma9Var.c;
                        xz5 xz5Var7 = (xz5) arrayList6.get(i3);
                        xz5 xz5Var8 = (xz5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        ka9Var5.getClass();
                        ka9Var5.a.X(xz5Var7, str, xz5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        ka9Var5.f();
                    } else if (pa9Var.O0 == null) {
                        ka9 ka9Var6 = ma9Var.c;
                        dzc dzcVar2 = (dzc) arrayList5.get(i3);
                        xz5 xz5Var9 = (xz5) arrayList6.get(i3);
                        xz5 xz5Var10 = (xz5) arrayList3.get(i3);
                        xz5 xz5Var11 = pa9Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = ka9Var6.a;
                        if (dzcVar2 != null) {
                            imageReceiver2.f0(dzcVar2);
                        } else {
                            imageReceiver2.X(xz5Var9, str, xz5Var10, null, xz5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        ka9Var6.f();
                    } else {
                        String str4 = (xz5Var6 == null || !(xz5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        ka9 ka9Var7 = ma9Var.c;
                        dzc dzcVar3 = (dzc) arrayList5.get(i3);
                        xz5 xz5Var12 = (xz5) arrayList3.get(i3);
                        xz5 xz5Var13 = (xz5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = ka9Var7.a;
                        if (dzcVar3 != null) {
                            imageReceiver3.f0(dzcVar3);
                        } else {
                            imageReceiver3.X(xz5Var5, null, xz5Var12, null, xz5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        ka9Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
                    ma9Var.c.getImageReceiver().n1 = (byte) 2;
                    ka9 ka9Var3222 = ma9Var.c;
                    int i4222 = pa9Var.q1;
                    int i5222 = pa9Var.r1;
                    ka9Var3222.t(i4222, i4222, i5222, i5222);
                    ma9Var.c.setTag(Integer.valueOf(i2));
                    return ma9Var;
                }
            }
            str = null;
            xz5 xz5Var62 = (xz5) arrayList4.get(i3);
            yg0 yg0Var22 = this.g;
            i2 = k;
            if (yg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(pa9Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (pa9Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
            ma9Var.c.getImageReceiver().n1 = (byte) 2;
            ka9 ka9Var32222 = ma9Var.c;
            int i42222 = pa9Var.q1;
            int i52222 = pa9Var.r1;
            ka9Var32222.t(i42222, i42222, i52222, i52222);
            ma9Var.c.setTag(Integer.valueOf(i2));
            return ma9Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        ma9Var.c.getImageReceiver().k1 = new r39((Object) this, (byte) 2);
        ma9Var.c.getImageReceiver().n1 = (byte) 2;
        ka9 ka9Var322222 = ma9Var.c;
        int i422222 = pa9Var.q1;
        int i522222 = pa9Var.r1;
        ka9Var322222.t(i422222, i422222, i522222, i522222);
        ma9Var.c.setTag(Integer.valueOf(i2));
        return ma9Var;
    }

    @Override // mb8
    public final boolean f(View view, Object obj) {
        ma9 ma9Var = (ma9) obj;
        return ma9Var.a ? view == ma9Var.b : view == ma9Var.c;
    }

    @Override // mb8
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
        pa9 pa9Var = this.h;
        int size = pa9Var.b1.size();
        if (pa9Var.m1) {
            size++;
        }
        yp7 yp7Var = pa9Var.W0;
        int max = Math.max(yp7Var == null ? 0 : yp7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new ma9());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // wm2
    public final int j() {
        pa9 pa9Var = this.h;
        int size = pa9Var.b1.size();
        if (pa9Var.m1) {
            size++;
        }
        if (size >= 2) {
            return pa9Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
