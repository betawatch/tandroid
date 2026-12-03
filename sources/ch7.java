// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ch7 extends kc9 implements zr7 {
    public kbb E;
    public final Context c;
    public final bw1 f;
    public int h;
    public int n;
    public final rtb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = xgc.t0;
    public final nf7 F = new nf7(this, 1);

    public ch7(Context context, bw1 bw1Var, rtb rtbVar, int i, boolean z) {
        this.s = rtbVar;
        this.c = context;
        this.f = bw1Var;
        this.w = i;
        this.x = z;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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

    @Override // rc9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // rc9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.A5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // rc9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? gw6.d0(i2).Z0 : wi5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            s87 s87Var = (s87) arrayList2.get(i4);
            if ((!s87Var.z2() || s87Var.S2) && !hashSet.contains(Integer.valueOf(s87Var.e1()))) {
                arrayList.add(s87Var);
                hashSet.add(Integer.valueOf(s87Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!wi5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(wi5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!gw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(gw6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        int i2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((bh7) view).a(this.E);
                return;
            }
            return;
        }
        mh3 mh3Var = (mh3) view;
        mh3Var.t2 = true;
        s87 s87Var = (s87) E(i);
        long B0 = s87.B0(s87Var.k);
        int i4 = s87Var.k.date;
        if (this.x) {
            mh3Var.s0 = true;
            long P1 = s87Var.P1();
            TLRPC.Message message = s87Var.k;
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
            if (s87Var.O3() || ne2.o0(this.r, B0)) {
                B0 = s87Var.Z0();
            }
            z = true;
            i2 = i4;
        }
        mh3Var.f0(B0, s87Var, i2, z, false);
        mh3Var.setDialogCellDelegate(new zg7(this));
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View mh3Var;
        Context context = this.c;
        if (i != 0) {
            rtb rtbVar = this.s;
            if (i != 1) {
                mh3Var = i != 2 ? null : new bh7(context, rtbVar);
            } else {
                kn4 kn4Var = new kn4(context, rtbVar);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(7);
                mh3Var = kn4Var;
            }
        } else {
            mh3Var = new mh3(null, context, true, this.r, this.s);
        }
        return my6.h(mh3Var, mh3Var, -1, -2);
    }
}
