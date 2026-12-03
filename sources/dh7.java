// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dh7 extends lc9 implements as7 {
    public lbb E;
    public final Context c;
    public final bw1 f;
    public int h;
    public int n;
    public final stb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = ygc.t0;
    public final of7 F = new of7(this, 1);

    public dh7(Context context, bw1 bw1Var, stb stbVar, int i, boolean z) {
        this.s = stbVar;
        this.c = context;
        this.f = bw1Var;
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
        ArrayList arrayList2 = i == 0 ? hw6.d0(i2).Z0 : xi5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            t87 t87Var = (t87) arrayList2.get(i4);
            if ((!t87Var.z2() || t87Var.S2) && !hashSet.contains(Integer.valueOf(t87Var.e1()))) {
                arrayList.add(t87Var);
                hashSet.add(Integer.valueOf(t87Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!xi5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(xi5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!hw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(hw6.d0(i2).k0() - this.h, 3, 0);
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
                ((ch7) view).a(this.E);
                return;
            }
            return;
        }
        mh3 mh3Var = (mh3) view;
        mh3Var.t2 = true;
        t87 t87Var = (t87) E(i);
        long B0 = t87.B0(t87Var.k);
        int i4 = t87Var.k.date;
        if (this.x) {
            mh3Var.s0 = true;
            long P1 = t87Var.P1();
            TLRPC.Message message = t87Var.k;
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
            if (t87Var.O3() || ne2.o0(this.r, B0)) {
                B0 = t87Var.Z0();
            }
            z = true;
            i2 = i4;
        }
        mh3Var.f0(B0, t87Var, i2, z, false);
        mh3Var.setDialogCellDelegate(new ah7(this));
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View mh3Var;
        Context context = this.c;
        if (i != 0) {
            stb stbVar = this.s;
            if (i != 1) {
                mh3Var = i != 2 ? null : new ch7(context, stbVar);
            } else {
                ln4 ln4Var = new ln4(context, stbVar);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(7);
                mh3Var = ln4Var;
            }
        } else {
            mh3Var = new mh3(null, context, true, this.r, this.s);
        }
        return ny6.h(mh3Var, mh3Var, -1, -2);
    }
}
