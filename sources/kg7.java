// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kg7 extends qb9 implements ss7 {
    public g8b H;
    public final Context c;
    public final wu1 f;
    public int h;
    public int n;
    public final wue s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = zhf.w0;
    public final pt6 I = new pt6(this, 12);

    public kg7(Context context, wu1 wu1Var, wue wueVar, int i, boolean z) {
        this.s = wueVar;
        this.c = context;
        this.f = wu1Var;
        this.w = i;
        this.x = z;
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

    @Override // vb9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // vb9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override // vb9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? cw6.e0(i2).c1 : qi5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            z77 z77Var = (z77) arrayList2.get(i4);
            if ((!z77Var.L2() || z77Var.W2) && !hashSet.contains(Integer.valueOf(z77Var.j1()))) {
                arrayList.add(z77Var);
                hashSet.add(Integer.valueOf(z77Var.j1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!qi5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(qi5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!cw6.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(cw6.e0(i2).l0() - this.h, 3, 0);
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

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        int i2;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((jg7) view).a(this.H);
                return;
            }
            return;
        }
        hh3 hh3Var = (hh3) view;
        hh3Var.w2 = true;
        z77 z77Var = (z77) E(i);
        long E0 = z77.E0(z77Var.k);
        int i4 = z77Var.k.date;
        if (this.x) {
            hh3Var.u0 = true;
            long X1 = z77Var.X1();
            fac facVar = z77Var.k;
            jfc jfcVar = facVar.fwd_from;
            if (jfcVar != null) {
                i2 = jfcVar.date;
                if (i2 == 0) {
                    int i5 = jfcVar.saved_date;
                    if (i5 != 0) {
                        i2 = i5;
                    }
                }
                z = false;
                E0 = X1;
            }
            i2 = facVar.date;
            z = false;
            E0 = X1;
        } else {
            if (z77Var.c4() || gd2.o0(this.r, E0)) {
                E0 = z77Var.d1();
            }
            z = true;
            i2 = i4;
        }
        hh3Var.b0(E0, z77Var, i2, z, false);
        hh3Var.setDialogCellDelegate(new hg7(this));
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View hh3Var;
        Context context = this.c;
        if (i != 0) {
            wue wueVar = this.s;
            if (i != 1) {
                hh3Var = i != 2 ? null : new jg7(context, wueVar);
            } else {
                zm4 zm4Var = new zm4(context, wueVar);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(7);
                hh3Var = zm4Var;
            }
        } else {
            hh3Var = new hh3(null, context, true, this.r, this.s);
        }
        return zo6.j(hh3Var, hh3Var, -1, -2);
    }
}
