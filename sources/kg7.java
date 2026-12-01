// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kg7 extends sb9 implements jr7 {
    public rab E;
    public final Context c;
    public final ov1 f;
    public int h;
    public int n;
    public final ysb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = bgc.t0;
    public final gg7 F = new gg7(this, 0);

    public kg7(Context context, ov1 ov1Var, ysb ysbVar, int i, boolean z) {
        this.s = ysbVar;
        this.c = context;
        this.f = ov1Var;
        this.w = i;
        this.x = z;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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

    @Override // bc9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // bc9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.A5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // bc9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? ov6.d0(i2).Z0 : di5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            a87 a87Var = (a87) arrayList2.get(i4);
            if ((!a87Var.z2() || a87Var.S2) && !hashSet.contains(Integer.valueOf(a87Var.e1()))) {
                arrayList.add(a87Var);
                hashSet.add(Integer.valueOf(a87Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!di5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(di5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!ov6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(ov6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((jg7) view).a(this.E);
                return;
            }
            return;
        }
        tg3 tg3Var = (tg3) view;
        tg3Var.t2 = true;
        a87 a87Var = (a87) E(i);
        long B0 = a87.B0(a87Var.k);
        int i4 = a87Var.k.date;
        if (this.x) {
            tg3Var.s0 = true;
            long P1 = a87Var.P1();
            TLRPC.Message message = a87Var.k;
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
            if (a87Var.O3() || ae2.o0(this.r, B0)) {
                B0 = a87Var.Z0();
            }
            z = true;
            i2 = i4;
        }
        tg3Var.e0(B0, a87Var, i2, z, false);
        tg3Var.setDialogCellDelegate(new hg7(this));
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View tg3Var;
        Context context = this.c;
        if (i != 0) {
            ysb ysbVar = this.s;
            if (i != 1) {
                tg3Var = i != 2 ? null : new jg7(context, ysbVar);
            } else {
                sm4 sm4Var = new sm4(context, ysbVar);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(7);
                tg3Var = sm4Var;
            }
        } else {
            tg3Var = new tg3(null, context, true, this.r, this.s);
        }
        return sw6.h(tg3Var, tg3Var, -1, -2);
    }
}
