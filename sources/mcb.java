// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mcb extends la {
    public final Context d;
    public final wqb e;
    public final kcb f;
    public u99 h;
    public final /* synthetic */ rcb n;

    public mcb(rcb rcbVar, Context context, wqb wqbVar, kcb kcbVar, k88 k88Var) {
        this.n = rcbVar;
        this.d = context;
        this.e = wqbVar;
        this.f = kcbVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return (i == 3 && this.n.a0.z1) || i == 7 || i == 9 || i == 10;
    }

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // aa9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((gcb) arrayList.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        rcb rcbVar = this.n;
        wcb wcbVar = rcbVar.a0;
        ArrayList arrayList = rcbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        gcb gcbVar = (gcb) arrayList.get(i);
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        int i5 = i + 1;
        gcb gcbVar2 = i5 < arrayList.size() ? (gcb) arrayList.get(i5) : null;
        boolean z2 = gcbVar2 != null && ((i3 = gcbVar2.a) == i4 || (i3 == 9 && gcbVar2.q == 1));
        if (i4 == 3) {
            vcb vcbVar = (vcb) view;
            boolean z3 = gcbVar.n;
            vcbVar.d(z3, !z3);
            byte b = gcbVar.i;
            float f = 1.0f;
            if (b > 0) {
                vcbVar.e(b, gcbVar.j, gcbVar.g);
                vcbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = gcbVar.g;
                if (user != null) {
                    vcbVar.setUser(user);
                    if (gcbVar.l && !gcbVar.k) {
                        f = 0.5f;
                    }
                    vcbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = gcbVar.h;
                    if (chat != null) {
                        int i6 = wcb.X1;
                        vcbVar.a(wcbVar.K0(chat), chat);
                    }
                }
            }
            if (!gcbVar.k && !gcbVar.l) {
                z = false;
            }
            vcbVar.c(z, false);
            vcbVar.setDivider(z2);
            vcbVar.setRedCheckbox(gcbVar.m);
            vcbVar.w = wcbVar.z1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new ja9(-1, hm.L(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (gcbVar.o > 0) {
                    u99 u99Var = this.h;
                    i2 = Math.max(((u99Var == null || u99Var.getMeasuredHeight() <= 0) ? hm.q.y : this.h.getMeasuredHeight() + rcbVar.U) - gcbVar.o, hm.L(120.0f));
                    view.setTag(33);
                } else {
                    i2 = gcbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (hm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new ja9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new ja9(-1, Math.min(hm.L(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                fcb fcbVar = (fcb) view;
                CharSequence charSequence = gcbVar.e;
                CharSequence charSequence2 = gcbVar.f;
                fcbVar.a.setText(charSequence);
                fcbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                fcb fcbVar2 = (fcb) view;
                fcbVar2.a.setText(gcbVar.e);
                fcbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((v5b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                job jobVar = (job) view;
                if (gcbVar.e == null) {
                    jobVar.setFixedSize(12);
                    jobVar.setText(null);
                    return;
                } else {
                    jobVar.setFixedSize(0);
                    jobVar.setText(gcbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = gcbVar.c;
                if (b2 == 0) {
                    ((tnb) view).l(gcbVar.e, wcbVar.w1, z2);
                    return;
                } else if (b2 == 1) {
                    ((tnb) view).l(gcbVar.e, wcbVar.x1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((tnb) view).l(gcbVar.e, wcbVar.v1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = gcbVar.d;
                if (bitmapDrawable != null) {
                    ((tnb) view).v(gcbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((tnb) view).q(gcbVar.e, gcbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((fh5) view).setText(gcbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = wcb.X1;
                int f2 = (int) ye7.t1(wcbVar.a).m4.P1.f();
                int[] a = xpa.a(new int[]{0, 1, 10, 50, 100, op7.d3, op7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(wcbVar.B1, f2, 0);
                vpa vpaVar = new vpa((byte) 9);
                wpa wpaVar = new wpa();
                wpaVar.c = a;
                wpaVar.d = (byte) 20;
                wpaVar.e = vpaVar;
                ((xpa) view).d(j, wpaVar, new kk9(this, (byte) 17));
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View tnbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new qcb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            wqb wqbVar = this.e;
            if (i == 3) {
                view = new vcb(context, wqbVar);
            } else if (i == 4) {
                view = new fcb(wqbVar, context, true);
            } else if (i == 11) {
                view = new fcb(wqbVar, context, false);
            } else if (i == 8) {
                View fh5Var = new fh5(context, wqbVar);
                asb.h(brb.h5, wqbVar, fh5Var);
                view = fh5Var;
            } else if (i == 5) {
                v5b v5bVar = new v5b(context, null, 1, wqbVar);
                v5bVar.d.setText(nd6.M0(2131747866, null));
                v5bVar.e.setText(nd6.M0(2131745503, null));
                v5bVar.a.setTranslationY(hm.L(24.0f));
                view = v5bVar;
            } else if (i == 6) {
                View jobVar = new job(context, wqbVar);
                jobVar.setBackgroundColor(-15921907);
                view = jobVar;
            } else {
                if (i == 7) {
                    tnbVar = new tnb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    tnbVar = new tnb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new xpa(context, wqbVar) : new w72(context, (byte) 26);
                }
                view = tnbVar;
            }
        }
        return new e99(view);
    }
}
