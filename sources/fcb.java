// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fcb extends ka {
    public final Context d;
    public final kqb e;
    public final dcb f;
    public l99 h;
    public final /* synthetic */ jcb n;

    public fcb(jcb jcbVar, Context context, kqb kqbVar, dcb dcbVar, z78 z78Var) {
        this.n = jcbVar;
        this.d = context;
        this.e = kqbVar;
        this.f = dcbVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return (i == 3 && this.n.a0.z1) || i == 7 || i == 9 || i == 10;
    }

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // r99
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((zbb) arrayList.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        jcb jcbVar = this.n;
        ocb ocbVar = jcbVar.a0;
        ArrayList arrayList = jcbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        zbb zbbVar = (zbb) arrayList.get(i);
        int i4 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        int i5 = i + 1;
        zbb zbbVar2 = i5 < arrayList.size() ? (zbb) arrayList.get(i5) : null;
        boolean z2 = zbbVar2 != null && ((i3 = zbbVar2.a) == i4 || (i3 == 9 && zbbVar2.q == 1));
        if (i4 == 3) {
            ncb ncbVar = (ncb) view;
            boolean z3 = zbbVar.n;
            ncbVar.d(z3, !z3);
            byte b = zbbVar.i;
            float f = 1.0f;
            if (b > 0) {
                ncbVar.e(b, zbbVar.j, zbbVar.g);
                ncbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = zbbVar.g;
                if (user != null) {
                    ncbVar.setUser(user);
                    if (zbbVar.l && !zbbVar.k) {
                        f = 0.5f;
                    }
                    ncbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = zbbVar.h;
                    if (chat != null) {
                        int i6 = ocb.X1;
                        ncbVar.a(ocbVar.K0(chat), chat);
                    }
                }
            }
            if (!zbbVar.k && !zbbVar.l) {
                z = false;
            }
            ncbVar.c(z, false);
            ncbVar.setDivider(z2);
            ncbVar.setRedCheckbox(zbbVar.m);
            ncbVar.w = ocbVar.z1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new z99(-1, gl.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (zbbVar.o > 0) {
                    l99 l99Var = this.h;
                    i2 = Math.max(((l99Var == null || l99Var.getMeasuredHeight() <= 0) ? gl.q.y : this.h.getMeasuredHeight() + jcbVar.U) - zbbVar.o, gl.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = zbbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (gl.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new z99(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new z99(-1, Math.min(gl.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                ybb ybbVar = (ybb) view;
                CharSequence charSequence = zbbVar.e;
                CharSequence charSequence2 = zbbVar.f;
                ybbVar.a.setText(charSequence);
                ybbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ybb ybbVar2 = (ybb) view;
                ybbVar2.a.setText(zbbVar.e);
                ybbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((o5b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                xnb xnbVar = (xnb) view;
                if (zbbVar.e == null) {
                    xnbVar.setFixedSize(12);
                    xnbVar.setText(null);
                    return;
                } else {
                    xnbVar.setFixedSize(0);
                    xnbVar.setText(zbbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = zbbVar.c;
                if (b2 == 0) {
                    ((hnb) view).l(zbbVar.e, ocbVar.w1, z2);
                    return;
                } else if (b2 == 1) {
                    ((hnb) view).l(zbbVar.e, ocbVar.x1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((hnb) view).l(zbbVar.e, ocbVar.v1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = zbbVar.d;
                if (bitmapDrawable != null) {
                    ((hnb) view).v(zbbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((hnb) view).q(zbbVar.e, zbbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((kg5) view).setText(zbbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = ocb.X1;
                int f2 = (int) ce7.s1(ocbVar.a).l4.P1.f();
                int[] a = opa.a(new int[]{0, 1, 10, 50, 100, ep7.d3, ep7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(ocbVar.B1, f2, 0);
                p0b p0bVar = new p0b((byte) 3);
                npa npaVar = new npa();
                npaVar.c = a;
                npaVar.d = (byte) 20;
                npaVar.e = p0bVar;
                ((opa) view).d(j, npaVar, new ak9(this, (byte) 17));
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View hnbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new icb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            kqb kqbVar = this.e;
            if (i == 3) {
                view = new ncb(context, kqbVar);
            } else if (i == 4) {
                view = new ybb(kqbVar, context, true);
            } else if (i == 11) {
                view = new ybb(kqbVar, context, false);
            } else if (i == 8) {
                View kg5Var = new kg5(context, kqbVar);
                nrb.h(pqb.h5, kqbVar, kg5Var);
                view = kg5Var;
            } else if (i == 5) {
                o5b o5bVar = new o5b(context, null, 1, kqbVar);
                o5bVar.d.setText(sc6.M0(2131747890, null));
                o5bVar.e.setText(sc6.M0(2131745527, null));
                o5bVar.a.setTranslationY(gl.M(24.0f));
                view = o5bVar;
            } else if (i == 6) {
                View xnbVar = new xnb(context, kqbVar);
                xnbVar.setBackgroundColor(-15921907);
                view = xnbVar;
            } else {
                if (i == 7) {
                    hnbVar = new hnb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    hnbVar = new hnb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new opa(context, kqbVar) : new z62(context, (byte) 26);
                }
                view = hnbVar;
            }
        }
        return new v89(view);
    }
}
