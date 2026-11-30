// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class if7 extends qa9 implements hq7 {
    public n9b E;
    public final Context c;
    public final cv1 f;
    public int h;
    public int n;
    public final trb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = wec.t0;
    public final hb6 F = new hb6(this, 29);

    public if7(Context context, cv1 cv1Var, trb trbVar, int i, boolean z) {
        this.s = trbVar;
        this.c = context;
        this.f = cv1Var;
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

    @Override // xa9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // xa9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.A5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // xa9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? qu6.d0(i2).Z0 : fh5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            a77 a77Var = (a77) arrayList2.get(i4);
            if ((!a77Var.z2() || a77Var.S2) && !hashSet.contains(Integer.valueOf(a77Var.e1()))) {
                arrayList.add(a77Var);
                hashSet.add(Integer.valueOf(a77Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!fh5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(fh5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!qu6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(qu6.d0(i2).k0() - this.h, 3, 0);
            }
            this.n = i3;
        }
        int b2 = b();
        if (b >= b2) {
            super.f();
            return;
        }
        if (i5 > 0) {
            l(b - i5, i5);
        }
        p(b, b2 - b);
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((hf7) view).a(this.E);
                return;
            }
            return;
        }
        ag3 ag3Var = (ag3) view;
        ag3Var.t2 = true;
        a77 a77Var = (a77) E(i);
        long B0 = a77.B0(a77Var.k);
        int i4 = a77Var.k.date;
        if (this.x) {
            ag3Var.s0 = true;
            long P1 = a77Var.P1();
            TLRPC.Message message = a77Var.k;
            TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
            if (messageFwdHeader != null) {
                i2 = messageFwdHeader.date;
                if (i2 == 0) {
                    int i5 = messageFwdHeader.saved_date;
                    if (i5 != 0) {
                        i2 = i5;
                    }
                }
                z = false;
                B0 = P1;
            }
            i2 = message.date;
            z = false;
            B0 = P1;
        } else {
            if (a77Var.O3() || gd2.o0(this.r, B0)) {
                B0 = a77Var.Z0();
            }
            z = true;
            i2 = i4;
        }
        ag3Var.f0(B0, a77Var, i2, z, false);
        ag3Var.setDialogCellDelegate(new ff7(this));
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View ag3Var;
        Context context = this.c;
        if (i != 0) {
            trb trbVar = this.s;
            if (i != 1) {
                ag3Var = i != 2 ? null : new hf7(context, trbVar);
            } else {
                ul4 ul4Var = new ul4(context, trbVar);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(7);
                ag3Var = ul4Var;
            }
        } else {
            ag3Var = new ag3(null, context, true, this.r, this.s);
        }
        return uv6.h(ag3Var, ag3Var, -1, -2);
    }
}
