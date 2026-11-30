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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ff4 extends k99 {
    public final /* synthetic */ gf4 c;

    public ff4(gf4 gf4Var) {
        this.c = gf4Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 4;
    }

    @Override // r99
    public final int b() {
        return this.c.H;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        gf4 gf4Var = this.c;
        if (i == gf4Var.O || i == gf4Var.K) {
            return 2;
        }
        if (i == gf4Var.I) {
            return 3;
        }
        if (i < gf4Var.M || i >= gf4Var.N) {
            return (i == gf4Var.L || i == gf4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        gf4 gf4Var = this.c;
        ArrayList arrayList = gf4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = gf4Var.d;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            gf4Var.Q = (ue4) view;
            gf4Var.j0();
            return;
        }
        if (i2 == 2) {
            xnb xnbVar = (xnb) view;
            if (i != gf4Var.O) {
                xnbVar.setFixedSize(12);
                return;
            }
            xnbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                xnbVar.setText(sc6.M0(2131750703, null));
                return;
            } else {
                xnbVar.setText(sc6.M0(2131750704, null));
                return;
            }
        }
        if (i2 == 3) {
            ye4 ye4Var = (ye4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = ye4Var.n;
            qoa qoaVar = ye4Var.c;
            ImageView imageView = ye4Var.d;
            wb wbVar = ye4Var.f;
            wb wbVar2 = ye4Var.h;
            ye4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            qoaVar.l(str3, false);
            if (ye4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = ye4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ye4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                ye4Var.w = f;
                xe4 xe4Var = ye4Var.e;
                xe4Var.d = f;
                xe4Var.invalidate();
                wbVar.setAlpha(ye4Var.w);
                wbVar2.setAlpha(ye4Var.w);
                imageView.setAlpha(ye4Var.w);
                ye4Var.n.setAlpha(1.0f - ye4Var.w);
                qoaVar.setAlpha(ye4Var.w);
                ye4Var.b.setAlpha(1.0f - ye4Var.w);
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
                ko4 ko4Var = (ko4) view;
                if (ko4Var == gf4Var.P) {
                    gf4Var.P = null;
                }
                if (i == gf4Var.J) {
                    ko4Var.b(sc6.M0(2131748895, null), false);
                    ko4Var.a("", null);
                    return;
                }
                gf4Var.P = ko4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    gf4Var.i0(false);
                    return;
                } else {
                    ko4Var.b(sc6.M0(2131750710, null), false);
                    ko4Var.a("", null);
                    return;
                }
            }
            return;
        }
        zd5 zd5Var = (zd5) view;
        Long l = (Long) gf4Var.h.get(i - gf4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = gf4Var.getMessagesController().X1(l);
            str = X1 != null ? cec.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = gf4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = fd2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = sc6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = sc6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (fd2.V(M0)) {
                    str2 = sc6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = sc6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            zd5Var.setForbiddenCheck(false);
            zd5Var.c(gf4Var.e.contains(l), false);
        } else {
            zd5Var.setForbiddenCheck(true);
            zd5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? sc6.M0(2131750728, null) : sc6.M0(2131750696, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = fd2.V(chat) ? sc6.M0(2131750726, null) : sc6.M0(2131750715, null);
            }
        }
        zd5Var.setTag(l);
        zd5Var.d(chat, str, str2);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        gf4 gf4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new xnb(gf4Var.getParentActivity());
            } else if (i == 3) {
                View ef4Var = new ef4(this, gf4Var.getParentActivity(), gf4Var);
                ef4Var.setLayoutParams(new z99(-1, -2));
                nrb.h(pqb.d6, null, ef4Var);
                view2 = ef4Var;
            } else if (i == 4) {
                View zd5Var = new zd5(gf4Var.getParentActivity(), 1, 0, false);
                nrb.h(pqb.d6, null, zd5Var);
                view = zd5Var;
            } else if (i == 5) {
                View ko4Var = new ko4(gf4Var.getParentActivity());
                nrb.h(pqb.d6, null, ko4Var);
                view = ko4Var;
            }
            return new v89(view2);
        }
        Activity parentActivity = gf4Var.getParentActivity();
        ue4 ue4Var = new ue4(parentActivity);
        m49 m49Var = new m49(parentActivity);
        m49Var.f(R.raw.folder_share, 90, 90, null);
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        m49Var.d();
        m49Var.setImportantForAccessibility(2);
        ue4Var.addView(m49Var, que.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        fsa fsaVar = new fsa(parentActivity);
        ue4Var.a = fsaVar;
        nrb.X(fsaVar, pqb.B6, null);
        fsaVar.setTextSize(1, 14.0f);
        fsaVar.setGravity(17);
        fsaVar.setLines(2);
        ue4Var.addView(fsaVar, que.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = ue4Var;
        view2 = view;
        return new v89(view2);
    }
}
