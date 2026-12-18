// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lrb extends oa {
    public final Context d;
    public final f6c e;
    public final jrb f;
    public bn9 h;
    public final /* synthetic */ prb n;

    public lrb(prb prbVar, Context context, f6c f6cVar, jrb jrbVar, ll8 ll8Var) {
        this.n = prbVar;
        this.d = context;
        this.e = f6cVar;
        this.f = jrbVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // gn9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // gn9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((erb) arrayList.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        prb prbVar = this.n;
        urb urbVar = prbVar.d0;
        ArrayList arrayList = prbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        erb erbVar = (erb) arrayList.get(i);
        int i4 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        int i5 = i + 1;
        erb erbVar2 = i5 < arrayList.size() ? (erb) arrayList.get(i5) : null;
        boolean z2 = erbVar2 != null && ((i3 = erbVar2.a) == i4 || (i3 == 9 && erbVar2.q == 1));
        if (i4 == 3) {
            trb trbVar = (trb) view;
            boolean z3 = erbVar.n;
            trbVar.d(z3, !z3);
            byte b = erbVar.i;
            float f = 1.0f;
            if (b > 0) {
                trbVar.e(b, erbVar.j, erbVar.g);
                trbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = erbVar.g;
                if (user != null) {
                    trbVar.setUser(user);
                    if (erbVar.l && !erbVar.k) {
                        f = 0.5f;
                    }
                    trbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = erbVar.h;
                    if (chat != null) {
                        int i6 = urb.W1;
                        trbVar.a(urbVar.E0(chat), chat);
                    }
                }
            }
            if (!erbVar.k && !erbVar.l) {
                z = false;
            }
            trbVar.c(z, false);
            trbVar.setDivider(z2);
            trbVar.setRedCheckbox(erbVar.m);
            trbVar.w = urbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (erbVar.o > 0) {
                    bn9 bn9Var = this.h;
                    i2 = Math.max(((bn9Var == null || bn9Var.getMeasuredHeight() <= 0) ? cm.q.y : this.h.getMeasuredHeight() + prbVar.a0) - erbVar.o, cm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = erbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (cm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new on9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new on9(-1, Math.min(cm.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                drb drbVar = (drb) view;
                CharSequence charSequence = erbVar.e;
                CharSequence charSequence2 = erbVar.f;
                drbVar.a.setText(charSequence);
                drbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                drb drbVar2 = (drb) view;
                drbVar2.a.setText(erbVar.e);
                drbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((rkb) view).b.getImageReceiver().v0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                r3c r3cVar = (r3c) view;
                if (erbVar.e == null) {
                    r3cVar.setFixedSize(12);
                    r3cVar.setText(null);
                    return;
                } else {
                    r3cVar.setFixedSize(0);
                    r3cVar.setText(erbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = erbVar.c;
                if (b2 == 0) {
                    ((b3c) view).l(erbVar.e, urbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((b3c) view).l(erbVar.e, urbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((b3c) view).l(erbVar.e, urbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = erbVar.d;
                if (bitmapDrawable != null) {
                    ((b3c) view).v(erbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((b3c) view).q(erbVar.e, erbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((qq5) view).setText(erbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = urb.W1;
                int f2 = (int) ep7.s1(urbVar.a).q4.R1.f();
                int[] a = q4b.a(new int[]{0, 1, 10, 50, 100, v18.d3, v18.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(urbVar.A1, f2, 0);
                ffa ffaVar = new ffa((byte) 25);
                p4b p4bVar = new p4b();
                p4bVar.c = a;
                p4bVar.d = (byte) 20;
                p4bVar.e = ffaVar;
                ((q4b) view).d(j, p4bVar, new nx9(this, (byte) 18));
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View b3cVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new orb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            f6c f6cVar = this.e;
            if (i == 3) {
                view = new trb(context, f6cVar);
            } else if (i == 4) {
                view = new drb(f6cVar, context, true);
            } else if (i == 11) {
                view = new drb(f6cVar, context, false);
            } else if (i == 8) {
                View qq5Var = new qq5(context, f6cVar);
                m7c.h(j6c.b5, f6cVar, qq5Var);
                view = qq5Var;
            } else if (i == 5) {
                rkb rkbVar = new rkb(context, null, 1, f6cVar);
                rkbVar.d.setText(on6.M0(2131747777, null));
                rkbVar.e.setText(on6.M0(2131745411, null));
                rkbVar.a.setTranslationY(cm.M(24.0f));
                view = rkbVar;
            } else if (i == 6) {
                View r3cVar = new r3c(context, f6cVar);
                r3cVar.setBackgroundColor(-15921907);
                view = r3cVar;
            } else {
                if (i == 7) {
                    b3cVar = new b3c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    b3cVar = new b3c(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new q4b(context, f6cVar) : new q92(context, (byte) 26);
                }
                view = b3cVar;
            }
        }
        return new lm9(view);
    }
}
