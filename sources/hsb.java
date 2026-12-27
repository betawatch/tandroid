// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hsb extends oa {
    public final Context d;
    public final bqd e;
    public final fsb f;
    public pn9 h;
    public final /* synthetic */ lsb n;

    public hsb(lsb lsbVar, Context context, bqd bqdVar, fsb fsbVar, tl8 tl8Var) {
        this.n = lsbVar;
        this.d = context;
        this.e = bqdVar;
        this.f = fsbVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return (i == 3 && this.n.d0.y1) || i == 7 || i == 9 || i == 10;
    }

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.n.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // un9
    public final int d(int i) {
        ArrayList arrayList = this.n.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((bsb) arrayList.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3;
        lsb lsbVar = this.n;
        qsb qsbVar = lsbVar.d0;
        ArrayList arrayList = lsbVar.P;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        bsb bsbVar = (bsb) arrayList.get(i);
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        boolean z = true;
        int i5 = i + 1;
        bsb bsbVar2 = i5 < arrayList.size() ? (bsb) arrayList.get(i5) : null;
        boolean z2 = bsbVar2 != null && ((i3 = bsbVar2.a) == i4 || (i3 == 9 && bsbVar2.q == 1));
        if (i4 == 3) {
            psb psbVar = (psb) view;
            boolean z3 = bsbVar.n;
            psbVar.d(z3, !z3);
            byte b = bsbVar.i;
            float f = 1.0f;
            if (b > 0) {
                psbVar.e(b, bsbVar.j, bsbVar.g);
                psbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = bsbVar.g;
                if (user != null) {
                    psbVar.setUser(user);
                    if (bsbVar.l && !bsbVar.k) {
                        f = 0.5f;
                    }
                    psbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = bsbVar.h;
                    if (chat != null) {
                        int i6 = qsb.W1;
                        psbVar.a(qsbVar.F0(chat), chat);
                    }
                }
            }
            if (!bsbVar.k && !bsbVar.l) {
                z = false;
            }
            psbVar.c(z, false);
            psbVar.setDivider(z2);
            psbVar.setRedCheckbox(bsbVar.m);
            psbVar.w = qsbVar.y1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new co9(-1, an.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (bsbVar.o > 0) {
                    pn9 pn9Var = this.h;
                    i2 = Math.max(((pn9Var == null || pn9Var.getMeasuredHeight() <= 0) ? an.q.y : this.h.getMeasuredHeight() + lsbVar.a0) - bsbVar.o, an.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = bsbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (an.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new co9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new co9(-1, Math.min(an.M(150.0f), this.f.O)));
                return;
            }
            if (i4 == 4) {
                asb asbVar = (asb) view;
                CharSequence charSequence = bsbVar.e;
                CharSequence charSequence2 = bsbVar.f;
                asbVar.a.setText(charSequence);
                asbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                asb asbVar2 = (asb) view;
                asbVar2.a.setText(bsbVar.e);
                asbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((ilb) view).b.getImageReceiver().v0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                ond ondVar = (ond) view;
                if (bsbVar.e == null) {
                    ondVar.setFixedSize(12);
                    ondVar.setText(null);
                    return;
                } else {
                    ondVar.setFixedSize(0);
                    ondVar.setText(bsbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = bsbVar.c;
                if (b2 == 0) {
                    ((ymd) view).l(bsbVar.e, qsbVar.v1, z2);
                    return;
                } else if (b2 == 1) {
                    ((ymd) view).l(bsbVar.e, qsbVar.w1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((ymd) view).l(bsbVar.e, qsbVar.u1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = bsbVar.d;
                if (bitmapDrawable != null) {
                    ((ymd) view).v(bsbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((ymd) view).q(bsbVar.e, bsbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((mr5) view).setText(bsbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = qsb.W1;
                int f2 = (int) wp7.w1(qsbVar.a).r4.X1.f();
                int[] a = h5b.a(new int[]{0, 1, 10, 50, 100, q28.d3, q28.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(qsbVar.A1, f2, 0);
                pfa pfaVar = new pfa((byte) 25);
                g5b g5bVar = new g5b();
                g5bVar.c = a;
                g5bVar.d = (byte) 20;
                g5bVar.e = pfaVar;
                ((h5b) view).d(j, g5bVar, new sw9(this, (byte) 21));
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ymdVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new ksb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            bqd bqdVar = this.e;
            if (i == 3) {
                view = new psb(context, bqdVar);
            } else if (i == 4) {
                view = new asb(bqdVar, context, true);
            } else if (i == 11) {
                view = new asb(bqdVar, context, false);
            } else if (i == 8) {
                View mr5Var = new mr5(context, bqdVar);
                hrd.h(fqd.b5, bqdVar, mr5Var);
                view = mr5Var;
            } else if (i == 5) {
                ilb ilbVar = new ilb(context, null, 1, bqdVar);
                ilbVar.d.setText(oo6.M0(2131747736, null));
                ilbVar.e.setText(oo6.M0(2131745369, null));
                ilbVar.a.setTranslationY(an.M(24.0f));
                view = ilbVar;
            } else if (i == 6) {
                View ondVar = new ond(context, bqdVar);
                ondVar.setBackgroundColor(-15921907);
                view = ondVar;
            } else {
                if (i == 7) {
                    ymdVar = new ymd(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    ymdVar = new ymd(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new h5b(context, bqdVar) : new fa2(context, (byte) 26);
                }
                view = ymdVar;
            }
        }
        return new zm9(view);
    }
}
