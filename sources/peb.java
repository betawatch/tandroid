// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class peb extends ka {
    public final Context d;
    public final atb e;
    public final neb f;
    public ub9 h;
    public final /* synthetic */ ueb n;

    public peb(ueb uebVar, Context context, atb atbVar, neb nebVar, ka8 ka8Var) {
        this.n = uebVar;
        this.d = context;
        this.e = atbVar;
        this.f = nebVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // cc9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((jeb) arrayList.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        ueb uebVar = this.n;
        zeb zebVar = uebVar.a0;
        ArrayList arrayList = uebVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        jeb jebVar = (jeb) arrayList.get(i);
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        int i5 = i + 1;
        jeb jebVar2 = i5 < arrayList.size() ? (jeb) arrayList.get(i5) : null;
        boolean z2 = jebVar2 != null && ((i3 = jebVar2.a) == i4 || (i3 == 9 && jebVar2.q == 1));
        if (i4 == 3) {
            yeb yebVar = (yeb) view;
            boolean z3 = jebVar.n;
            yebVar.d(z3, !z3);
            byte b = jebVar.i;
            float f = 1.0f;
            if (b > 0) {
                yebVar.e(b, jebVar.j, jebVar.g);
                yebVar.b(false, 1.0f);
            } else {
                TLRPC.User user = jebVar.g;
                if (user != null) {
                    yebVar.setUser(user);
                    if (jebVar.l && !jebVar.k) {
                        f = 0.5f;
                    }
                    yebVar.b(false, f);
                } else {
                    TLRPC.Chat chat = jebVar.h;
                    if (chat != null) {
                        int i6 = zeb.T1;
                        yebVar.a(zebVar.E0(chat), chat);
                    }
                }
            }
            if (!jebVar.k && !jebVar.l) {
                z = false;
            }
            yebVar.c(z, false);
            yebVar.setDivider(z2);
            yebVar.setRedCheckbox(jebVar.m);
            yebVar.w = zebVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (jebVar.o > 0) {
                    ub9 ub9Var = this.h;
                    i2 = Math.max(((ub9Var == null || ub9Var.getMeasuredHeight() <= 0) ? gl.q.y : this.h.getMeasuredHeight() + uebVar.U) - jebVar.o, gl.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = jebVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (gl.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new lc9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new lc9(-1, Math.min(gl.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                ieb iebVar = (ieb) view;
                CharSequence charSequence = jebVar.e;
                CharSequence charSequence2 = jebVar.f;
                iebVar.a.setText(charSequence);
                iebVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ieb iebVar2 = (ieb) view;
                iebVar2.a.setText(jebVar.e);
                iebVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((a8b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                nqb nqbVar = (nqb) view;
                if (jebVar.e == null) {
                    nqbVar.setFixedSize(12);
                    nqbVar.setText(null);
                    return;
                } else {
                    nqbVar.setFixedSize(0);
                    nqbVar.setText(jebVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = jebVar.c;
                if (b2 == 0) {
                    ((xpb) view).l(jebVar.e, zebVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((xpb) view).l(jebVar.e, zebVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((xpb) view).l(jebVar.e, zebVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = jebVar.d;
                if (bitmapDrawable != null) {
                    ((xpb) view).v(jebVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((xpb) view).q(jebVar.e, jebVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((li5) view).setText(jebVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = zeb.T1;
                int f2 = (int) fg7.s1(zebVar.a).l4.Q1.f();
                int[] a = bsa.a(new int[]{0, 1, 10, 50, 100, or7.d3, or7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(zebVar.x1, f2, 0);
                wka wkaVar = new wka((byte) 14);
                asa asaVar = new asa();
                asaVar.c = a;
                asaVar.d = (byte) 20;
                asaVar.e = wkaVar;
                ((bsa) view).d(j, asaVar, new lm9(this, (byte) 17));
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View xpbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new teb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            atb atbVar = this.e;
            if (i == 3) {
                view = new yeb(context, atbVar);
            } else if (i == 4) {
                view = new ieb(atbVar, context, true);
            } else if (i == 11) {
                view = new ieb(atbVar, context, false);
            } else if (i == 8) {
                View li5Var = new li5(context, atbVar);
                cub.h(etb.h5, atbVar, li5Var);
                view = li5Var;
            } else if (i == 5) {
                a8b a8bVar = new a8b(context, null, 1, atbVar);
                a8bVar.d.setText(ue6.M0(2131747885, null));
                a8bVar.e.setText(ue6.M0(2131745522, null));
                a8bVar.a.setTranslationY(gl.M(24.0f));
                view = a8bVar;
            } else if (i == 6) {
                View nqbVar = new nqb(context, atbVar);
                nqbVar.setBackgroundColor(-15921907);
                view = nqbVar;
            } else {
                if (i == 7) {
                    xpbVar = new xpb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    xpbVar = new xpb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new bsa(context, atbVar) : new u72(context, (byte) 26);
                }
                view = xpbVar;
            }
        }
        return new eb9(view);
    }
}
