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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i39 extends bk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public cg0 g;
    public final /* synthetic */ j39 h;

    public i39(j39 j39Var, Context context, p09 p09Var) {
        this.h = j39Var;
        this.e = context;
        this.g = p09Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // i58
    public final void a(ajf ajfVar, Object obj) {
        f39 f39Var = (f39) obj;
        View view = f39Var.b;
        if (view != null) {
            ajfVar.removeView(view);
        }
        if (f39Var.a) {
            return;
        }
        d39 d39Var = f39Var.c;
        if (d39Var.getImageReceiver().q0 != null) {
            Drawable s = d39Var.getImageReceiver().s();
            if (s instanceof rn) {
                ((rn) s).w(d39Var);
            }
        }
        d39Var.setRoundRadius(0);
        ajfVar.removeView(d39Var);
        d39Var.getImageReceiver().c();
    }

    @Override // i58
    public final int b() {
        return this.c.size();
    }

    @Override // i58
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((f39) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // i58
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // i58
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ajf ajfVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        String str;
        Bitmap m;
        f39 f39Var = (f39) this.c.get(i);
        int k = k(i);
        j39 j39Var = this.h;
        boolean z2 = j39Var.m1;
        SparseArray sparseArray2 = j39Var.h1;
        ArrayList arrayList = j39Var.f1;
        ArrayList arrayList2 = j39Var.e1;
        ArrayList arrayList3 = j39Var.b1;
        ArrayList arrayList4 = j39Var.c1;
        ArrayList arrayList5 = j39Var.d1;
        ArrayList arrayList6 = j39Var.a1;
        Context context = this.e;
        if (z2 && k == 0) {
            f39Var.a = true;
            g39 g39Var = f39Var.b;
            if (g39Var == null) {
                g39Var = new g39(context);
                f39Var.b = g39Var;
            }
            if (g39Var.getParent() == null) {
                ajfVar.addView(f39Var.b);
            }
            return f39Var;
        }
        f39Var.a = false;
        g39 g39Var2 = f39Var.b;
        if (g39Var2 != null && g39Var2.getParent() != null) {
            ajfVar.removeView(f39Var.b);
        }
        if (f39Var.c == null) {
            d39 d39Var = new d39(j39Var, context, i, this.f);
            f39Var.c = d39Var;
            this.d.set(i, d39Var);
        }
        if (f39Var.c.getParent() == null) {
            ajfVar.addView(f39Var.c);
        }
        f39Var.c.getImageReceiver().A0 = true;
        int i3 = j39Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                au5 au5Var = (au5) arrayList6.get(i3);
                f39Var.c.P = au5Var != null;
                boolean z3 = arrayList5.get(i3) == null;
                au5 au5Var2 = (au5) arrayList4.get(i3);
                String str2 = (au5Var2 == null || !(au5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + j39Var.I0;
                d39 d39Var2 = f39Var.c;
                ncf ncfVar = (ncf) arrayList5.get(i3);
                au5 au5Var3 = (au5) arrayList3.get(i3);
                au5 au5Var4 = (au5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = d39Var2.a;
                if (ncfVar != null) {
                    imageReceiver.e0(ncfVar);
                } else {
                    imageReceiver.W(au5Var, null, au5Var3, null, au5Var4, str2, null, intValue, null, str3, 1);
                }
                d39Var2.f();
                z = z3;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
                f39Var.c.getImageReceiver().n1 = (byte) 2;
                d39 d39Var3 = f39Var.c;
                int i4 = j39Var.q1;
                int i5 = j39Var.r1;
                d39Var3.t(i4, i4, i5, i5);
                f39Var.c.setTag(Integer.valueOf(i2));
                return f39Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
            f39Var.c.getImageReceiver().n1 = (byte) 2;
            d39 d39Var32 = f39Var.c;
            int i42 = j39Var.q1;
            int i52 = j39Var.r1;
            d39Var32.t(i42, i42, i52, i52);
            f39Var.c.setTag(Integer.valueOf(i2));
            return f39Var;
        }
        cg0 cg0Var = this.g;
        Drawable s = cg0Var == null ? null : cg0Var.getImageReceiver().s();
        if (s instanceof rn) {
            rn rnVar = (rn) s;
            if (rnVar.s()) {
                f39Var.c.setImageDrawable(s);
                rnVar.f(f39Var.c);
                rnVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    f39Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    d39 d39Var4 = f39Var.c;
                    if (d39Var4.L == null) {
                        d39Var4.L = new RadialProgress2(d39Var4, null);
                        RadialProgress2 radialProgress2 = f39Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        f39Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, f39Var.c.L);
                    }
                    if (j39Var.k1) {
                        j39Var.invalidate();
                    } else {
                        j39Var.postInvalidateOnAnimation();
                    }
                }
                f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
                f39Var.c.getImageReceiver().n1 = (byte) 2;
                d39 d39Var322 = f39Var.c;
                int i422 = j39Var.q1;
                int i522 = j39Var.r1;
                d39Var322.t(i422, i422, i522, i522);
                f39Var.c.setTag(Integer.valueOf(i2));
                return f39Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            au5 au5Var5 = (au5) arrayList6.get(i3);
            f39Var.c.P = au5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!j39Var.N0 || au5Var5 == null) {
                z = z4;
            } else {
                z = z4;
                if (au5Var5.p == 2) {
                    str = "avatar";
                    au5 au5Var6 = (au5) arrayList4.get(i3);
                    cg0 cg0Var2 = this.g;
                    i2 = k;
                    m = (cg0Var2 == null && j39Var.i1) ? cg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(j39Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        d39 d39Var5 = f39Var.c;
                        au5 au5Var7 = (au5) arrayList6.get(i3);
                        au5 au5Var8 = (au5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        d39Var5.getClass();
                        d39Var5.a.W(au5Var7, str, au5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        d39Var5.f();
                    } else if (j39Var.O0 == null) {
                        d39 d39Var6 = f39Var.c;
                        ncf ncfVar2 = (ncf) arrayList5.get(i3);
                        au5 au5Var9 = (au5) arrayList6.get(i3);
                        au5 au5Var10 = (au5) arrayList3.get(i3);
                        au5 au5Var11 = j39Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = d39Var6.a;
                        if (ncfVar2 != null) {
                            imageReceiver2.e0(ncfVar2);
                        } else {
                            imageReceiver2.W(au5Var9, str, au5Var10, null, au5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        d39Var6.f();
                    } else {
                        String str4 = (au5Var6 == null || !(au5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        d39 d39Var7 = f39Var.c;
                        ncf ncfVar3 = (ncf) arrayList5.get(i3);
                        au5 au5Var12 = (au5) arrayList3.get(i3);
                        au5 au5Var13 = (au5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = d39Var7.a;
                        if (ncfVar3 != null) {
                            imageReceiver3.e0(ncfVar3);
                        } else {
                            imageReceiver3.W(au5Var5, null, au5Var12, null, au5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        d39Var7.f();
                    }
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
                    f39Var.c.getImageReceiver().n1 = (byte) 2;
                    d39 d39Var3222 = f39Var.c;
                    int i4222 = j39Var.q1;
                    int i5222 = j39Var.r1;
                    d39Var3222.t(i4222, i4222, i5222, i5222);
                    f39Var.c.setTag(Integer.valueOf(i2));
                    return f39Var;
                }
            }
            str = null;
            au5 au5Var62 = (au5) arrayList4.get(i3);
            cg0 cg0Var22 = this.g;
            i2 = k;
            if (cg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(j39Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (j39Var.O0 == null) {
            }
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
            f39Var.c.getImageReceiver().n1 = (byte) 2;
            d39 d39Var32222 = f39Var.c;
            int i42222 = j39Var.q1;
            int i52222 = j39Var.r1;
            d39Var32222.t(i42222, i42222, i52222, i52222);
            f39Var.c.setTag(Integer.valueOf(i2));
            return f39Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        f39Var.c.getImageReceiver().k1 = new h39(this, (byte) 0);
        f39Var.c.getImageReceiver().n1 = (byte) 2;
        d39 d39Var322222 = f39Var.c;
        int i422222 = j39Var.q1;
        int i522222 = j39Var.r1;
        d39Var322222.t(i422222, i422222, i522222, i522222);
        f39Var.c.setTag(Integer.valueOf(i2));
        return f39Var;
    }

    @Override // i58
    public final boolean f(View view, Object obj) {
        f39 f39Var = (f39) obj;
        return f39Var.a ? view == f39Var.b : view == f39Var.c;
    }

    @Override // i58
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((cg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        j39 j39Var = this.h;
        int size = j39Var.b1.size();
        if (j39Var.m1) {
            size++;
        }
        vj7 vj7Var = j39Var.W0;
        int max = Math.max(vj7Var == null ? 0 : vj7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new f39());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // bk2
    public final int j() {
        j39 j39Var = this.h;
        int size = j39Var.b1.size();
        if (j39Var.m1) {
            size++;
        }
        if (size >= 2) {
            return j39Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
