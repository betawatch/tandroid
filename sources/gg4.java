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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gg4 extends tb9 {
    public final /* synthetic */ hg4 c;

    public gg4(hg4 hg4Var) {
        this.c = hg4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 4;
    }

    @Override // cc9
    public final int b() {
        return this.c.H;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hg4 hg4Var = this.c;
        if (i == hg4Var.O || i == hg4Var.K) {
            return 2;
        }
        if (i == hg4Var.I) {
            return 3;
        }
        if (i < hg4Var.M || i >= hg4Var.N) {
            return (i == hg4Var.L || i == hg4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        hg4 hg4Var = this.c;
        ArrayList arrayList = hg4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hg4Var.d;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            hg4Var.Q = (vf4) view;
            hg4Var.l0();
            return;
        }
        if (i2 == 2) {
            nqb nqbVar = (nqb) view;
            if (i != hg4Var.O) {
                nqbVar.setFixedSize(12);
                return;
            }
            nqbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                nqbVar.setText(ue6.M0(2131750703, null));
                return;
            } else {
                nqbVar.setText(ue6.M0(2131750704, null));
                return;
            }
        }
        if (i2 == 3) {
            zf4 zf4Var = (zf4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = zf4Var.n;
            era eraVar = zf4Var.c;
            ImageView imageView = zf4Var.d;
            wb wbVar = zf4Var.f;
            wb wbVar2 = zf4Var.h;
            zf4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            eraVar.l(str3, false);
            if (zf4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = zf4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    zf4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                zf4Var.w = f;
                yf4 yf4Var = zf4Var.e;
                yf4Var.d = f;
                yf4Var.invalidate();
                wbVar.setAlpha(zf4Var.w);
                wbVar2.setAlpha(zf4Var.w);
                imageView.setAlpha(zf4Var.w);
                zf4Var.n.setAlpha(1.0f - zf4Var.w);
                eraVar.setAlpha(zf4Var.w);
                zf4Var.b.setAlpha(1.0f - zf4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    wbVar.setVisibility(8);
                    wbVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                wbVar.setVisibility(0);
                wbVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                lp4 lp4Var = (lp4) view;
                if (lp4Var == hg4Var.P) {
                    hg4Var.P = null;
                }
                if (i == hg4Var.J) {
                    lp4Var.b(ue6.M0(2131748895, null), false);
                    lp4Var.a("", null);
                    return;
                }
                hg4Var.P = lp4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    hg4Var.k0(false);
                    return;
                } else {
                    lp4Var.b(ue6.M0(2131750710, null), false);
                    lp4Var.a("", null);
                    return;
                }
            }
            return;
        }
        ag5 ag5Var = (ag5) view;
        Long l = (Long) hg4Var.h.get(i - hg4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = hg4Var.getMessagesController().X1(l);
            str = X1 != null ? rgc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = hg4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = ae2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = ue6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = ue6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (ae2.V(M0)) {
                    str2 = ue6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = ue6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            ag5Var.setForbiddenCheck(false);
            ag5Var.c(hg4Var.e.contains(l), false);
        } else {
            ag5Var.setForbiddenCheck(true);
            ag5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? ue6.M0(2131750728, null) : ue6.M0(2131750696, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = ae2.V(chat) ? ue6.M0(2131750726, null) : ue6.M0(2131750715, null);
            }
        }
        ag5Var.setTag(l);
        ag5Var.d(chat, str, str2);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        hg4 hg4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new nqb(hg4Var.getParentActivity());
            } else if (i == 3) {
                View fg4Var = new fg4(this, hg4Var.getParentActivity(), hg4Var);
                fg4Var.setLayoutParams(new lc9(-1, -2));
                cub.h(etb.d6, null, fg4Var);
                view2 = fg4Var;
            } else if (i == 4) {
                View ag5Var = new ag5(hg4Var.getParentActivity(), 1, 0, false);
                cub.h(etb.d6, null, ag5Var);
                view = ag5Var;
            } else if (i == 5) {
                View lp4Var = new lp4(hg4Var.getParentActivity());
                cub.h(etb.d6, null, lp4Var);
                view = lp4Var;
            }
            return new eb9(view2);
        }
        Activity parentActivity = hg4Var.getParentActivity();
        vf4 vf4Var = new vf4(parentActivity);
        w69 w69Var = new w69(parentActivity);
        w69Var.f(R.raw.folder_share, 90, 90, null);
        w69Var.setScaleType(ImageView.ScaleType.CENTER);
        w69Var.d();
        w69Var.setImportantForAccessibility(2);
        vf4Var.addView(w69Var, vxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        sua suaVar = new sua(parentActivity);
        vf4Var.a = suaVar;
        cub.X(suaVar, etb.B6, null);
        suaVar.setTextSize(1, 14.0f);
        suaVar.setGravity(17);
        suaVar.setLines(2);
        vf4Var.addView(suaVar, vxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = vf4Var;
        view2 = view;
        return new eb9(view2);
    }
}
