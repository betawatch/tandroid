// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ojb extends ma {
    public final Context d;
    public final ule e;
    public final mjb f;
    public ch9 h;
    public final /* synthetic */ sjb n;

    public ojb(sjb sjbVar, Context context, ule uleVar, mjb mjbVar, hg8 hg8Var) {
        this.n = sjbVar;
        this.d = context;
        this.e = uleVar;
        this.f = mjbVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // gh9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((ijb) arrayList.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        int i3;
        sjb sjbVar = this.n;
        xjb xjbVar = sjbVar.d0;
        ArrayList arrayList = sjbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ijb ijbVar = (ijb) arrayList.get(i);
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        int i5 = i + 1;
        ijb ijbVar2 = i5 < arrayList.size() ? (ijb) arrayList.get(i5) : null;
        boolean z2 = ijbVar2 != null && ((i3 = ijbVar2.a) == i4 || (i3 == 9 && ijbVar2.q == 1));
        if (i4 == 3) {
            wjb wjbVar = (wjb) view;
            boolean z3 = ijbVar.n;
            wjbVar.d(z3, !z3);
            byte b = ijbVar.i;
            float f = 1.0f;
            if (b > 0) {
                wjbVar.e(b, ijbVar.j, ijbVar.g);
                wjbVar.b(false, 1.0f);
            } else {
                k2d k2dVar = ijbVar.g;
                if (k2dVar != null) {
                    wjbVar.setUser(k2dVar);
                    if (ijbVar.l && !ijbVar.k) {
                        f = 0.5f;
                    }
                    wjbVar.b(false, f);
                } else {
                    bxb bxbVar = ijbVar.h;
                    if (bxbVar != null) {
                        int i6 = xjb.W1;
                        wjbVar.a(xjbVar.F0(bxbVar), bxbVar);
                    }
                }
            }
            if (!ijbVar.k && !ijbVar.l) {
                z = false;
            }
            wjbVar.c(z, false);
            wjbVar.setDivider(z2);
            wjbVar.setRedCheckbox(ijbVar.m);
            wjbVar.w = xjbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (ijbVar.o > 0) {
                    ch9 ch9Var = this.h;
                    i2 = Math.max(((ch9Var == null || ch9Var.getMeasuredHeight() <= 0) ? nm.q.y : this.h.getMeasuredHeight() + sjbVar.a0) - ijbVar.o, nm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = ijbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (nm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new oh9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new oh9(-1, Math.min(nm.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                hjb hjbVar = (hjb) view;
                CharSequence charSequence = ijbVar.e;
                CharSequence charSequence2 = ijbVar.f;
                hjbVar.a.setText(charSequence);
                hjbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                hjb hjbVar2 = (hjb) view;
                hjbVar2.a.setText(ijbVar.e);
                hjbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((scb) view).b.getImageReceiver().u0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                fje fjeVar = (fje) view;
                if (ijbVar.e == null) {
                    fjeVar.setFixedSize(12);
                    fjeVar.setText(null);
                    return;
                } else {
                    fjeVar.setFixedSize(0);
                    fjeVar.setText(ijbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = ijbVar.c;
                if (b2 == 0) {
                    ((pie) view).l(ijbVar.e, xjbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((pie) view).l(ijbVar.e, xjbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((pie) view).l(ijbVar.e, xjbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = ijbVar.d;
                if (bitmapDrawable != null) {
                    ((pie) view).v(ijbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((pie) view).q(ijbVar.e, ijbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((bm5) view).setText(ijbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = xjb.W1;
                int f2 = (int) mk7.w1(xjbVar.a).r4.Z1.f();
                int[] a = zwa.a(new int[]{0, 1, 10, 50, 100, ex7.d3, ex7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(xjbVar.A1, f2, 0);
                xha xhaVar = new xha((byte) 24);
                ywa ywaVar = new ywa();
                ywaVar.c = a;
                ywaVar.d = (byte) 20;
                ywaVar.e = xhaVar;
                ((zwa) view).d(j, ywaVar, new fq9(this, (byte) 21));
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View pieVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new rjb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            ule uleVar = this.e;
            if (i == 3) {
                view = new wjb(context, uleVar);
            } else if (i == 4) {
                view = new hjb(uleVar, context, true);
            } else if (i == 11) {
                view = new hjb(uleVar, context, false);
            } else if (i == 8) {
                View bm5Var = new bm5(context, uleVar);
                ane.h(yle.b5, uleVar, bm5Var);
                view = bm5Var;
            } else if (i == 5) {
                scb scbVar = new scb(context, null, 1, uleVar);
                scbVar.d.setText(fj6.M0(2131747703, null));
                scbVar.e.setText(fj6.M0(2131745336, null));
                scbVar.a.setTranslationY(nm.M(24.0f));
                view = scbVar;
            } else if (i == 6) {
                View fjeVar = new fje(context, uleVar);
                fjeVar.setBackgroundColor(-15921907);
                view = fjeVar;
            } else {
                if (i == 7) {
                    pieVar = new pie(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pieVar = new pie(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new zwa(context, uleVar) : new h82(context, (byte) 27);
                }
                view = pieVar;
            }
        }
        return new mg9(view);
    }
}
