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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hg4 extends sb9 {
    public final /* synthetic */ ig4 c;

    public hg4(ig4 ig4Var) {
        this.c = ig4Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 4;
    }

    @Override // bc9
    public final int b() {
        return this.c.H;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        ig4 ig4Var = this.c;
        if (i == ig4Var.O || i == ig4Var.K) {
            return 2;
        }
        if (i == ig4Var.I) {
            return 3;
        }
        if (i < ig4Var.M || i >= ig4Var.N) {
            return (i == ig4Var.L || i == ig4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        ig4 ig4Var = this.c;
        ArrayList arrayList = ig4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ig4Var.d;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            ig4Var.Q = (wf4) view;
            ig4Var.k0();
            return;
        }
        if (i2 == 2) {
            lqb lqbVar = (lqb) view;
            if (i != ig4Var.O) {
                lqbVar.setFixedSize(12);
                return;
            }
            lqbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                lqbVar.setText(ve6.M0(2131750703, null));
                return;
            } else {
                lqbVar.setText(ve6.M0(2131750704, null));
                return;
            }
        }
        if (i2 == 3) {
            ag4 ag4Var = (ag4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = ag4Var.n;
            dra draVar = ag4Var.c;
            ImageView imageView = ag4Var.d;
            wb wbVar = ag4Var.f;
            wb wbVar2 = ag4Var.h;
            ag4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            draVar.l(str3, false);
            if (ag4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = ag4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ag4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                ag4Var.w = f;
                zf4 zf4Var = ag4Var.e;
                zf4Var.d = f;
                zf4Var.invalidate();
                wbVar.setAlpha(ag4Var.w);
                wbVar2.setAlpha(ag4Var.w);
                imageView.setAlpha(ag4Var.w);
                ag4Var.n.setAlpha(1.0f - ag4Var.w);
                draVar.setAlpha(ag4Var.w);
                ag4Var.b.setAlpha(1.0f - ag4Var.w);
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
                mp4 mp4Var = (mp4) view;
                if (mp4Var == ig4Var.P) {
                    ig4Var.P = null;
                }
                if (i == ig4Var.J) {
                    mp4Var.b(ve6.M0(2131748895, null), false);
                    mp4Var.a("", null);
                    return;
                }
                ig4Var.P = mp4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ig4Var.j0(false);
                    return;
                } else {
                    mp4Var.b(ve6.M0(2131750710, null), false);
                    mp4Var.a("", null);
                    return;
                }
            }
            return;
        }
        bg5 bg5Var = (bg5) view;
        Long l = (Long) ig4Var.h.get(i - ig4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = ig4Var.getMessagesController().X1(l);
            str = X1 != null ? ogc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ig4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = ae2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = ve6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = ve6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (ae2.V(M0)) {
                    str2 = ve6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = ve6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            bg5Var.setForbiddenCheck(false);
            bg5Var.c(ig4Var.e.contains(l), false);
        } else {
            bg5Var.setForbiddenCheck(true);
            bg5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? ve6.M0(2131750728, null) : ve6.M0(2131750696, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = ae2.V(chat) ? ve6.M0(2131750726, null) : ve6.M0(2131750715, null);
            }
        }
        bg5Var.setTag(l);
        bg5Var.d(chat, str, str2);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        ig4 ig4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new lqb(ig4Var.getParentActivity());
            } else if (i == 3) {
                View gg4Var = new gg4(this, ig4Var.getParentActivity(), ig4Var);
                gg4Var.setLayoutParams(new kc9(-1, -2));
                aub.h(ctb.d6, null, gg4Var);
                view2 = gg4Var;
            } else if (i == 4) {
                View bg5Var = new bg5(ig4Var.getParentActivity(), 1, 0, false);
                aub.h(ctb.d6, null, bg5Var);
                view = bg5Var;
            } else if (i == 5) {
                View mp4Var = new mp4(ig4Var.getParentActivity());
                aub.h(ctb.d6, null, mp4Var);
                view = mp4Var;
            }
            return new db9(view2);
        }
        Activity parentActivity = ig4Var.getParentActivity();
        wf4 wf4Var = new wf4(parentActivity);
        u69 u69Var = new u69(parentActivity);
        u69Var.f(R.raw.folder_share, 90, 90, null);
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        u69Var.d();
        u69Var.setImportantForAccessibility(2);
        wf4Var.addView(u69Var, uxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        rua ruaVar = new rua(parentActivity);
        wf4Var.a = ruaVar;
        aub.X(ruaVar, ctb.B6, null);
        ruaVar.setTextSize(1, 14.0f);
        ruaVar.setGravity(17);
        ruaVar.setLines(2);
        wf4Var.addView(ruaVar, uxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = wf4Var;
        view2 = view;
        return new db9(view2);
    }
}
