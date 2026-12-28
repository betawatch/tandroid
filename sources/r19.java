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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r19 extends ak2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public cg0 g;
    public final /* synthetic */ s19 h;

    public r19(s19 s19Var, Context context, yy8 yy8Var) {
        this.h = s19Var;
        this.e = context;
        this.g = yy8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // p38
    public final void a(dff dffVar, Object obj) {
        o19 o19Var = (o19) obj;
        View view = o19Var.b;
        if (view != null) {
            dffVar.removeView(view);
        }
        if (o19Var.a) {
            return;
        }
        m19 m19Var = o19Var.c;
        if (m19Var.getImageReceiver().q0 != null) {
            Drawable s = m19Var.getImageReceiver().s();
            if (s instanceof rn) {
                ((rn) s).w(m19Var);
            }
        }
        m19Var.setRoundRadius(0);
        dffVar.removeView(m19Var);
        m19Var.getImageReceiver().c();
    }

    @Override // p38
    public final int b() {
        return this.c.size();
    }

    @Override // p38
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((o19) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // p38
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    @Override // p38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dff dffVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        String str;
        Bitmap m;
        o19 o19Var = (o19) this.c.get(i);
        int k = k(i);
        s19 s19Var = this.h;
        boolean z2 = s19Var.m1;
        SparseArray sparseArray2 = s19Var.h1;
        ArrayList arrayList = s19Var.f1;
        ArrayList arrayList2 = s19Var.e1;
        ArrayList arrayList3 = s19Var.b1;
        ArrayList arrayList4 = s19Var.c1;
        ArrayList arrayList5 = s19Var.d1;
        ArrayList arrayList6 = s19Var.a1;
        Context context = this.e;
        if (z2 && k == 0) {
            o19Var.a = true;
            p19 p19Var = o19Var.b;
            if (p19Var == null) {
                p19Var = new p19(context);
                o19Var.b = p19Var;
            }
            if (p19Var.getParent() == null) {
                dffVar.addView(o19Var.b);
            }
            return o19Var;
        }
        o19Var.a = false;
        p19 p19Var2 = o19Var.b;
        if (p19Var2 != null && p19Var2.getParent() != null) {
            dffVar.removeView(o19Var.b);
        }
        if (o19Var.c == null) {
            m19 m19Var = new m19(s19Var, context, i, this.f);
            o19Var.c = m19Var;
            this.d.set(i, m19Var);
        }
        if (o19Var.c.getParent() == null) {
            dffVar.addView(o19Var.c);
        }
        o19Var.c.getImageReceiver().A0 = true;
        int i3 = s19Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                yt5 yt5Var = (yt5) arrayList6.get(i3);
                o19Var.c.P = yt5Var != null;
                boolean z3 = arrayList5.get(i3) == null;
                yt5 yt5Var2 = (yt5) arrayList4.get(i3);
                String str2 = (yt5Var2 == null || !(yt5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + s19Var.I0;
                m19 m19Var2 = o19Var.c;
                w8f w8fVar = (w8f) arrayList5.get(i3);
                yt5 yt5Var3 = (yt5) arrayList3.get(i3);
                yt5 yt5Var4 = (yt5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = m19Var2.a;
                if (w8fVar != null) {
                    imageReceiver.e0(w8fVar);
                } else {
                    imageReceiver.W(yt5Var, null, yt5Var3, null, yt5Var4, str2, null, intValue, null, str3, 1);
                }
                m19Var2.f();
                z = z3;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
                o19Var.c.getImageReceiver().n1 = (byte) 2;
                m19 m19Var3 = o19Var.c;
                int i4 = s19Var.q1;
                int i5 = s19Var.r1;
                m19Var3.t(i4, i4, i5, i5);
                o19Var.c.setTag(Integer.valueOf(i2));
                return o19Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
            o19Var.c.getImageReceiver().n1 = (byte) 2;
            m19 m19Var32 = o19Var.c;
            int i42 = s19Var.q1;
            int i52 = s19Var.r1;
            m19Var32.t(i42, i42, i52, i52);
            o19Var.c.setTag(Integer.valueOf(i2));
            return o19Var;
        }
        cg0 cg0Var = this.g;
        Drawable s = cg0Var == null ? null : cg0Var.getImageReceiver().s();
        if (s instanceof rn) {
            rn rnVar = (rn) s;
            if (rnVar.s()) {
                o19Var.c.setImageDrawable(s);
                rnVar.f(o19Var.c);
                rnVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    o19Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    m19 m19Var4 = o19Var.c;
                    if (m19Var4.L == null) {
                        m19Var4.L = new RadialProgress2(m19Var4, null);
                        RadialProgress2 radialProgress2 = o19Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        o19Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, o19Var.c.L);
                    }
                    if (s19Var.k1) {
                        s19Var.invalidate();
                    } else {
                        s19Var.postInvalidateOnAnimation();
                    }
                }
                o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
                o19Var.c.getImageReceiver().n1 = (byte) 2;
                m19 m19Var322 = o19Var.c;
                int i422 = s19Var.q1;
                int i522 = s19Var.r1;
                m19Var322.t(i422, i422, i522, i522);
                o19Var.c.setTag(Integer.valueOf(i2));
                return o19Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            yt5 yt5Var5 = (yt5) arrayList6.get(i3);
            o19Var.c.P = yt5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!s19Var.N0 || yt5Var5 == null) {
                z = z4;
            } else {
                z = z4;
                if (yt5Var5.p == 2) {
                    str = "avatar";
                    yt5 yt5Var6 = (yt5) arrayList4.get(i3);
                    cg0 cg0Var2 = this.g;
                    i2 = k;
                    m = (cg0Var2 == null && s19Var.i1) ? cg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(s19Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        m19 m19Var5 = o19Var.c;
                        yt5 yt5Var7 = (yt5) arrayList6.get(i3);
                        yt5 yt5Var8 = (yt5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        m19Var5.getClass();
                        m19Var5.a.W(yt5Var7, str, yt5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        m19Var5.f();
                    } else if (s19Var.O0 == null) {
                        m19 m19Var6 = o19Var.c;
                        w8f w8fVar2 = (w8f) arrayList5.get(i3);
                        yt5 yt5Var9 = (yt5) arrayList6.get(i3);
                        yt5 yt5Var10 = (yt5) arrayList3.get(i3);
                        yt5 yt5Var11 = s19Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = m19Var6.a;
                        if (w8fVar2 != null) {
                            imageReceiver2.e0(w8fVar2);
                        } else {
                            imageReceiver2.W(yt5Var9, str, yt5Var10, null, yt5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        m19Var6.f();
                    } else {
                        String str4 = (yt5Var6 == null || !(yt5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        m19 m19Var7 = o19Var.c;
                        w8f w8fVar3 = (w8f) arrayList5.get(i3);
                        yt5 yt5Var12 = (yt5) arrayList3.get(i3);
                        yt5 yt5Var13 = (yt5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = m19Var7.a;
                        if (w8fVar3 != null) {
                            imageReceiver3.e0(w8fVar3);
                        } else {
                            imageReceiver3.W(yt5Var5, null, yt5Var12, null, yt5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        m19Var7.f();
                    }
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
                    o19Var.c.getImageReceiver().n1 = (byte) 2;
                    m19 m19Var3222 = o19Var.c;
                    int i4222 = s19Var.q1;
                    int i5222 = s19Var.r1;
                    m19Var3222.t(i4222, i4222, i5222, i5222);
                    o19Var.c.setTag(Integer.valueOf(i2));
                    return o19Var;
                }
            }
            str = null;
            yt5 yt5Var62 = (yt5) arrayList4.get(i3);
            cg0 cg0Var22 = this.g;
            i2 = k;
            if (cg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(s19Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (s19Var.O0 == null) {
            }
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
            o19Var.c.getImageReceiver().n1 = (byte) 2;
            m19 m19Var32222 = o19Var.c;
            int i42222 = s19Var.q1;
            int i52222 = s19Var.r1;
            m19Var32222.t(i42222, i42222, i52222, i52222);
            o19Var.c.setTag(Integer.valueOf(i2));
            return o19Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        o19Var.c.getImageReceiver().k1 = new q19(this, (byte) 0);
        o19Var.c.getImageReceiver().n1 = (byte) 2;
        m19 m19Var322222 = o19Var.c;
        int i422222 = s19Var.q1;
        int i522222 = s19Var.r1;
        m19Var322222.t(i422222, i422222, i522222, i522222);
        o19Var.c.setTag(Integer.valueOf(i2));
        return o19Var;
    }

    @Override // p38
    public final boolean f(View view, Object obj) {
        o19 o19Var = (o19) obj;
        return o19Var.a ? view == o19Var.b : view == o19Var.c;
    }

    @Override // p38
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
        s19 s19Var = this.h;
        int size = s19Var.b1.size();
        if (s19Var.m1) {
            size++;
        }
        qi7 qi7Var = s19Var.W0;
        int max = Math.max(qi7Var == null ? 0 : qi7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new o19());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // ak2
    public final int j() {
        s19 s19Var = this.h;
        int size = s19Var.b1.size();
        if (s19Var.m1) {
            size++;
        }
        if (size >= 2) {
            return s19Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
