// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sj7 extends fg9 implements qv7 {
    public sfb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final cyb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = ilc.t0;
    public final da7 F = new da7(this, (byte) 6);

    public sj7(Context context, gw1 gw1Var, cyb cybVar, int i, boolean z) {
        this.s = cybVar;
        this.c = context;
        this.f = gw1Var;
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

    @Override // lg9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // lg9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.C5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // lg9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? sy6.d0(i2).Z0 : pl5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            db7 db7Var = (db7) arrayList2.get(i4);
            if ((!db7Var.B2() || db7Var.T2) && !hashSet.contains(Integer.valueOf(db7Var.f1()))) {
                arrayList.add(db7Var);
                hashSet.add(Integer.valueOf(db7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!pl5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(pl5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!sy6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(sy6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        int i2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((rj7) view).a(this.E);
                return;
            }
            return;
        }
        ki3 ki3Var = (ki3) view;
        ki3Var.s2 = true;
        db7 db7Var = (db7) E(i);
        long B0 = db7.B0(db7Var.k);
        int i4 = db7Var.k.date;
        if (this.x) {
            ki3Var.r0 = true;
            long Q1 = db7Var.Q1();
            TLRPC.Message message = db7Var.k;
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
                B0 = Q1;
            }
            i2 = message.date;
            z = false;
            B0 = Q1;
        } else {
            if (db7Var.Q3() || bf2.o0(this.r, B0)) {
                B0 = db7Var.a1();
            }
            z = true;
            i2 = i4;
        }
        ki3Var.d0(B0, db7Var, i2, z, false);
        ki3Var.setDialogCellDelegate(new pj7(this));
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ki3Var;
        Context context = this.c;
        if (i != 0) {
            cyb cybVar = this.s;
            if (i != 1) {
                ki3Var = i != 2 ? null : new rj7(context, cybVar);
            } else {
                ro4 ro4Var = new ro4(context, cybVar);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(7);
                ki3Var = ro4Var;
            }
        } else {
            ki3Var = new ki3(null, context, true, this.r, this.s);
        }
        return g37.h(ki3Var, ki3Var, -1, -2);
    }
}
