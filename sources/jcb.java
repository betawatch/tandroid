// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class jcb extends oa {
    public final Context d;
    public final wue e;
    public final hcb f;
    public rb9 h;
    public final /* synthetic */ ncb n;

    public jcb(ncb ncbVar, Context context, wue wueVar, hcb hcbVar, lb8 lb8Var) {
        this.n = ncbVar;
        this.d = context;
        this.e = wueVar;
        this.f = hcbVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // vb9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((dcb) arrayList.get(i)).a;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2;
        int i3;
        ncb ncbVar = this.n;
        tcb tcbVar = ncbVar.d0;
        ArrayList arrayList = ncbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        dcb dcbVar = (dcb) arrayList.get(i);
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        int i5 = i + 1;
        dcb dcbVar2 = i5 < arrayList.size() ? (dcb) arrayList.get(i5) : null;
        boolean z2 = dcbVar2 != null && ((i3 = dcbVar2.a) == i4 || (i3 == 9 && dcbVar2.q == 1));
        if (i4 == 3) {
            scb scbVar = (scb) view;
            boolean z3 = dcbVar.n;
            scbVar.d(z3, !z3);
            byte b = dcbVar.i;
            float f = 1.0f;
            if (b > 0) {
                scbVar.e(b, dcbVar.j, dcbVar.g);
                scbVar.b(false, 1.0f);
            } else {
                s8d s8dVar = dcbVar.g;
                if (s8dVar != null) {
                    scbVar.setUser(s8dVar);
                    if (dcbVar.l && !dcbVar.k) {
                        f = 0.5f;
                    }
                    scbVar.b(false, f);
                } else {
                    iqb iqbVar = dcbVar.h;
                    if (iqbVar != null) {
                        int i6 = tcb.W1;
                        scbVar.a(tcbVar.E0(iqbVar), iqbVar);
                    }
                }
            }
            if (!dcbVar.k && !dcbVar.l) {
                z = false;
            }
            scbVar.c(z, false);
            scbVar.setDivider(z2);
            scbVar.setRedCheckbox(dcbVar.m);
            scbVar.w = tcbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (dcbVar.o > 0) {
                    rb9 rb9Var = this.h;
                    i2 = Math.max(((rb9Var == null || rb9Var.getMeasuredHeight() <= 0) ? pm.q.y : this.h.getMeasuredHeight() + ncbVar.a0) - dcbVar.o, pm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = dcbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (pm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new dc9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new dc9(-1, Math.min(pm.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                ccb ccbVar = (ccb) view;
                CharSequence charSequence = dcbVar.e;
                CharSequence charSequence2 = dcbVar.f;
                ccbVar.a.setText(charSequence);
                ccbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ccb ccbVar2 = (ccb) view;
                ccbVar2.a.setText(dcbVar.e);
                ccbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((r5b) view).b.getImageReceiver().u0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                hse hseVar = (hse) view;
                if (dcbVar.e == null) {
                    hseVar.setFixedSize(12);
                    hseVar.setText(null);
                    return;
                } else {
                    hseVar.setFixedSize(0);
                    hseVar.setText(dcbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = dcbVar.c;
                if (b2 == 0) {
                    ((rre) view).l(dcbVar.e, tcbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((rre) view).l(dcbVar.e, tcbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((rre) view).l(dcbVar.e, tcbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = dcbVar.d;
                if (bitmapDrawable != null) {
                    ((rre) view).v(dcbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((rre) view).q(dcbVar.e, dcbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((xi5) view).setText(dcbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = tcb.W1;
                int f2 = (int) gg7.w1(tcbVar.a).r4.Z1.f();
                int[] a = hqa.a(new int[]{0, 1, 10, 50, 100, ws7.d3, ws7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(tcbVar.A1, f2, 0);
                qba qbaVar = new qba((byte) 24);
                gqa gqaVar = new gqa();
                gqaVar.c = a;
                gqaVar.d = (byte) 20;
                gqaVar.e = qbaVar;
                ((hqa) view).d(j, gqaVar, new pk9(this, (byte) 21));
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View rreVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new mcb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            wue wueVar = this.e;
            if (i == 3) {
                view = new scb(context, wueVar);
            } else if (i == 4) {
                view = new ccb(wueVar, context, true);
            } else if (i == 11) {
                view = new ccb(wueVar, context, false);
            } else if (i == 8) {
                View xi5Var = new xi5(context, wueVar);
                bwe.h(ave.b5, wueVar, xi5Var);
                view = xi5Var;
            } else if (i == 5) {
                r5b r5bVar = new r5b(context, null, 1, wueVar);
                r5bVar.d.setText(rf6.M0(2131747703, null));
                r5bVar.e.setText(rf6.M0(2131745336, null));
                r5bVar.a.setTranslationY(pm.M(24.0f));
                view = r5bVar;
            } else if (i == 6) {
                View hseVar = new hse(context, wueVar);
                hseVar.setBackgroundColor(-15921907);
                view = hseVar;
            } else {
                if (i == 7) {
                    rreVar = new rre(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    rreVar = new rre(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new hqa(context, wueVar) : new b72(context, (byte) 27);
                }
                view = rreVar;
            }
        }
        return new bb9(view);
    }
}
