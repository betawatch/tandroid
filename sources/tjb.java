// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class tjb extends oa {
    public final Context d;
    public final cyb e;
    public final rjb f;
    public gg9 h;
    public final /* synthetic */ xjb n;

    public tjb(xjb xjbVar, Context context, cyb cybVar, rjb rjbVar, ve8 ve8Var) {
        this.n = xjbVar;
        this.d = context;
        this.e = cybVar;
        this.f = rjbVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // lg9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((njb) arrayList.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        xjb xjbVar = this.n;
        dkb dkbVar = xjbVar.a0;
        ArrayList arrayList = xjbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        njb njbVar = (njb) arrayList.get(i);
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        int i5 = i + 1;
        njb njbVar2 = i5 < arrayList.size() ? (njb) arrayList.get(i5) : null;
        boolean z2 = njbVar2 != null && ((i3 = njbVar2.a) == i4 || (i3 == 9 && njbVar2.q == 1));
        if (i4 == 3) {
            ckb ckbVar = (ckb) view;
            boolean z3 = njbVar.n;
            ckbVar.d(z3, !z3);
            byte b = njbVar.i;
            float f = 1.0f;
            if (b > 0) {
                ckbVar.e(b, njbVar.j, njbVar.g);
                ckbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = njbVar.g;
                if (user != null) {
                    ckbVar.setUser(user);
                    if (njbVar.l && !njbVar.k) {
                        f = 0.5f;
                    }
                    ckbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = njbVar.h;
                    if (chat != null) {
                        int i6 = dkb.T1;
                        ckbVar.a(dkbVar.E0(chat), chat);
                    }
                }
            }
            if (!njbVar.k && !njbVar.l) {
                z = false;
            }
            ckbVar.c(z, false);
            ckbVar.setDivider(z2);
            ckbVar.setRedCheckbox(njbVar.m);
            ckbVar.w = dkbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (njbVar.o > 0) {
                    gg9 gg9Var = this.h;
                    i2 = Math.max(((gg9Var == null || gg9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + xjbVar.U) - njbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = njbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new tg9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new tg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                mjb mjbVar = (mjb) view;
                CharSequence charSequence = njbVar.e;
                CharSequence charSequence2 = njbVar.f;
                mjbVar.a.setText(charSequence);
                mjbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                mjb mjbVar2 = (mjb) view;
                mjbVar2.a.setText(njbVar.e);
                mjbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((zcb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                qvb qvbVar = (qvb) view;
                if (njbVar.e == null) {
                    qvbVar.setFixedSize(12);
                    qvbVar.setText(null);
                    return;
                } else {
                    qvbVar.setFixedSize(0);
                    qvbVar.setText(njbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = njbVar.c;
                if (b2 == 0) {
                    ((avb) view).l(njbVar.e, dkbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((avb) view).l(njbVar.e, dkbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((avb) view).l(njbVar.e, dkbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = njbVar.d;
                if (bitmapDrawable != null) {
                    ((avb) view).v(njbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((avb) view).q(njbVar.e, njbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((yl5) view).setText(njbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = dkb.T1;
                int f2 = (int) oj7.s1(dkbVar.a).n4.Q1.f();
                int[] a = uwa.a(new int[]{0, 1, 10, 50, 100, uv7.d3, uv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(dkbVar.x1, f2, 0);
                mja mjaVar = new mja((byte) 20);
                twa twaVar = new twa();
                twaVar.c = a;
                twaVar.d = (byte) 20;
                twaVar.e = mjaVar;
                ((uwa) view).d(j, twaVar, new kp9(this, (byte) 19));
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View avbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new wjb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            cyb cybVar = this.e;
            if (i == 3) {
                view = new ckb(context, cybVar);
            } else if (i == 4) {
                view = new mjb(cybVar, context, true);
            } else if (i == 11) {
                view = new mjb(cybVar, context, false);
            } else if (i == 8) {
                View yl5Var = new yl5(context, cybVar);
                izb.h(gyb.b5, cybVar, yl5Var);
                view = yl5Var;
            } else if (i == 5) {
                zcb zcbVar = new zcb(context, null, 1, cybVar);
                zcbVar.d.setText(ki6.M0(2131747813, null));
                zcbVar.e.setText(ki6.M0(2131745447, null));
                zcbVar.a.setTranslationY(bm.M(24.0f));
                view = zcbVar;
            } else if (i == 6) {
                View qvbVar = new qvb(context, cybVar);
                qvbVar.setBackgroundColor(-15921907);
                view = qvbVar;
            } else {
                if (i == 7) {
                    avbVar = new avb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    avbVar = new avb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new uwa(context, cybVar) : new n82(context, (byte) 26);
                }
                view = avbVar;
            }
        }
        return new qf9(view);
    }
}
