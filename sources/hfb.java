// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hfb extends la {
    public final Context d;
    public final rtb e;
    public final ffb f;
    public lc9 h;
    public final /* synthetic */ mfb n;

    public hfb(mfb mfbVar, Context context, rtb rtbVar, ffb ffbVar, za8 za8Var) {
        this.n = mfbVar;
        this.d = context;
        this.e = rtbVar;
        this.f = ffbVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // rc9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((bfb) arrayList.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        mfb mfbVar = this.n;
        rfb rfbVar = mfbVar.a0;
        ArrayList arrayList = mfbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        bfb bfbVar = (bfb) arrayList.get(i);
        int i4 = od9Var.f;
        View view = od9Var.a;
        boolean z = true;
        int i5 = i + 1;
        bfb bfbVar2 = i5 < arrayList.size() ? (bfb) arrayList.get(i5) : null;
        boolean z2 = bfbVar2 != null && ((i3 = bfbVar2.a) == i4 || (i3 == 9 && bfbVar2.q == 1));
        if (i4 == 3) {
            qfb qfbVar = (qfb) view;
            boolean z3 = bfbVar.n;
            qfbVar.d(z3, !z3);
            byte b = bfbVar.i;
            float f = 1.0f;
            if (b > 0) {
                qfbVar.e(b, bfbVar.j, bfbVar.g);
                qfbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = bfbVar.g;
                if (user != null) {
                    qfbVar.setUser(user);
                    if (bfbVar.l && !bfbVar.k) {
                        f = 0.5f;
                    }
                    qfbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = bfbVar.h;
                    if (chat != null) {
                        int i6 = rfb.T1;
                        qfbVar.a(rfbVar.E0(chat), chat);
                    }
                }
            }
            if (!bfbVar.k && !bfbVar.l) {
                z = false;
            }
            qfbVar.c(z, false);
            qfbVar.setDivider(z2);
            qfbVar.setRedCheckbox(bfbVar.m);
            qfbVar.w = rfbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (bfbVar.o > 0) {
                    lc9 lc9Var = this.h;
                    i2 = Math.max(((lc9Var == null || lc9Var.getMeasuredHeight() <= 0) ? ol.q.y : this.h.getMeasuredHeight() + mfbVar.U) - bfbVar.o, ol.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = bfbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (ol.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new ad9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new ad9(-1, Math.min(ol.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                afb afbVar = (afb) view;
                CharSequence charSequence = bfbVar.e;
                CharSequence charSequence2 = bfbVar.f;
                afbVar.a.setText(charSequence);
                afbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                afb afbVar2 = (afb) view;
                afbVar2.a.setText(bfbVar.e);
                afbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((s8b) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                frb frbVar = (frb) view;
                if (bfbVar.e == null) {
                    frbVar.setFixedSize(12);
                    frbVar.setText(null);
                    return;
                } else {
                    frbVar.setFixedSize(0);
                    frbVar.setText(bfbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = bfbVar.c;
                if (b2 == 0) {
                    ((pqb) view).l(bfbVar.e, rfbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((pqb) view).l(bfbVar.e, rfbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((pqb) view).l(bfbVar.e, rfbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = bfbVar.d;
                if (bitmapDrawable != null) {
                    ((pqb) view).v(bfbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((pqb) view).q(bfbVar.e, bfbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((fj5) view).setText(bfbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = rfb.T1;
                int f2 = (int) yg7.s1(rfbVar.a).l4.R1.f();
                int[] a = tsa.a(new int[]{0, 1, 10, 50, 100, ds7.d3, ds7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(rfbVar.x1, f2, 0);
                bqa bqaVar = new bqa((byte) 13);
                ssa ssaVar = new ssa();
                ssaVar.c = a;
                ssaVar.d = (byte) 20;
                ssaVar.e = bqaVar;
                ((tsa) view).d(j, ssaVar, new an9(this, (byte) 17));
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View pqbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new lfb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            rtb rtbVar = this.e;
            if (i == 3) {
                view = new qfb(context, rtbVar);
            } else if (i == 4) {
                view = new afb(rtbVar, context, true);
            } else if (i == 11) {
                view = new afb(rtbVar, context, false);
            } else if (i == 8) {
                View fj5Var = new fj5(context, rtbVar);
                uub.h(wtb.h5, rtbVar, fj5Var);
                view = fj5Var;
            } else if (i == 5) {
                s8b s8bVar = new s8b(context, null, 1, rtbVar);
                s8bVar.d.setText(of6.M0(2131747885, null));
                s8bVar.e.setText(of6.M0(2131745522, null));
                s8bVar.a.setTranslationY(ol.M(24.0f));
                view = s8bVar;
            } else if (i == 6) {
                View frbVar = new frb(context, rtbVar);
                frbVar.setBackgroundColor(-15921907);
                view = frbVar;
            } else {
                if (i == 7) {
                    pqbVar = new pqb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pqbVar = new pqb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new tsa(context, rtbVar) : new h82(context, (byte) 26);
                }
                view = pqbVar;
            }
        }
        return new vb9(view);
    }
}
