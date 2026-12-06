// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class fhb extends na {
    public final Context d;
    public final nvb e;
    public final dhb f;
    public ce9 h;
    public final /* synthetic */ jhb n;

    public fhb(jhb jhbVar, Context context, nvb nvbVar, dhb dhbVar, rc8 rc8Var) {
        this.n = jhbVar;
        this.d = context;
        this.e = nvbVar;
        this.f = dhbVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // ie9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // ie9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((zgb) arrayList.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        jhb jhbVar = this.n;
        ohb ohbVar = jhbVar.a0;
        ArrayList arrayList = jhbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        zgb zgbVar = (zgb) arrayList.get(i);
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        int i5 = i + 1;
        zgb zgbVar2 = i5 < arrayList.size() ? (zgb) arrayList.get(i5) : null;
        boolean z2 = zgbVar2 != null && ((i3 = zgbVar2.a) == i4 || (i3 == 9 && zgbVar2.q == 1));
        if (i4 == 3) {
            nhb nhbVar = (nhb) view;
            boolean z3 = zgbVar.n;
            nhbVar.d(z3, !z3);
            byte b = zgbVar.i;
            float f = 1.0f;
            if (b > 0) {
                nhbVar.e(b, zgbVar.j, zgbVar.g);
                nhbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = zgbVar.g;
                if (user != null) {
                    nhbVar.setUser(user);
                    if (zgbVar.l && !zgbVar.k) {
                        f = 0.5f;
                    }
                    nhbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = zgbVar.h;
                    if (chat != null) {
                        int i6 = ohb.T1;
                        nhbVar.a(ohbVar.E0(chat), chat);
                    }
                }
            }
            if (!zgbVar.k && !zgbVar.l) {
                z = false;
            }
            nhbVar.c(z, false);
            nhbVar.setDivider(z2);
            nhbVar.setRedCheckbox(zgbVar.m);
            nhbVar.w = ohbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (zgbVar.o > 0) {
                    ce9 ce9Var = this.h;
                    i2 = Math.max(((ce9Var == null || ce9Var.getMeasuredHeight() <= 0) ? ul.q.y : this.h.getMeasuredHeight() + jhbVar.U) - zgbVar.o, ul.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = zgbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (ul.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new qe9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new qe9(-1, Math.min(ul.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                ygb ygbVar = (ygb) view;
                CharSequence charSequence = zgbVar.e;
                CharSequence charSequence2 = zgbVar.f;
                ygbVar.a.setText(charSequence);
                ygbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ygb ygbVar2 = (ygb) view;
                ygbVar2.a.setText(zgbVar.e);
                ygbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((pab) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                atb atbVar = (atb) view;
                if (zgbVar.e == null) {
                    atbVar.setFixedSize(12);
                    atbVar.setText(null);
                    return;
                } else {
                    atbVar.setFixedSize(0);
                    atbVar.setText(zgbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = zgbVar.c;
                if (b2 == 0) {
                    ((ksb) view).l(zgbVar.e, ohbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((ksb) view).l(zgbVar.e, ohbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((ksb) view).l(zgbVar.e, ohbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = zgbVar.d;
                if (bitmapDrawable != null) {
                    ((ksb) view).v(zgbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((ksb) view).q(zgbVar.e, zgbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((vj5) view).setText(zgbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = ohb.T1;
                int f2 = (int) qh7.s1(ohbVar.a).n4.S1.f();
                int[] a = pua.a(new int[]{0, 1, 10, 50, 100, yt7.d3, yt7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(ohbVar.x1, f2, 0);
                dma dmaVar = new dma((byte) 17);
                oua ouaVar = new oua();
                ouaVar.c = a;
                ouaVar.d = (byte) 20;
                ouaVar.e = dmaVar;
                ((pua) view).d(j, ouaVar, new ax9(this, (byte) 16));
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new ihb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            nvb nvbVar = this.e;
            if (i == 3) {
                view = new nhb(context, nvbVar);
            } else if (i == 4) {
                view = new ygb(nvbVar, context, true);
            } else if (i == 11) {
                view = new ygb(nvbVar, context, false);
            } else if (i == 8) {
                View vj5Var = new vj5(context, nvbVar);
                qwb.h(svb.h5, nvbVar, vj5Var);
                view = vj5Var;
            } else if (i == 5) {
                pab pabVar = new pab(context, null, 1, nvbVar);
                pabVar.d.setText(fg6.M0(2131747846, null));
                pabVar.e.setText(fg6.M0(2131745480, null));
                pabVar.a.setTranslationY(ul.M(24.0f));
                view = pabVar;
            } else if (i == 6) {
                View atbVar = new atb(context, nvbVar);
                atbVar.setBackgroundColor(-15921907);
                view = atbVar;
            } else {
                if (i == 7) {
                    ksbVar = new ksb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    ksbVar = new ksb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new pua(context, nvbVar) : new m82(context, (byte) 26);
                }
                view = ksbVar;
            }
        }
        return new md9(view);
    }
}
