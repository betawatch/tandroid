// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gtb extends oa {
    public final Context d;
    public final krd e;
    public final etb f;
    public oo9 h;
    public final /* synthetic */ ktb n;

    public gtb(ktb ktbVar, Context context, krd krdVar, etb etbVar, tm8 tm8Var) {
        this.n = ktbVar;
        this.d = context;
        this.e = krdVar;
        this.f = etbVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // to9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // to9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((atb) arrayList.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        ktb ktbVar = this.n;
        ptb ptbVar = ktbVar.d0;
        ArrayList arrayList = ktbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        atb atbVar = (atb) arrayList.get(i);
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        int i5 = i + 1;
        atb atbVar2 = i5 < arrayList.size() ? (atb) arrayList.get(i5) : null;
        boolean z2 = atbVar2 != null && ((i3 = atbVar2.a) == i4 || (i3 == 9 && atbVar2.q == 1));
        if (i4 == 3) {
            otb otbVar = (otb) view;
            boolean z3 = atbVar.n;
            otbVar.d(z3, !z3);
            byte b = atbVar.i;
            float f = 1.0f;
            if (b > 0) {
                otbVar.e(b, atbVar.j, atbVar.g);
                otbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = atbVar.g;
                if (user != null) {
                    otbVar.setUser(user);
                    if (atbVar.l && !atbVar.k) {
                        f = 0.5f;
                    }
                    otbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = atbVar.h;
                    if (chat != null) {
                        int i6 = ptb.W1;
                        otbVar.a(ptbVar.F0(chat), chat);
                    }
                }
            }
            if (!atbVar.k && !atbVar.l) {
                z = false;
            }
            otbVar.c(z, false);
            otbVar.setDivider(z2);
            otbVar.setRedCheckbox(atbVar.m);
            otbVar.w = ptbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (atbVar.o > 0) {
                    oo9 oo9Var = this.h;
                    i2 = Math.max(((oo9Var == null || oo9Var.getMeasuredHeight() <= 0) ? an.q.y : this.h.getMeasuredHeight() + ktbVar.a0) - atbVar.o, an.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = atbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (an.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new bp9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new bp9(-1, Math.min(an.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                zsb zsbVar = (zsb) view;
                CharSequence charSequence = atbVar.e;
                CharSequence charSequence2 = atbVar.f;
                zsbVar.a.setText(charSequence);
                zsbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                zsb zsbVar2 = (zsb) view;
                zsbVar2.a.setText(atbVar.e);
                zsbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((hmb) view).b.getImageReceiver().v0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                xod xodVar = (xod) view;
                if (atbVar.e == null) {
                    xodVar.setFixedSize(12);
                    xodVar.setText(null);
                    return;
                } else {
                    xodVar.setFixedSize(0);
                    xodVar.setText(atbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = atbVar.c;
                if (b2 == 0) {
                    ((hod) view).l(atbVar.e, ptbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((hod) view).l(atbVar.e, ptbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((hod) view).l(atbVar.e, ptbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = atbVar.d;
                if (bitmapDrawable != null) {
                    ((hod) view).v(atbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((hod) view).q(atbVar.e, atbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((or5) view).setText(atbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = ptb.W1;
                int f2 = (int) kq7.w1(ptbVar.a).r4.Y1.f();
                int[] a = g6b.a(new int[]{0, 1, 10, 50, 100, e38.d3, e38.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(ptbVar.A1, f2, 0);
                oga ogaVar = new oga((byte) 25);
                f6b f6bVar = new f6b();
                f6bVar.c = a;
                f6bVar.d = (byte) 20;
                f6bVar.e = ogaVar;
                ((g6b) view).d(j, f6bVar, new rx9(this, (byte) 21));
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View hodVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new jtb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            krd krdVar = this.e;
            if (i == 3) {
                view = new otb(context, krdVar);
            } else if (i == 4) {
                view = new zsb(krdVar, context, true);
            } else if (i == 11) {
                view = new zsb(krdVar, context, false);
            } else if (i == 8) {
                View or5Var = new or5(context, krdVar);
                qsd.h(ord.b5, krdVar, or5Var);
                view = or5Var;
            } else if (i == 5) {
                hmb hmbVar = new hmb(context, null, 1, krdVar);
                hmbVar.d.setText(qo6.M0(2131747736, null));
                hmbVar.e.setText(qo6.M0(2131745369, null));
                hmbVar.a.setTranslationY(an.M(24.0f));
                view = hmbVar;
            } else if (i == 6) {
                View xodVar = new xod(context, krdVar);
                xodVar.setBackgroundColor(-15921907);
                view = xodVar;
            } else {
                if (i == 7) {
                    hodVar = new hod(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    hodVar = new hod(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new g6b(context, krdVar) : new ga2(context, (byte) 26);
                }
                view = hodVar;
            }
        }
        return new yn9(view);
    }
}
