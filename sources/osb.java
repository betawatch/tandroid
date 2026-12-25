// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class osb extends oa {
    public final Context d;
    public final z6c e;
    public final msb f;
    public un9 h;
    public final /* synthetic */ ssb n;

    public osb(ssb ssbVar, Context context, z6c z6cVar, msb msbVar, xl8 xl8Var) {
        this.n = ssbVar;
        this.d = context;
        this.e = z6cVar;
        this.f = msbVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // zn9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((isb) arrayList.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        ssb ssbVar = this.n;
        ysb ysbVar = ssbVar.d0;
        ArrayList arrayList = ssbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        isb isbVar = (isb) arrayList.get(i);
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        int i5 = i + 1;
        isb isbVar2 = i5 < arrayList.size() ? (isb) arrayList.get(i5) : null;
        boolean z2 = isbVar2 != null && ((i3 = isbVar2.a) == i4 || (i3 == 9 && isbVar2.q == 1));
        if (i4 == 3) {
            xsb xsbVar = (xsb) view;
            boolean z3 = isbVar.n;
            xsbVar.d(z3, !z3);
            byte b = isbVar.i;
            float f = 1.0f;
            if (b > 0) {
                xsbVar.e(b, isbVar.j, isbVar.g);
                xsbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = isbVar.g;
                if (user != null) {
                    xsbVar.setUser(user);
                    if (isbVar.l && !isbVar.k) {
                        f = 0.5f;
                    }
                    xsbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = isbVar.h;
                    if (chat != null) {
                        int i6 = ysb.W1;
                        xsbVar.a(ysbVar.F0(chat), chat);
                    }
                }
            }
            if (!isbVar.k && !isbVar.l) {
                z = false;
            }
            xsbVar.c(z, false);
            xsbVar.setDivider(z2);
            xsbVar.setRedCheckbox(isbVar.m);
            xsbVar.w = ysbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (isbVar.o > 0) {
                    un9 un9Var = this.h;
                    i2 = Math.max(((un9Var == null || un9Var.getMeasuredHeight() <= 0) ? cn.q.y : this.h.getMeasuredHeight() + ssbVar.a0) - isbVar.o, cn.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = isbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (cn.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new ho9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new ho9(-1, Math.min(cn.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                hsb hsbVar = (hsb) view;
                CharSequence charSequence = isbVar.e;
                CharSequence charSequence2 = isbVar.f;
                hsbVar.a.setText(charSequence);
                hsbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                hsb hsbVar2 = (hsb) view;
                hsbVar2.a.setText(isbVar.e);
                hsbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((plb) view).b.getImageReceiver().v0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                m4c m4cVar = (m4c) view;
                if (isbVar.e == null) {
                    m4cVar.setFixedSize(12);
                    m4cVar.setText(null);
                    return;
                } else {
                    m4cVar.setFixedSize(0);
                    m4cVar.setText(isbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = isbVar.c;
                if (b2 == 0) {
                    ((w3c) view).l(isbVar.e, ysbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((w3c) view).l(isbVar.e, ysbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((w3c) view).l(isbVar.e, ysbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = isbVar.d;
                if (bitmapDrawable != null) {
                    ((w3c) view).v(isbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((w3c) view).q(isbVar.e, isbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((tr5) view).setText(isbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = ysb.W1;
                int f2 = (int) cq7.w1(ysbVar.a).r4.W1.f();
                int[] a = o5b.a(new int[]{0, 1, 10, 50, 100, v28.d3, v28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(ysbVar.A1, f2, 0);
                wfa wfaVar = new wfa((byte) 25);
                n5b n5bVar = new n5b();
                n5bVar.c = a;
                n5bVar.d = (byte) 20;
                n5bVar.e = wfaVar;
                ((o5b) view).d(j, n5bVar, new yw9(this, (byte) 21));
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View w3cVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new rsb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            z6c z6cVar = this.e;
            if (i == 3) {
                view = new xsb(context, z6cVar);
            } else if (i == 4) {
                view = new hsb(z6cVar, context, true);
            } else if (i == 11) {
                view = new hsb(z6cVar, context, false);
            } else if (i == 8) {
                View tr5Var = new tr5(context, z6cVar);
                f8c.h(d7c.b5, z6cVar, tr5Var);
                view = tr5Var;
            } else if (i == 5) {
                plb plbVar = new plb(context, null, 1, z6cVar);
                plbVar.d.setText(uo6.M0(2131747736, null));
                plbVar.e.setText(uo6.M0(2131745369, null));
                plbVar.a.setTranslationY(cn.M(24.0f));
                view = plbVar;
            } else if (i == 6) {
                View m4cVar = new m4c(context, z6cVar);
                m4cVar.setBackgroundColor(-15921907);
                view = m4cVar;
            } else {
                if (i == 7) {
                    w3cVar = new w3c(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    w3cVar = new w3c(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new o5b(context, z6cVar) : new la2(context, (byte) 26);
                }
                view = w3cVar;
            }
        }
        return new en9(view);
    }
}
