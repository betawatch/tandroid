// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qk7 extends bh9 implements ax7 {
    public kfb H;
    public final Context c;
    public final yv1 f;
    public int h;
    public int n;
    public final ule s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = t9f.w0;
    public final yv6 I = new yv6(this, 15);

    public qk7(Context context, yv1 yv1Var, ule uleVar, int i, boolean z) {
        this.s = uleVar;
        this.c = context;
        this.f = yv1Var;
        this.w = i;
        this.x = z;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 0 || i == 2;
    }

    public final Object E(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return arrayList.get(i);
        }
        return null;
    }

    @Override // gh9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // gh9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override // gh9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? zz6.e0(i2).c1 : tl5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            dc7 dc7Var = (dc7) arrayList2.get(i4);
            if ((!dc7Var.L2() || dc7Var.W2) && !hashSet.contains(Integer.valueOf(dc7Var.j1()))) {
                arrayList.add(dc7Var);
                hashSet.add(Integer.valueOf(dc7Var.j1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!tl5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(tl5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!zz6.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(zz6.e0(i2).l0() - this.h, 3, 0);
            }
            this.n = i3;
        }
        int b2 = b();
        if (b >= b2) {
            super.f();
            return;
        }
        if (i5 > 0) {
            m(b - i5, i5);
        }
        p(b, b2 - b);
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((pk7) view).a(this.H);
                return;
            }
            return;
        }
        yi3 yi3Var = (yi3) view;
        yi3Var.w2 = true;
        dc7 dc7Var = (dc7) E(i);
        long E0 = dc7.E0(dc7Var.k);
        int i4 = dc7Var.k.date;
        if (this.x) {
            yi3Var.u0 = true;
            long X1 = dc7Var.X1();
            TLRPC.Message message = dc7Var.k;
            zhc zhcVar = message.fwd_from;
            if (zhcVar != null) {
                i2 = zhcVar.date;
                if (i2 == 0) {
                    int i5 = zhcVar.saved_date;
                    if (i5 != 0) {
                        i2 = i5;
                    }
                }
                z = false;
                E0 = X1;
            }
            i2 = message.date;
            z = false;
            E0 = X1;
        } else {
            if (dc7Var.c4() || qe2.o0(this.r, E0)) {
                E0 = dc7Var.d1();
            }
            z = true;
            i2 = i4;
        }
        yi3Var.d0(E0, dc7Var, i2, z, false);
        yi3Var.setDialogCellDelegate(new nk7(this));
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View yi3Var;
        Context context = this.c;
        if (i != 0) {
            ule uleVar = this.s;
            if (i != 1) {
                yi3Var = i != 2 ? null : new pk7(context, uleVar);
            } else {
                lp4 lp4Var = new lp4(context, uleVar);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(7);
                yi3Var = lp4Var;
            }
        } else {
            yi3Var = new yi3(null, context, true, this.r, this.s);
        }
        return zt6.i(yi3Var, yi3Var, -1, -2);
    }
}
