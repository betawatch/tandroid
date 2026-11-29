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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mf4 extends t99 {
    public final /* synthetic */ nf4 c;

    public mf4(nf4 nf4Var) {
        this.c = nf4Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 4;
    }

    @Override // aa9
    public final int b() {
        return this.c.H;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        nf4 nf4Var = this.c;
        if (i == nf4Var.O || i == nf4Var.K) {
            return 2;
        }
        if (i == nf4Var.I) {
            return 3;
        }
        if (i < nf4Var.M || i >= nf4Var.N) {
            return (i == nf4Var.L || i == nf4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        nf4 nf4Var = this.c;
        ArrayList arrayList = nf4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nf4Var.d;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            nf4Var.Q = (bf4) view;
            nf4Var.l0();
            return;
        }
        if (i2 == 2) {
            job jobVar = (job) view;
            if (i != nf4Var.O) {
                jobVar.setFixedSize(12);
                return;
            }
            jobVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                jobVar.setText(nd6.M0(2131750679, null));
                return;
            } else {
                jobVar.setText(nd6.M0(2131750680, null));
                return;
            }
        }
        if (i2 == 3) {
            ff4 ff4Var = (ff4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = ff4Var.n;
            yoa yoaVar = ff4Var.c;
            ImageView imageView = ff4Var.d;
            xb xbVar = ff4Var.f;
            xb xbVar2 = ff4Var.h;
            ff4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            yoaVar.l(str3, false);
            if (ff4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = ff4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ff4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                ff4Var.w = f;
                ef4 ef4Var = ff4Var.e;
                ef4Var.d = f;
                ef4Var.invalidate();
                xbVar.setAlpha(ff4Var.w);
                xbVar2.setAlpha(ff4Var.w);
                imageView.setAlpha(ff4Var.w);
                ff4Var.n.setAlpha(1.0f - ff4Var.w);
                yoaVar.setAlpha(ff4Var.w);
                ff4Var.b.setAlpha(1.0f - ff4Var.w);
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
                po4 po4Var = (po4) view;
                if (po4Var == nf4Var.P) {
                    nf4Var.P = null;
                }
                if (i == nf4Var.J) {
                    po4Var.b(nd6.M0(2131748871, null), false);
                    po4Var.a("", null);
                    return;
                }
                nf4Var.P = po4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    nf4Var.k0(false);
                    return;
                } else {
                    po4Var.b(nd6.M0(2131750686, null), false);
                    po4Var.a("", null);
                    return;
                }
            }
            return;
        }
        ue5 ue5Var = (ue5) view;
        Long l = (Long) nf4Var.h.get(i - nf4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User Y1 = nf4Var.getMessagesController().Y1(l);
            str = Y1 != null ? nec.r(Y1) : null;
            str2 = null;
            chat = Y1;
        } else {
            TLRPC.Chat N0 = nf4Var.getMessagesController().N0(Long.valueOf(-longValue));
            if (N0 != null) {
                str = N0.title;
                if (N0.participants_count != 0) {
                    boolean V = de2.V(N0);
                    int i3 = N0.participants_count;
                    if (V) {
                        str2 = nd6.H(',', "Subscribers", i3);
                        chat = N0;
                    } else {
                        str2 = nd6.H(',', "Members", i3);
                        chat = N0;
                    }
                } else if (de2.V(N0)) {
                    str2 = nd6.N0("ChannelPublic");
                    chat = N0;
                } else {
                    str2 = nd6.N0("MegaPublic");
                    chat = N0;
                }
            } else {
                str = null;
                str2 = null;
                chat = N0;
            }
        }
        if (arrayList.contains(l)) {
            ue5Var.setForbiddenCheck(false);
            ue5Var.c(nf4Var.e.contains(l), false);
        } else {
            ue5Var.setForbiddenCheck(true);
            ue5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? nd6.M0(2131750704, null) : nd6.M0(2131750672, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = de2.V(chat) ? nd6.M0(2131750702, null) : nd6.M0(2131750691, null);
            }
        }
        ue5Var.setTag(l);
        ue5Var.d(chat, str, str2);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        nf4 nf4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new job(nf4Var.getParentActivity());
            } else if (i == 3) {
                View lf4Var = new lf4(this, nf4Var.getParentActivity(), nf4Var);
                lf4Var.setLayoutParams(new ja9(-1, -2));
                asb.h(brb.d6, null, lf4Var);
                view2 = lf4Var;
            } else if (i == 4) {
                View ue5Var = new ue5(nf4Var.getParentActivity(), 1, 0, false);
                asb.h(brb.d6, null, ue5Var);
                view = ue5Var;
            } else if (i == 5) {
                View po4Var = new po4(nf4Var.getParentActivity());
                asb.h(brb.d6, null, po4Var);
                view = po4Var;
            }
            return new e99(view2);
        }
        Activity parentActivity = nf4Var.getParentActivity();
        bf4 bf4Var = new bf4(parentActivity);
        t49 t49Var = new t49(parentActivity);
        t49Var.f(R.raw.folder_share, 90, 90, null);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.d();
        t49Var.setImportantForAccessibility(2);
        bf4Var.addView(t49Var, dve.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        osa osaVar = new osa(parentActivity);
        bf4Var.a = osaVar;
        asb.X(osaVar, brb.B6, null);
        osaVar.setTextSize(1, 14.0f);
        osaVar.setGravity(17);
        osaVar.setLines(2);
        bf4Var.addView(osaVar, dve.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = bf4Var;
        view2 = view;
        return new e99(view2);
    }
}
