// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class hjb extends oa {
    public final Context d;
    public final rxb e;
    public final fjb f;
    public ag9 h;
    public final /* synthetic */ ljb n;

    public hjb(ljb ljbVar, Context context, rxb rxbVar, fjb fjbVar, pe8 pe8Var) {
        this.n = ljbVar;
        this.d = context;
        this.e = rxbVar;
        this.f = fjbVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // fg9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // fg9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((bjb) arrayList.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        ljb ljbVar = this.n;
        rjb rjbVar = ljbVar.a0;
        ArrayList arrayList = ljbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        bjb bjbVar = (bjb) arrayList.get(i);
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        int i5 = i + 1;
        bjb bjbVar2 = i5 < arrayList.size() ? (bjb) arrayList.get(i5) : null;
        boolean z2 = bjbVar2 != null && ((i3 = bjbVar2.a) == i4 || (i3 == 9 && bjbVar2.q == 1));
        if (i4 == 3) {
            qjb qjbVar = (qjb) view;
            boolean z3 = bjbVar.n;
            qjbVar.d(z3, !z3);
            byte b = bjbVar.i;
            float f = 1.0f;
            if (b > 0) {
                qjbVar.e(b, bjbVar.j, bjbVar.g);
                qjbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = bjbVar.g;
                if (user != null) {
                    qjbVar.setUser(user);
                    if (bjbVar.l && !bjbVar.k) {
                        f = 0.5f;
                    }
                    qjbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = bjbVar.h;
                    if (chat != null) {
                        int i6 = rjb.T1;
                        qjbVar.a(rjbVar.E0(chat), chat);
                    }
                }
            }
            if (!bjbVar.k && !bjbVar.l) {
                z = false;
            }
            qjbVar.c(z, false);
            qjbVar.setDivider(z2);
            qjbVar.setRedCheckbox(bjbVar.m);
            qjbVar.w = rjbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (bjbVar.o > 0) {
                    ag9 ag9Var = this.h;
                    i2 = Math.max(((ag9Var == null || ag9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + ljbVar.U) - bjbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = bjbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new ng9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new ng9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                ajb ajbVar = (ajb) view;
                CharSequence charSequence = bjbVar.e;
                CharSequence charSequence2 = bjbVar.f;
                ajbVar.a.setText(charSequence);
                ajbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ajb ajbVar2 = (ajb) view;
                ajbVar2.a.setText(bjbVar.e);
                ajbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((tcb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                fvb fvbVar = (fvb) view;
                if (bjbVar.e == null) {
                    fvbVar.setFixedSize(12);
                    fvbVar.setText(null);
                    return;
                } else {
                    fvbVar.setFixedSize(0);
                    fvbVar.setText(bjbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = bjbVar.c;
                if (b2 == 0) {
                    ((pub) view).l(bjbVar.e, rjbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((pub) view).l(bjbVar.e, rjbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((pub) view).l(bjbVar.e, rjbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = bjbVar.d;
                if (bitmapDrawable != null) {
                    ((pub) view).v(bjbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((pub) view).q(bjbVar.e, bjbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((tl5) view).setText(bjbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = rjb.T1;
                int f2 = (int) ij7.s1(rjbVar.a).n4.Q1.f();
                int[] a = owa.a(new int[]{0, 1, 10, 50, 100, ov7.d3, ov7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(rjbVar.x1, f2, 0);
                gja gjaVar = new gja((byte) 20);
                nwa nwaVar = new nwa();
                nwaVar.c = a;
                nwaVar.d = (byte) 20;
                nwaVar.e = gjaVar;
                ((owa) view).d(j, nwaVar, new kq9(this, (byte) 18));
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View pubVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new kjb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            rxb rxbVar = this.e;
            if (i == 3) {
                view = new qjb(context, rxbVar);
            } else if (i == 4) {
                view = new ajb(rxbVar, context, true);
            } else if (i == 11) {
                view = new ajb(rxbVar, context, false);
            } else if (i == 8) {
                View tl5Var = new tl5(context, rxbVar);
                xyb.h(vxb.b5, rxbVar, tl5Var);
                view = tl5Var;
            } else if (i == 5) {
                tcb tcbVar = new tcb(context, null, 1, rxbVar);
                tcbVar.d.setText(fi6.M0(2131747813, null));
                tcbVar.e.setText(fi6.M0(2131745447, null));
                tcbVar.a.setTranslationY(bm.M(24.0f));
                view = tcbVar;
            } else if (i == 6) {
                View fvbVar = new fvb(context, rxbVar);
                fvbVar.setBackgroundColor(-15921907);
                view = fvbVar;
            } else {
                if (i == 7) {
                    pubVar = new pub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pubVar = new pub(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new owa(context, rxbVar) : new n82(context, (byte) 26);
                }
                view = pubVar;
            }
        }
        return new kf9(view);
    }
}
