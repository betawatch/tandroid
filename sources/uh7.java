// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uh7 extends be9 implements ut7 {
    public jdb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final nvb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = uic.t0;
    public final ub7 F = new ub7(this, 2);

    public uh7(Context context, gw1 gw1Var, nvb nvbVar, int i, boolean z) {
        this.s = nvbVar;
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

    @Override // ie9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // ie9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.C5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // ie9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? yw6.d0(i2).Z0 : mj5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            k97 k97Var = (k97) arrayList2.get(i4);
            if ((!k97Var.A2() || k97Var.S2) && !hashSet.contains(Integer.valueOf(k97Var.f1()))) {
                arrayList.add(k97Var);
                hashSet.add(Integer.valueOf(k97Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!mj5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(mj5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!yw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(yw6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((th7) view).a(this.E);
                return;
            }
            return;
        }
        sh3 sh3Var = (sh3) view;
        sh3Var.s2 = true;
        k97 k97Var = (k97) E(i);
        long B0 = k97.B0(k97Var.k);
        int i4 = k97Var.k.date;
        if (this.x) {
            sh3Var.r0 = true;
            long Q1 = k97Var.Q1();
            TLRPC.Message message = k97Var.k;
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
            if (k97Var.P3() || se2.o0(this.r, B0)) {
                B0 = k97Var.a1();
            }
            z = true;
            i2 = i4;
        }
        sh3Var.e0(B0, k97Var, i2, z, false);
        sh3Var.setDialogCellDelegate(new rh7(this));
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View sh3Var;
        Context context = this.c;
        if (i != 0) {
            nvb nvbVar = this.s;
            if (i != 1) {
                sh3Var = i != 2 ? null : new th7(context, nvbVar);
            } else {
                wn4 wn4Var = new wn4(context, nvbVar);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(7);
                sh3Var = wn4Var;
            }
        } else {
            sh3Var = new sh3(null, context, true, this.r, this.s);
        }
        return ez6.h(sh3Var, sh3Var, -1, -2);
    }
}
