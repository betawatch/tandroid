// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aq7 extends on9 implements m28 {
    public bob H;
    public final Context c;
    public final qx1 f;
    public int h;
    public int n;
    public final bqd s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = aee.w0;
    public final o47 I = new o47(this, 11);

    public aq7(Context context, qx1 qx1Var, bqd bqdVar, int i, boolean z) {
        this.s = bqdVar;
        this.c = context;
        this.f = qx1Var;
        this.w = i;
        this.x = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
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

    @Override // un9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // un9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override // un9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? c57.e0(i2).c1 : dr5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            hh7 hh7Var = (hh7) arrayList2.get(i4);
            if ((!hh7Var.J2() || hh7Var.V2) && !hashSet.contains(Integer.valueOf(hh7Var.i1()))) {
                arrayList.add(hh7Var);
                hashSet.add(Integer.valueOf(hh7Var.i1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!dr5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(dr5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!c57.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(c57.e0(i2).l0() - this.h, 3, 0);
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        int i2;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((zp7) view).a(this.H);
                return;
            }
            return;
        }
        ul3 ul3Var = (ul3) view;
        ul3Var.w2 = true;
        hh7 hh7Var = (hh7) E(i);
        long E0 = hh7.E0(hh7Var.k);
        int i4 = hh7Var.k.date;
        if (this.x) {
            ul3Var.u0 = true;
            long W1 = hh7Var.W1();
            TLRPC.Message message = hh7Var.k;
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
                E0 = W1;
            }
            i2 = message.date;
            z = false;
            E0 = W1;
        } else {
            if (hh7Var.a4() || xg2.o0(this.r, E0)) {
                E0 = hh7Var.d1();
            }
            z = true;
            i2 = i4;
        }
        ul3Var.b0(E0, hh7Var, i2, z, false);
        ul3Var.setDialogCellDelegate(new xp7(this));
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ul3Var;
        Context context = this.c;
        if (i != 0) {
            bqd bqdVar = this.s;
            if (i != 1) {
                ul3Var = i != 2 ? null : new zp7(context, bqdVar);
            } else {
                ht4 ht4Var = new ht4(context, bqdVar);
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(7);
                ul3Var = ht4Var;
            }
        } else {
            ul3Var = new ul3(null, context, true, this.r, this.s);
        }
        return cz6.h(ul3Var, ul3Var, -1, -2);
    }
}
