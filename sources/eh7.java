// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eh7 extends lc9 implements as7 {
    public lbb E;
    public final Context c;
    public final cw1 f;
    public int h;
    public int n;
    public final stb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = ygc.t0;
    public final pf7 F = new pf7(this, 1);

    public eh7(Context context, cw1 cw1Var, stb stbVar, int i, boolean z) {
        this.s = stbVar;
        this.c = context;
        this.f = cw1Var;
        this.w = i;
        this.x = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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

    @Override // sc9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // sc9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.A5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // sc9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? iw6.d0(i2).Z0 : yi5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            u87 u87Var = (u87) arrayList2.get(i4);
            if ((!u87Var.A2() || u87Var.S2) && !hashSet.contains(Integer.valueOf(u87Var.f1()))) {
                arrayList.add(u87Var);
                hashSet.add(Integer.valueOf(u87Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!yi5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(yi5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!iw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(iw6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((dh7) view).a(this.E);
                return;
            }
            return;
        }
        nh3 nh3Var = (nh3) view;
        nh3Var.t2 = true;
        u87 u87Var = (u87) E(i);
        long B0 = u87.B0(u87Var.k);
        int i4 = u87Var.k.date;
        if (this.x) {
            nh3Var.s0 = true;
            long Q1 = u87Var.Q1();
            TLRPC.Message message = u87Var.k;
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
            if (u87Var.P3() || oe2.o0(this.r, B0)) {
                B0 = u87Var.a1();
            }
            z = true;
            i2 = i4;
        }
        nh3Var.f0(B0, u87Var, i2, z, false);
        nh3Var.setDialogCellDelegate(new bh7(this));
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View nh3Var;
        Context context = this.c;
        if (i != 0) {
            stb stbVar = this.s;
            if (i != 1) {
                nh3Var = i != 2 ? null : new dh7(context, stbVar);
            } else {
                mn4 mn4Var = new mn4(context, stbVar);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(7);
                nh3Var = mn4Var;
            }
        } else {
            nh3Var = new nh3(null, context, true, this.r, this.s);
        }
        return x07.h(nh3Var, nh3Var, -1, -2);
    }
}
