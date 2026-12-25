// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gq7 extends tn9 implements r28 {
    public iob H;
    public final Context c;
    public final wx1 f;
    public int h;
    public int n;
    public final z6c s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = yuc.w0;
    public final r17 I = new r17(this, 13);

    public gq7(Context context, wx1 wx1Var, z6c z6cVar, int i, boolean z) {
        this.s = z6cVar;
        this.c = context;
        this.f = wx1Var;
        this.w = i;
        this.x = z;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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

    @Override // zn9
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override // zn9
    public final int d(int i) {
        return i < this.e.size() ? 0 : 1;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override // zn9
    public final void f() {
        int b = b();
        ArrayList arrayList = this.e;
        arrayList.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        ArrayList arrayList2 = i == 0 ? i57.e0(i2).c1 : kr5.a(i2).b(i).a;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            qh7 qh7Var = (qh7) arrayList2.get(i4);
            if ((!qh7Var.J2() || qh7Var.V2) && !hashSet.contains(Integer.valueOf(qh7Var.i1()))) {
                arrayList.add(qh7Var);
                hashSet.add(Integer.valueOf(qh7Var.i1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList.size();
        if (i != 0) {
            if (!kr5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(kr5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!i57.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(i57.e0(i2).l0() - this.h, 3, 0);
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 != 0) {
            if (i3 == 2) {
                ((fq7) view).a(this.H);
                return;
            }
            return;
        }
        am3 am3Var = (am3) view;
        am3Var.v2 = true;
        qh7 qh7Var = (qh7) E(i);
        long E0 = qh7.E0(qh7Var.k);
        int i4 = qh7Var.k.date;
        if (this.x) {
            am3Var.u0 = true;
            long W1 = qh7Var.W1();
            TLRPC.Message message = qh7Var.k;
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
            if (qh7Var.a4() || fh2.o0(this.r, E0)) {
                E0 = qh7Var.d1();
            }
            z = true;
            i2 = i4;
        }
        am3Var.b0(E0, qh7Var, i2, z, false);
        am3Var.setDialogCellDelegate(new dq7(this));
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View am3Var;
        Context context = this.c;
        if (i != 0) {
            z6c z6cVar = this.s;
            if (i != 1) {
                am3Var = i != 2 ? null : new fq7(context, z6cVar);
            } else {
                nt4 nt4Var = new nt4(context, z6cVar);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(7);
                am3Var = nt4Var;
            }
        } else {
            am3Var = new am3(null, context, true, this.r, this.s);
        }
        return jz6.h(am3Var, am3Var, -1, -2);
    }
}
