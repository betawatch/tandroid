// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pi7 extends xe9 implements nu7 {
    public aeb E;
    public final Context c;
    public final hw1 f;
    public int h;
    public int n;
    public final ewb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = djc.t0;
    public final qa7 F = new qa7(this, 4);

    public pi7(Context context, hw1 hw1Var, ewb ewbVar, int i, boolean z) {
        this.s = ewbVar;
        this.c = context;
        this.f = hw1Var;
        this.w = i;
        this.x = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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

    @Override // df9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // df9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.C5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // df9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? rx6.d0(i2).Z0 : pk5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ca7 ca7Var = (ca7) arrayList2.get(i4);
            if ((!ca7Var.A2() || ca7Var.S2) && !hashSet.contains(Integer.valueOf(ca7Var.f1()))) {
                arrayList.add(ca7Var);
                hashSet.add(Integer.valueOf(ca7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!pk5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(pk5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!rx6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(rx6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((oi7) view).a(this.E);
                return;
            }
            return;
        }
        xh3 xh3Var = (xh3) view;
        xh3Var.s2 = true;
        ca7 ca7Var = (ca7) E(i);
        long B0 = ca7.B0(ca7Var.k);
        int i4 = ca7Var.k.date;
        if (this.x) {
            xh3Var.r0 = true;
            long Q1 = ca7Var.Q1();
            TLRPC.Message message = ca7Var.k;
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
            if (ca7Var.P3() || ve2.o0(this.r, B0)) {
                B0 = ca7Var.a1();
            }
            z = true;
            i2 = i4;
        }
        xh3Var.d0(B0, ca7Var, i2, z, false);
        xh3Var.setDialogCellDelegate(new mi7(this));
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View xh3Var;
        Context context = this.c;
        if (i != 0) {
            ewb ewbVar = this.s;
            if (i != 1) {
                xh3Var = i != 2 ? null : new oi7(context, ewbVar);
            } else {
                ao4 ao4Var = new ao4(context, ewbVar);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(7);
                xh3Var = ao4Var;
            }
        } else {
            xh3Var = new xh3(null, context, true, this.r, this.s);
        }
        return xz6.h(xh3Var, xh3Var, -1, -2);
    }
}
