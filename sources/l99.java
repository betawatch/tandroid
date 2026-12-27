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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l99 extends nm2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public vg0 g;
    public final /* synthetic */ m99 h;

    public l99(m99 m99Var, Context context, o69 o69Var) {
        this.h = m99Var;
        this.e = context;
        this.g = o69Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        j99 j99Var = (j99) obj;
        View view = j99Var.b;
        if (view != null) {
            aneVar.removeView(view);
        }
        if (j99Var.a) {
            return;
        }
        h99 h99Var = j99Var.c;
        if (h99Var.getImageReceiver().q0 != null) {
            Drawable s = h99Var.getImageReceiver().s();
            if (s instanceof fo) {
                ((fo) s).w(h99Var);
            }
        }
        h99Var.setRoundRadius(0);
        aneVar.removeView(h99Var);
        h99Var.getImageReceiver().c();
    }

    @Override // ia8
    public final int b() {
        return this.c.size();
    }

    @Override // ia8
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((j99) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override // ia8
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ac  */
    @Override // ia8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ane aneVar, int i) {
        int i2;
        SparseArray sparseArray;
        boolean z;
        boolean z2;
        String str;
        Bitmap m;
        j99 j99Var = (j99) this.c.get(i);
        int k = k(i);
        m99 m99Var = this.h;
        boolean z3 = m99Var.m1;
        SparseArray sparseArray2 = m99Var.h1;
        ArrayList arrayList = m99Var.f1;
        ArrayList arrayList2 = m99Var.e1;
        ArrayList arrayList3 = m99Var.b1;
        ArrayList arrayList4 = m99Var.c1;
        ArrayList arrayList5 = m99Var.d1;
        ArrayList arrayList6 = m99Var.a1;
        Context context = this.e;
        if (z3 && k == 0) {
            j99Var.a = true;
            k99 k99Var = j99Var.b;
            if (k99Var == null) {
                k99Var = new k99(context);
                j99Var.b = k99Var;
            }
            if (k99Var.getParent() == null) {
                aneVar.addView(j99Var.b);
            }
            return j99Var;
        }
        j99Var.a = false;
        k99 k99Var2 = j99Var.b;
        if (k99Var2 != null && k99Var2.getParent() != null) {
            aneVar.removeView(j99Var.b);
        }
        if (j99Var.c == null) {
            h99 h99Var = new h99(m99Var, context, i, this.f);
            j99Var.c = h99Var;
            this.d.set(i, h99Var);
        }
        if (j99Var.c.getParent() == null) {
            aneVar.addView(j99Var.c);
        }
        j99Var.c.getImageReceiver().A0 = true;
        int i3 = m99Var.m1 ? k - 1 : k;
        if (i3 != 0) {
            i2 = k;
            sparseArray = sparseArray2;
            if (i3 >= 0 && i3 < arrayList6.size()) {
                mz5 mz5Var = (mz5) arrayList6.get(i3);
                j99Var.c.P = mz5Var != null;
                z = arrayList5.get(i3) == null;
                mz5 mz5Var2 = (mz5) arrayList4.get(i3);
                String str2 = (mz5Var2 == null || !(mz5Var2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                String str3 = "avatar_" + m99Var.I0;
                h99 h99Var2 = j99Var.c;
                xge xgeVar = (xge) arrayList5.get(i3);
                mz5 mz5Var3 = (mz5) arrayList3.get(i3);
                mz5 mz5Var4 = (mz5) arrayList4.get(i3);
                int intValue = ((Integer) arrayList2.get(i3)).intValue();
                ImageReceiver imageReceiver = h99Var2.a;
                if (xgeVar != null) {
                    imageReceiver.f0(xgeVar);
                } else {
                    imageReceiver.X(mz5Var, null, mz5Var3, null, mz5Var4, str2, null, intValue, null, str3, 1);
                }
                h99Var2.f();
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                }
                j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
                j99Var.c.getImageReceiver().n1 = (byte) 2;
                h99 h99Var3 = j99Var.c;
                int i4 = m99Var.q1;
                int i5 = m99Var.r1;
                h99Var3.t(i4, i4, i5, i5);
                j99Var.c.setTag(Integer.valueOf(i2));
                return j99Var;
            }
            z = false;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
            j99Var.c.getImageReceiver().n1 = (byte) 2;
            h99 h99Var32 = j99Var.c;
            int i42 = m99Var.q1;
            int i52 = m99Var.r1;
            h99Var32.t(i42, i42, i52, i52);
            j99Var.c.setTag(Integer.valueOf(i2));
            return j99Var;
        }
        vg0 vg0Var = this.g;
        Drawable s = vg0Var == null ? null : vg0Var.getImageReceiver().s();
        if (s instanceof fo) {
            fo foVar = (fo) s;
            if (foVar.s()) {
                j99Var.c.setImageDrawable(s);
                foVar.f(j99Var.c);
                foVar.V = true;
                i2 = k;
                sparseArray = sparseArray2;
                z = false;
                if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    SparseArray sparseArray3 = sparseArray;
                    j99Var.c.L = (RadialProgress2) sparseArray3.get(i3);
                    h99 h99Var4 = j99Var.c;
                    if (h99Var4.L == null) {
                        h99Var4.L = new RadialProgress2(h99Var4, null);
                        RadialProgress2 radialProgress2 = j99Var.c.L;
                        radialProgress2.E = 0.0f;
                        radialProgress2.setIcon(10, false, false);
                        j99Var.c.L.setColors(1107296256, 1107296256, -1, -1);
                        sparseArray3.append(i3, j99Var.c.L);
                    }
                    if (m99Var.k1) {
                        m99Var.invalidate();
                    } else {
                        m99Var.postInvalidateOnAnimation();
                    }
                }
                j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
                j99Var.c.getImageReceiver().n1 = (byte) 2;
                h99 h99Var322 = j99Var.c;
                int i422 = m99Var.q1;
                int i522 = m99Var.r1;
                h99Var322.t(i422, i422, i522, i522);
                j99Var.c.setTag(Integer.valueOf(i2));
                return j99Var;
            }
        }
        if (i3 >= 0 && i3 < arrayList6.size()) {
            mz5 mz5Var5 = (mz5) arrayList6.get(i3);
            j99Var.c.P = mz5Var5 != null;
            boolean z4 = arrayList5.get(i3) == null;
            if (!m99Var.N0 || mz5Var5 == null) {
                z2 = z4;
            } else {
                z2 = z4;
                if (mz5Var5.p == 2) {
                    str = "avatar";
                    mz5 mz5Var6 = (mz5) arrayList4.get(i3);
                    vg0 vg0Var2 = this.g;
                    i2 = k;
                    m = (vg0Var2 == null && m99Var.i1) ? vg0Var2.getImageReceiver().m() : null;
                    StringBuilder sb = new StringBuilder("avatar_");
                    sparseArray = sparseArray2;
                    sb.append(m99Var.I0);
                    String sb2 = sb.toString();
                    if (m == null && arrayList5.get(i3) == null) {
                        h99 h99Var5 = j99Var.c;
                        mz5 mz5Var7 = (mz5) arrayList6.get(i3);
                        mz5 mz5Var8 = (mz5) arrayList3.get(i3);
                        int intValue2 = ((Integer) arrayList2.get(i3)).intValue();
                        h99Var5.getClass();
                        h99Var5.a.X(mz5Var7, str, mz5Var8, null, null, null, new BitmapDrawable((Resources) null, m), intValue2, null, sb2, 1);
                        h99Var5.f();
                    } else if (m99Var.O0 == null) {
                        h99 h99Var6 = j99Var.c;
                        xge xgeVar2 = (xge) arrayList5.get(i3);
                        mz5 mz5Var9 = (mz5) arrayList6.get(i3);
                        mz5 mz5Var10 = (mz5) arrayList3.get(i3);
                        mz5 mz5Var11 = m99Var.O0;
                        int intValue3 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver2 = h99Var6.a;
                        if (xgeVar2 != null) {
                            imageReceiver2.f0(xgeVar2);
                        } else {
                            imageReceiver2.X(mz5Var9, str, mz5Var10, null, mz5Var11, null, null, intValue3, null, sb2, 1);
                        }
                        h99Var6.f();
                    } else {
                        String str4 = (mz5Var6 == null || !(mz5Var6.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
                        h99 h99Var7 = j99Var.c;
                        xge xgeVar3 = (xge) arrayList5.get(i3);
                        mz5 mz5Var12 = (mz5) arrayList3.get(i3);
                        mz5 mz5Var13 = (mz5) arrayList4.get(i3);
                        int intValue4 = ((Integer) arrayList2.get(i3)).intValue();
                        ImageReceiver imageReceiver3 = h99Var7.a;
                        if (xgeVar3 != null) {
                            imageReceiver3.f0(xgeVar3);
                        } else {
                            imageReceiver3.X(mz5Var5, null, mz5Var12, null, mz5Var13, str4, null, intValue4, null, sb2, 1);
                        }
                        h99Var7.f();
                    }
                    z = z2;
                    if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
                    }
                    j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
                    j99Var.c.getImageReceiver().n1 = (byte) 2;
                    h99 h99Var3222 = j99Var.c;
                    int i4222 = m99Var.q1;
                    int i5222 = m99Var.r1;
                    h99Var3222.t(i4222, i4222, i5222, i5222);
                    j99Var.c.setTag(Integer.valueOf(i2));
                    return j99Var;
                }
            }
            str = null;
            mz5 mz5Var62 = (mz5) arrayList4.get(i3);
            vg0 vg0Var22 = this.g;
            i2 = k;
            if (vg0Var22 == null) {
            }
            StringBuilder sb3 = new StringBuilder("avatar_");
            sparseArray = sparseArray2;
            sb3.append(m99Var.I0);
            String sb22 = sb3.toString();
            if (m == null) {
            }
            if (m99Var.O0 == null) {
            }
            z = z2;
            if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
            }
            j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
            j99Var.c.getImageReceiver().n1 = (byte) 2;
            h99 h99Var32222 = j99Var.c;
            int i42222 = m99Var.q1;
            int i52222 = m99Var.r1;
            h99Var32222.t(i42222, i42222, i52222, i52222);
            j99Var.c.setTag(Integer.valueOf(i2));
            return j99Var;
        }
        i2 = k;
        sparseArray = sparseArray2;
        z = false;
        if ((i3 >= 0 || i3 >= arrayList.size() || arrayList.get(i3) == null) ? z : true) {
        }
        j99Var.c.getImageReceiver().k1 = new zk8(this, (byte) 8);
        j99Var.c.getImageReceiver().n1 = (byte) 2;
        h99 h99Var322222 = j99Var.c;
        int i422222 = m99Var.q1;
        int i522222 = m99Var.r1;
        h99Var322222.t(i422222, i422222, i522222, i522222);
        j99Var.c.setTag(Integer.valueOf(i2));
        return j99Var;
    }

    @Override // ia8
    public final boolean f(View view, Object obj) {
        j99 j99Var = (j99) obj;
        return j99Var.a ? view == j99Var.b : view == j99Var.c;
    }

    @Override // ia8
    public final void g() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((vg0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        m99 m99Var = this.h;
        int size = m99Var.b1.size();
        if (m99Var.m1) {
            size++;
        }
        fp7 fp7Var = m99Var.W0;
        int max = Math.max(fp7Var == null ? 0 : fp7Var.b.size(), size) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new j99());
            arrayList.add(null);
        }
        super.g();
    }

    @Override // nm2
    public final int j() {
        m99 m99Var = this.h;
        int size = m99Var.b1.size();
        if (m99Var.m1) {
            size++;
        }
        if (size >= 2) {
            return m99Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
