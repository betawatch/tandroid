// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rjb extends oa {
    public final Context d;
    public final ayb e;
    public final pjb f;
    public eg9 h;
    public final /* synthetic */ vjb n;

    public rjb(vjb vjbVar, Context context, ayb aybVar, pjb pjbVar, te8 te8Var) {
        this.n = vjbVar;
        this.d = context;
        this.e = aybVar;
        this.f = pjbVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // jg9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // jg9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((ljb) arrayList.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        vjb vjbVar = this.n;
        bkb bkbVar = vjbVar.a0;
        ArrayList arrayList = vjbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ljb ljbVar = (ljb) arrayList.get(i);
        int i4 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = true;
        int i5 = i + 1;
        ljb ljbVar2 = i5 < arrayList.size() ? (ljb) arrayList.get(i5) : null;
        boolean z2 = ljbVar2 != null && ((i3 = ljbVar2.a) == i4 || (i3 == 9 && ljbVar2.q == 1));
        if (i4 == 3) {
            akb akbVar = (akb) view;
            boolean z3 = ljbVar.n;
            akbVar.d(z3, !z3);
            byte b = ljbVar.i;
            float f = 1.0f;
            if (b > 0) {
                akbVar.e(b, ljbVar.j, ljbVar.g);
                akbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = ljbVar.g;
                if (user != null) {
                    akbVar.setUser(user);
                    if (ljbVar.l && !ljbVar.k) {
                        f = 0.5f;
                    }
                    akbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = ljbVar.h;
                    if (chat != null) {
                        int i6 = bkb.T1;
                        akbVar.a(bkbVar.E0(chat), chat);
                    }
                }
            }
            if (!ljbVar.k && !ljbVar.l) {
                z = false;
            }
            akbVar.c(z, false);
            akbVar.setDivider(z2);
            akbVar.setRedCheckbox(ljbVar.m);
            akbVar.w = bkbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (ljbVar.o > 0) {
                    eg9 eg9Var = this.h;
                    i2 = Math.max(((eg9Var == null || eg9Var.getMeasuredHeight() <= 0) ? bm.q.y : this.h.getMeasuredHeight() + vjbVar.U) - ljbVar.o, bm.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = ljbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (bm.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new rg9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new rg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                kjb kjbVar = (kjb) view;
                CharSequence charSequence = ljbVar.e;
                CharSequence charSequence2 = ljbVar.f;
                kjbVar.a.setText(charSequence);
                kjbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                kjb kjbVar2 = (kjb) view;
                kjbVar2.a.setText(ljbVar.e);
                kjbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((xcb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                ovb ovbVar = (ovb) view;
                if (ljbVar.e == null) {
                    ovbVar.setFixedSize(12);
                    ovbVar.setText(null);
                    return;
                } else {
                    ovbVar.setFixedSize(0);
                    ovbVar.setText(ljbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = ljbVar.c;
                if (b2 == 0) {
                    ((yub) view).l(ljbVar.e, bkbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((yub) view).l(ljbVar.e, bkbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((yub) view).l(ljbVar.e, bkbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = ljbVar.d;
                if (bitmapDrawable != null) {
                    ((yub) view).v(ljbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((yub) view).q(ljbVar.e, ljbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((wl5) view).setText(ljbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = bkb.T1;
                int f2 = (int) mj7.s1(bkbVar.a).n4.Q1.f();
                int[] a = swa.a(new int[]{0, 1, 10, 50, 100, sv7.d3, sv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(bkbVar.x1, f2, 0);
                kja kjaVar = new kja((byte) 20);
                rwa rwaVar = new rwa();
                rwaVar.c = a;
                rwaVar.d = (byte) 20;
                rwaVar.e = kjaVar;
                ((swa) view).d(j, rwaVar, new ip9(this, (byte) 19));
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View yubVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new ujb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            ayb aybVar = this.e;
            if (i == 3) {
                view = new akb(context, aybVar);
            } else if (i == 4) {
                view = new kjb(aybVar, context, true);
            } else if (i == 11) {
                view = new kjb(aybVar, context, false);
            } else if (i == 8) {
                View wl5Var = new wl5(context, aybVar);
                gzb.h(eyb.b5, aybVar, wl5Var);
                view = wl5Var;
            } else if (i == 5) {
                xcb xcbVar = new xcb(context, null, 1, aybVar);
                xcbVar.d.setText(ii6.M0(2131747813, null));
                xcbVar.e.setText(ii6.M0(2131745447, null));
                xcbVar.a.setTranslationY(bm.M(24.0f));
                view = xcbVar;
            } else if (i == 6) {
                View ovbVar = new ovb(context, aybVar);
                ovbVar.setBackgroundColor(-15921907);
                view = ovbVar;
            } else {
                if (i == 7) {
                    yubVar = new yub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    yubVar = new yub(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new swa(context, aybVar) : new n82(context, (byte) 26);
                }
                view = yubVar;
            }
        }
        return new of9(view);
    }
}
