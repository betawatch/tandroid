// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ifb extends la {
    public final Context d;
    public final stb e;
    public final gfb f;
    public mc9 h;
    public final /* synthetic */ nfb n;

    public ifb(nfb nfbVar, Context context, stb stbVar, gfb gfbVar, ab8 ab8Var) {
        this.n = nfbVar;
        this.d = context;
        this.e = stbVar;
        this.f = gfbVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // sc9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((cfb) arrayList.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        nfb nfbVar = this.n;
        sfb sfbVar = nfbVar.a0;
        ArrayList arrayList = nfbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        cfb cfbVar = (cfb) arrayList.get(i);
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        int i5 = i + 1;
        cfb cfbVar2 = i5 < arrayList.size() ? (cfb) arrayList.get(i5) : null;
        boolean z2 = cfbVar2 != null && ((i3 = cfbVar2.a) == i4 || (i3 == 9 && cfbVar2.q == 1));
        if (i4 == 3) {
            rfb rfbVar = (rfb) view;
            boolean z3 = cfbVar.n;
            rfbVar.d(z3, !z3);
            byte b = cfbVar.i;
            float f = 1.0f;
            if (b > 0) {
                rfbVar.e(b, cfbVar.j, cfbVar.g);
                rfbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = cfbVar.g;
                if (user != null) {
                    rfbVar.setUser(user);
                    if (cfbVar.l && !cfbVar.k) {
                        f = 0.5f;
                    }
                    rfbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = cfbVar.h;
                    if (chat != null) {
                        int i6 = sfb.T1;
                        rfbVar.a(sfbVar.E0(chat), chat);
                    }
                }
            }
            if (!cfbVar.k && !cfbVar.l) {
                z = false;
            }
            rfbVar.c(z, false);
            rfbVar.setDivider(z2);
            rfbVar.setRedCheckbox(cfbVar.m);
            rfbVar.w = sfbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new bd9(-1, ol.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (cfbVar.o > 0) {
                    mc9 mc9Var = this.h;
                    i2 = Math.max(((mc9Var == null || mc9Var.getMeasuredHeight() <= 0) ? ol.q.y : this.h.getMeasuredHeight() + nfbVar.U) - cfbVar.o, ol.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = cfbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (ol.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new bd9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new bd9(-1, Math.min(ol.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                bfb bfbVar = (bfb) view;
                CharSequence charSequence = cfbVar.e;
                CharSequence charSequence2 = cfbVar.f;
                bfbVar.a.setText(charSequence);
                bfbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                bfb bfbVar2 = (bfb) view;
                bfbVar2.a.setText(cfbVar.e);
                bfbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((t8b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                grb grbVar = (grb) view;
                if (cfbVar.e == null) {
                    grbVar.setFixedSize(12);
                    grbVar.setText(null);
                    return;
                } else {
                    grbVar.setFixedSize(0);
                    grbVar.setText(cfbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = cfbVar.c;
                if (b2 == 0) {
                    ((qqb) view).l(cfbVar.e, sfbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((qqb) view).l(cfbVar.e, sfbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((qqb) view).l(cfbVar.e, sfbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = cfbVar.d;
                if (bitmapDrawable != null) {
                    ((qqb) view).v(cfbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((qqb) view).q(cfbVar.e, cfbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((gj5) view).setText(cfbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = sfb.T1;
                int f2 = (int) zg7.s1(sfbVar.a).l4.Q1.f();
                int[] a = usa.a(new int[]{0, 1, 10, 50, 100, es7.d3, es7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(sfbVar.x1, f2, 0);
                cqa cqaVar = new cqa((byte) 13);
                tsa tsaVar = new tsa();
                tsaVar.c = a;
                tsaVar.d = (byte) 20;
                tsaVar.e = cqaVar;
                ((usa) view).d(j, tsaVar, new bn9(this, (byte) 17));
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View qqbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new mfb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            stb stbVar = this.e;
            if (i == 3) {
                view = new rfb(context, stbVar);
            } else if (i == 4) {
                view = new bfb(stbVar, context, true);
            } else if (i == 11) {
                view = new bfb(stbVar, context, false);
            } else if (i == 8) {
                View gj5Var = new gj5(context, stbVar);
                vub.h(xtb.h5, stbVar, gj5Var);
                view = gj5Var;
            } else if (i == 5) {
                t8b t8bVar = new t8b(context, null, 1, stbVar);
                t8bVar.d.setText(pf6.M0(2131747885, null));
                t8bVar.e.setText(pf6.M0(2131745522, null));
                t8bVar.a.setTranslationY(ol.M(24.0f));
                view = t8bVar;
            } else if (i == 6) {
                View grbVar = new grb(context, stbVar);
                grbVar.setBackgroundColor(-15921907);
                view = grbVar;
            } else {
                if (i == 7) {
                    qqbVar = new qqb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    qqbVar = new qqb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new usa(context, stbVar) : new h82(context, (byte) 26);
                }
                view = qqbVar;
            }
        }
        return new wb9(view);
    }
}
