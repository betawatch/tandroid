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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sw8 extends pi2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public de0 g;
    public final /* synthetic */ tw8 h;

    public sw8(tw8 tw8Var, Context context, wt8 wt8Var) {
        this.h = tw8Var;
        this.e = context;
        this.g = wt8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // yx7
    public final void a(emc emcVar, Object obj) {
        qw8 qw8Var = (qw8) obj;
        View view = qw8Var.b;
        if (view != null) {
            emcVar.removeView(view);
        }
        if (qw8Var.a) {
            return;
        }
        ow8 ow8Var = qw8Var.c;
        if (ow8Var.getImageReceiver().n0 != null) {
            Drawable t = ow8Var.getImageReceiver().t();
            if (t instanceof lm) {
                ((lm) t).w(ow8Var);
            }
        }
        ow8Var.setRoundRadius(0);
        emcVar.removeView(ow8Var);
        ow8Var.getImageReceiver().c();
    }

    @Override // yx7
    public final int b() {
        return this.c.size();
    }

    @Override // yx7
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((qw8) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // yx7
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // yx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(emc emcVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap n;
        qw8 qw8Var = (qw8) this.c.get(i);
        int k = k(i);
        tw8 tw8Var = this.h;
        boolean z3 = tw8Var.j1;
        SparseArray sparseArray2 = tw8Var.e1;
        ArrayList arrayList = tw8Var.c1;
        ArrayList arrayList2 = tw8Var.b1;
        ArrayList arrayList3 = tw8Var.Y0;
        ArrayList arrayList4 = tw8Var.Z0;
        ArrayList arrayList5 = tw8Var.a1;
        ArrayList arrayList6 = tw8Var.X0;
        Context context = this.e;
        if (z3 && k == 0) {
            qw8Var.a = true;
            rw8 rw8Var = qw8Var.b;
            if (rw8Var == null) {
                rw8Var = new rw8(context);
                qw8Var.b = rw8Var;
            }
            if (rw8Var.getParent() == null) {
                emcVar.addView(qw8Var.b);
            }
            return qw8Var;
        }
        qw8Var.a = false;
        rw8 rw8Var2 = qw8Var.b;
        if (rw8Var2 != null && rw8Var2.getParent() != null) {
            emcVar.removeView(qw8Var.b);
        }
        if (qw8Var.c == null) {
            ow8 ow8Var = new ow8(tw8Var, context, i, this.f);
            qw8Var.c = ow8Var;
            this.d.set(i, ow8Var);
        }
        if (qw8Var.c.getParent() == null) {
            emcVar.addView(qw8Var.c);
        }
        qw8Var.c.getImageReceiver().x0 = true;
        int i3 = tw8Var.j1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                mp5 mp5Var = (mp5) arrayList6.get(i3);
                qw8Var.c.M = mp5Var != null;
                z = arrayList5.get(i3) == null;
                mp5 mp5Var2 = (mp5) arrayList4.get(i3);
                String str2 = (mp5Var2 == null || !(mp5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + tw8Var.F0;
                ow8 ow8Var2 = qw8Var.c;
                hhc hhcVar = (hhc) arrayList5.get(i3);
                mp5 mp5Var3 = (mp5) arrayList3.get(i3);
                mp5 mp5Var4 = (mp5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = ow8Var2.a;
                if (hhcVar != null) {
                    imageReceiver.g0(hhcVar);
                } else {
                    imageReceiver.Y(mp5Var, null, mp5Var3, null, mp5Var4, str2, null, intValue, null, str3, 1);
                }
                ow8Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
                qw8Var.c.getImageReceiver().l1 = (byte) 2;
                ow8 ow8Var3 = qw8Var.c;
                int i4 = tw8Var.n1;
                int i5 = tw8Var.o1;
                ow8Var3.t(i4, i4, i5, i5);
                qw8Var.c.setTag(Integer.valueOf(i2));
                return qw8Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
            qw8Var.c.getImageReceiver().l1 = (byte) 2;
            ow8 ow8Var32 = qw8Var.c;
            int i42 = tw8Var.n1;
            int i52 = tw8Var.o1;
            ow8Var32.t(i42, i42, i52, i52);
            qw8Var.c.setTag(Integer.valueOf(i2));
            return qw8Var;
        }
        de0 de0Var = this.g;
        Drawable t = de0Var == null ? null : de0Var.getImageReceiver().t();
        if (t instanceof lm) {
            lm lmVar = (lm) t;
            if (lmVar.s()) {
                qw8Var.c.setImageDrawable(t);
                lmVar.f(qw8Var.c);
                lmVar.S = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    qw8Var.c.I = (RadialProgress2) sparseArray3.get(i3);
                    ow8 ow8Var4 = qw8Var.c;
                    if (ow8Var4.I == null) {
                        ow8Var4.I = new RadialProgress2(ow8Var4, null);
                        RadialProgress2 radialProgress2 = qw8Var.c.I;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        qw8Var.c.I.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, qw8Var.c.I);
                    }
                    if (tw8Var.h1) {
                        tw8Var.invalidate();
                    } else {
                        tw8Var.postInvalidateOnAnimation();
                    }
                }
                qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
                qw8Var.c.getImageReceiver().l1 = (byte) 2;
                ow8 ow8Var322 = qw8Var.c;
                int i422 = tw8Var.n1;
                int i522 = tw8Var.o1;
                ow8Var322.t(i422, i422, i522, i522);
                qw8Var.c.setTag(Integer.valueOf(i2));
                return qw8Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            mp5 mp5Var5 = (mp5) arrayList6.get(i3);
            qw8Var.c.M = mp5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!tw8Var.K0 || mp5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (mp5Var5.p == 2) {
                    str = "avatar";
                    mp5 mp5Var6 = (mp5) arrayList4.get(i3);
                    de0 de0Var2 = this.g;
                    i2 = k;
                    n = (de0Var2 == null && tw8Var.f1) ? de0Var2.getImageReceiver().n() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(tw8Var.F0);
                    String sb2 = sb.toString();
                    if (n == null && arrayList5.get(i3) == null) {
                        ow8 ow8Var5 = qw8Var.c;
                        mp5 mp5Var7 = (mp5) arrayList6.get(i3);
                        mp5 mp5Var8 = (mp5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        ow8Var5.getClass();
                        ow8Var5.a.Y(mp5Var7, str, mp5Var8, null, null, null, new BitmapDrawable((Resources) null, n), intValue2, null, sb2, 1);
                        ow8Var5.f();
                    } else if (tw8Var.L0 == null) {
                        ow8 ow8Var6 = qw8Var.c;
                        hhc hhcVar2 = (hhc) arrayList5.get(i3);
                        mp5 mp5Var9 = (mp5) arrayList6.get(i3);
                        mp5 mp5Var10 = (mp5) arrayList3.get(i3);
                        mp5 mp5Var11 = tw8Var.L0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = ow8Var6.a;
                        if (hhcVar2 != null) {
                            imageReceiver2.g0(hhcVar2);
                        } else {
                            imageReceiver2.Y(mp5Var9, str, mp5Var10, null, mp5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        ow8Var6.f();
                    } else {
                        String str4 = (mp5Var6 == null || !(mp5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        ow8 ow8Var7 = qw8Var.c;
                        hhc hhcVar3 = (hhc) arrayList5.get(i3);
                        mp5 mp5Var12 = (mp5) arrayList3.get(i3);
                        mp5 mp5Var13 = (mp5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = ow8Var7.a;
                        if (hhcVar3 != null) {
                            imageReceiver3.g0(hhcVar3);
                        } else {
                            imageReceiver3.Y(mp5Var5, null, mp5Var12, null, mp5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        ow8Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
                    qw8Var.c.getImageReceiver().l1 = (byte) 2;
                    ow8 ow8Var3222 = qw8Var.c;
                    int i4222 = tw8Var.n1;
                    int i5222 = tw8Var.o1;
                    ow8Var3222.t(i4222, i4222, i5222, i5222);
                    qw8Var.c.setTag(Integer.valueOf(i2));
                    return qw8Var;
                }
            }
            str = null;
            mp5 mp5Var62 = (mp5) arrayList4.get(i3);
            de0 de0Var22 = this.g;
            i2 = k;
            if (de0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(tw8Var.F0);
            String sb22 = sb3.toString();
            if (n == null) {
            }
            if (tw8Var.L0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
            qw8Var.c.getImageReceiver().l1 = (byte) 2;
            ow8 ow8Var32222 = qw8Var.c;
            int i42222 = tw8Var.n1;
            int i52222 = tw8Var.o1;
            ow8Var32222.t(i42222, i42222, i52222, i52222);
            qw8Var.c.setTag(Integer.valueOf(i2));
            return qw8Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        qw8Var.c.getImageReceiver().h1 = new zh4((Object) this, (byte) 29);
        qw8Var.c.getImageReceiver().l1 = (byte) 2;
        ow8 ow8Var322222 = qw8Var.c;
        int i422222 = tw8Var.n1;
        int i522222 = tw8Var.o1;
        ow8Var322222.t(i422222, i422222, i522222, i522222);
        qw8Var.c.setTag(Integer.valueOf(i2));
        return qw8Var;
    }

    @Override // yx7
    public final boolean f(View view, Object obj) {
        qw8 qw8Var = (qw8) obj;
        return qw8Var.a ? view == qw8Var.b : view == qw8Var.c;
    }

    @Override // yx7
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
        tw8 tw8Var = this.h;
        int size = tw8Var.Y0.size();
        if (tw8Var.j1) {
            size++;
        }
        ne7 ne7Var = tw8Var.T0;
        int max = Math.max(ne7Var == null ? 0 : ne7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new qw8());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // pi2
    public final int j() {
        tw8 tw8Var = this.h;
        int size = tw8Var.Y0.size();
        if (tw8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return tw8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
