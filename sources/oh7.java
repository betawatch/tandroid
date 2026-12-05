// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oh7 extends sd9 implements nt7 {
    public adb E;
    public final Context c;
    public final bw1 f;
    public int h;
    public int n;
    public final hvb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = nic.t0;
    public final ob7 F = new ob7(this, 2);

    public oh7(Context context, bw1 bw1Var, hvb hvbVar, int i, boolean z) {
        this.s = hvbVar;
        this.c = context;
        this.f = bw1Var;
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

    @Override // yd9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // yd9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.C5 && objArr[0] == this.E) {
            f();
        }
    }

    @Override // yd9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? sw6.d0(i2).Z0 : gj5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            e97 e97Var = (e97) arrayList2.get(i4);
            if ((!e97Var.A2() || e97Var.S2) && !hashSet.contains(Integer.valueOf(e97Var.f1()))) {
                arrayList.add(e97Var);
                hashSet.add(Integer.valueOf(e97Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!gj5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(gj5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!sw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(sw6.d0(i2).k0() - this.h, 3, 0);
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        int i2;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((nh7) view).a(this.E);
                return;
            }
            return;
        }
        mh3 mh3Var = (mh3) view;
        mh3Var.t2 = true;
        e97 e97Var = (e97) E(i);
        long B0 = e97.B0(e97Var.k);
        int i4 = e97Var.k.date;
        if (this.x) {
            mh3Var.s0 = true;
            long Q1 = e97Var.Q1();
            TLRPC.Message message = e97Var.k;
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
            if (e97Var.P3() || ne2.o0(this.r, B0)) {
                B0 = e97Var.a1();
            }
            z = true;
            i2 = i4;
        }
        mh3Var.e0(B0, e97Var, i2, z, false);
        mh3Var.setDialogCellDelegate(new lh7(this));
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View mh3Var;
        Context context = this.c;
        if (i != 0) {
            hvb hvbVar = this.s;
            if (i != 1) {
                mh3Var = i != 2 ? null : new nh7(context, hvbVar);
            } else {
                vn4 vn4Var = new vn4(context, hvbVar);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(7);
                mh3Var = vn4Var;
            }
        } else {
            mh3Var = new mh3(null, context, true, this.r, this.s);
        }
        return wx6.h(mh3Var, mh3Var, -1, -2);
    }
}
