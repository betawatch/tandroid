// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ch4 extends lc9 {
    public final /* synthetic */ dh4 c;

    public ch4(dh4 dh4Var) {
        this.c = dh4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 4;
    }

    @Override // sc9
    public final int b() {
        return this.c.H;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        dh4 dh4Var = this.c;
        if (i == dh4Var.O || i == dh4Var.K) {
            return 2;
        }
        if (i == dh4Var.I) {
            return 3;
        }
        if (i < dh4Var.M || i >= dh4Var.N) {
            return (i == dh4Var.L || i == dh4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        dh4 dh4Var = this.c;
        ArrayList arrayList = dh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dh4Var.d;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            dh4Var.Q = (rg4) view;
            dh4Var.l0();
            return;
        }
        if (i2 == 2) {
            grb grbVar = (grb) view;
            if (i != dh4Var.O) {
                grbVar.setFixedSize(12);
                return;
            }
            grbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                grbVar.setText(qf6.M0(2131750703, null));
                return;
            } else {
                grbVar.setText(qf6.M0(2131750704, null));
                return;
            }
        }
        if (i2 == 3) {
            vg4 vg4Var = (vg4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = vg4Var.n;
            ura uraVar = vg4Var.c;
            ImageView imageView = vg4Var.d;
            xb xbVar = vg4Var.f;
            xb xbVar2 = vg4Var.h;
            vg4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            uraVar.l(str3, false);
            if (vg4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = vg4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vg4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                vg4Var.w = f;
                ug4 ug4Var = vg4Var.e;
                ug4Var.d = f;
                ug4Var.invalidate();
                xbVar.setAlpha(vg4Var.w);
                xbVar2.setAlpha(vg4Var.w);
                imageView.setAlpha(vg4Var.w);
                vg4Var.n.setAlpha(1.0f - vg4Var.w);
                uraVar.setAlpha(vg4Var.w);
                vg4Var.b.setAlpha(1.0f - vg4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    xbVar.setVisibility(8);
                    xbVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                xbVar.setVisibility(0);
                xbVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                gq4 gq4Var = (gq4) view;
                if (gq4Var == dh4Var.P) {
                    dh4Var.P = null;
                }
                if (i == dh4Var.J) {
                    gq4Var.b(qf6.M0(2131748895, null), false);
                    gq4Var.a("", null);
                    return;
                }
                dh4Var.P = gq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    dh4Var.k0(false);
                    return;
                } else {
                    gq4Var.b(qf6.M0(2131750710, null), false);
                    gq4Var.a("", null);
                    return;
                }
            }
            return;
        }
        wg5 wg5Var = (wg5) view;
        Long l = (Long) dh4Var.h.get(i - dh4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = dh4Var.getMessagesController().X1(l);
            str = X1 != null ? mhc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = dh4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = oe2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = qf6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = qf6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (oe2.V(M0)) {
                    str2 = qf6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = qf6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            wg5Var.setForbiddenCheck(false);
            wg5Var.c(dh4Var.e.contains(l), false);
        } else {
            wg5Var.setForbiddenCheck(true);
            wg5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? qf6.M0(2131750728, null) : qf6.M0(2131750696, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = oe2.V(chat) ? qf6.M0(2131750726, null) : qf6.M0(2131750715, null);
            }
        }
        wg5Var.setTag(l);
        wg5Var.d(chat, str, str2);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        dh4 dh4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new grb(dh4Var.getParentActivity());
            } else if (i == 3) {
                View bh4Var = new bh4(this, dh4Var.getParentActivity(), dh4Var);
                bh4Var.setLayoutParams(new bd9(-1, -2));
                uub.h(wtb.d6, null, bh4Var);
                view2 = bh4Var;
            } else if (i == 4) {
                View wg5Var = new wg5(dh4Var.getParentActivity(), 1, 0, false);
                uub.h(wtb.d6, null, wg5Var);
                view = wg5Var;
            } else if (i == 5) {
                View gq4Var = new gq4(dh4Var.getParentActivity());
                uub.h(wtb.d6, null, gq4Var);
                view = gq4Var;
            }
            return new wb9(view2);
        }
        Activity parentActivity = dh4Var.getParentActivity();
        rg4 rg4Var = new rg4(parentActivity);
        o79 o79Var = new o79(parentActivity);
        o79Var.f(R.raw.folder_share, 90, 90, null);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.d();
        o79Var.setImportantForAccessibility(2);
        rg4Var.addView(o79Var, sye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        lva lvaVar = new lva(parentActivity);
        rg4Var.a = lvaVar;
        uub.X(lvaVar, wtb.B6, null);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setGravity(17);
        lvaVar.setLines(2);
        rg4Var.addView(lvaVar, sye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = rg4Var;
        view2 = view;
        return new wb9(view2);
    }
}
