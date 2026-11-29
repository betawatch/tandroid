// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cf7 extends t99 implements kp7 {
    public n8b E;
    public final Context c;
    public final zv1 f;
    public int h;
    public int n;
    public final wqb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = aec.t0;
    public final c97 F = new c97(this, 2);

    public cf7(Context context, zv1 zv1Var, wqb wqbVar, int i, boolean z) {
        this.s = wqbVar;
        this.c = context;
        this.f = zv1Var;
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

    @Override // aa9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // aa9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.A5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // aa9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? iu6.d0(i2).Z0 : wg5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            s67 s67Var = (s67) arrayList2.get(i4);
            if ((!s67Var.z2() || s67Var.S2) && !hashSet.contains(Integer.valueOf(s67Var.e1()))) {
                arrayList.add(s67Var);
                hashSet.add(Integer.valueOf(s67Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!wg5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(wg5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!iu6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(iu6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((bf7) view).a(this.E);
                return;
            }
            return;
        }
        xg3 xg3Var = (xg3) view;
        xg3Var.t2 = true;
        s67 s67Var = (s67) E(i);
        long B0 = s67.B0(s67Var.k);
        int i4 = s67Var.k.date;
        if (this.x) {
            xg3Var.s0 = true;
            long P1 = s67Var.P1();
            TLRPC.Message message = s67Var.k;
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
            if (s67Var.O3() || de2.o0(this.r, B0)) {
                B0 = s67Var.Z0();
            }
            z = true;
            i2 = i4;
        }
        xg3Var.f0(B0, s67Var, i2, z, false);
        xg3Var.setDialogCellDelegate(new ze7(this));
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View xg3Var;
        Context context = this.c;
        if (i != 0) {
            wqb wqbVar = this.s;
            if (i != 1) {
                xg3Var = i != 2 ? null : new bf7(context, wqbVar);
            } else {
                xl4 xl4Var = new xl4(context, wqbVar);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(7);
                xg3Var = xl4Var;
            }
        } else {
            xg3Var = new xg3(null, context, true, this.r, this.s);
        }
        return ow6.h(xg3Var, xg3Var, -1, -2);
    }
}
