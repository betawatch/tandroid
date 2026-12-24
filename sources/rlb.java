// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class rlb extends oa {
    public final Context d;
    public final k0c e;
    public final plb f;
    public bi9 h;
    public final /* synthetic */ vlb n;

    public rlb(vlb vlbVar, Context context, k0c k0cVar, plb plbVar, jg8 jg8Var) {
        this.n = vlbVar;
        this.d = context;
        this.e = k0cVar;
        this.f = plbVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // gi9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // gi9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((llb) arrayList.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        vlb vlbVar = this.n;
        bmb bmbVar = vlbVar.a0;
        ArrayList arrayList = vlbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        llb llbVar = (llb) arrayList.get(i);
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        int i5 = i + 1;
        llb llbVar2 = i5 < arrayList.size() ? (llb) arrayList.get(i5) : null;
        boolean z2 = llbVar2 != null && ((i3 = llbVar2.a) == i4 || (i3 == 9 && llbVar2.q == 1));
        if (i4 == 3) {
            amb ambVar = (amb) view;
            boolean z3 = llbVar.n;
            ambVar.d(z3, !z3);
            byte b = llbVar.i;
            float f = 1.0f;
            if (b > 0) {
                ambVar.e(b, llbVar.j, llbVar.g);
                ambVar.b(false, 1.0f);
            } else {
                TLRPC.User user = llbVar.g;
                if (user != null) {
                    ambVar.setUser(user);
                    if (llbVar.l && !llbVar.k) {
                        f = 0.5f;
                    }
                    ambVar.b(false, f);
                } else {
                    TLRPC.Chat chat = llbVar.h;
                    if (chat != null) {
                        int i6 = bmb.T1;
                        ambVar.a(bmbVar.F0(chat), chat);
                    }
                }
            }
            if (!llbVar.k && !llbVar.l) {
                z = false;
            }
            ambVar.c(z, false);
            ambVar.setDivider(z2);
            ambVar.setRedCheckbox(llbVar.m);
            ambVar.w = bmbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (llbVar.o > 0) {
                    bi9 bi9Var = this.h;
                    i2 = Math.max(((bi9Var == null || bi9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + vlbVar.U) - llbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = llbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new oi9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new oi9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                klb klbVar = (klb) view;
                CharSequence charSequence = llbVar.e;
                CharSequence charSequence2 = llbVar.f;
                klbVar.a.setText(charSequence);
                klbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                klb klbVar2 = (klb) view;
                klbVar2.a.setText(llbVar.e);
                klbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((teb) view).b.getImageReceiver().u0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                wxb wxbVar = (wxb) view;
                if (llbVar.e == null) {
                    wxbVar.setFixedSize(12);
                    wxbVar.setText(null);
                    return;
                } else {
                    wxbVar.setFixedSize(0);
                    wxbVar.setText(llbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = llbVar.c;
                if (b2 == 0) {
                    ((gxb) view).l(llbVar.e, bmbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((gxb) view).l(llbVar.e, bmbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((gxb) view).l(llbVar.e, bmbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = llbVar.d;
                if (bitmapDrawable != null) {
                    ((gxb) view).v(llbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((gxb) view).q(llbVar.e, llbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((jm5) view).setText(llbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = bmb.T1;
                int f2 = (int) pk7.u1(bmbVar.a).n4.W1.f();
                int[] a = tya.a(new int[]{0, 1, 10, 50, 100, xw7.d3, xw7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(bmbVar.x1, f2, 0);
                ila ilaVar = new ila((byte) 20);
                sya syaVar = new sya();
                syaVar.c = a;
                syaVar.d = (byte) 20;
                syaVar.e = ilaVar;
                ((tya) view).d(j, syaVar, new gr9(this, (byte) 22));
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View gxbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new ulb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            k0c k0cVar = this.e;
            if (i == 3) {
                view = new amb(context, k0cVar);
            } else if (i == 4) {
                view = new klb(k0cVar, context, true);
            } else if (i == 11) {
                view = new klb(k0cVar, context, false);
            } else if (i == 8) {
                View jm5Var = new jm5(context, k0cVar);
                r1c.h(p0c.b5, k0cVar, jm5Var);
                view = jm5Var;
            } else if (i == 5) {
                teb tebVar = new teb(context, null, 1, k0cVar);
                tebVar.d.setText(wi6.M0(2131747764, null));
                tebVar.e.setText(wi6.M0(2131745397, null));
                tebVar.a.setTranslationY(bm.M(24.0f));
                view = tebVar;
            } else if (i == 6) {
                View wxbVar = new wxb(context, k0cVar);
                wxbVar.setBackgroundColor(-15921907);
                view = wxbVar;
            } else {
                if (i == 7) {
                    gxbVar = new gxb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    gxbVar = new gxb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new tya(context, k0cVar) : new i82(context, (byte) 26);
                }
                view = gxbVar;
            }
        }
        return new lh9(view);
    }
}
