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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uh4 extends gf9 {
    public final /* synthetic */ vh4 c;

    public uh4(vh4 vh4Var) {
        this.c = vh4Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 4;
    }

    @Override // mf9
    public final int b() {
        return this.c.H;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        vh4 vh4Var = this.c;
        if (i == vh4Var.O || i == vh4Var.K) {
            return 2;
        }
        if (i == vh4Var.I) {
            return 3;
        }
        if (i < vh4Var.M || i >= vh4Var.N) {
            return (i == vh4Var.L || i == vh4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        vh4 vh4Var = this.c;
        ArrayList arrayList = vh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vh4Var.d;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            vh4Var.Q = (jh4) view;
            vh4Var.l0();
            return;
        }
        if (i2 == 2) {
            wtb wtbVar = (wtb) view;
            if (i != vh4Var.O) {
                wtbVar.setFixedSize(12);
                return;
            }
            wtbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                wtbVar.setText(kh6.M0(2131750704, null));
                return;
            } else {
                wtbVar.setText(kh6.M0(2131750705, null));
                return;
            }
        }
        if (i2 == 3) {
            nh4 nh4Var = (nh4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = nh4Var.n;
            qua quaVar = nh4Var.c;
            ImageView imageView = nh4Var.d;
            ac acVar = nh4Var.f;
            ac acVar2 = nh4Var.h;
            nh4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            quaVar.l(str3, false);
            if (nh4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = nh4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nh4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                nh4Var.w = f;
                mh4 mh4Var = nh4Var.e;
                mh4Var.d = f;
                mh4Var.invalidate();
                acVar.setAlpha(nh4Var.w);
                acVar2.setAlpha(nh4Var.w);
                imageView.setAlpha(nh4Var.w);
                nh4Var.n.setAlpha(1.0f - nh4Var.w);
                quaVar.setAlpha(nh4Var.w);
                nh4Var.b.setAlpha(1.0f - nh4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    acVar.setVisibility(8);
                    acVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                acVar.setVisibility(0);
                acVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                wq4 wq4Var = (wq4) view;
                if (wq4Var == vh4Var.P) {
                    vh4Var.P = null;
                }
                if (i == vh4Var.J) {
                    wq4Var.b(kh6.M0(2131748887, null), false);
                    wq4Var.a("", null);
                    return;
                }
                vh4Var.P = wq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    vh4Var.k0(false);
                    return;
                } else {
                    wq4Var.b(kh6.M0(2131750711, null), false);
                    wq4Var.a("", null);
                    return;
                }
            }
            return;
        }
        ni5 ni5Var = (ni5) view;
        Long l = (Long) vh4Var.h.get(i - vh4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = vh4Var.getMessagesController().X1(l);
            str = X1 != null ? bkc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = vh4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = we2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = kh6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = kh6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (we2.V(M0)) {
                    str2 = kh6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = kh6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            ni5Var.setForbiddenCheck(false);
            ni5Var.c(vh4Var.e.contains(l), false);
        } else {
            ni5Var.setForbiddenCheck(true);
            ni5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? kh6.M0(2131750729, null) : kh6.M0(2131750697, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = we2.V(chat) ? kh6.M0(2131750727, null) : kh6.M0(2131750716, null);
            }
        }
        ni5Var.setTag(l);
        ni5Var.d(chat, str, str2);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        vh4 vh4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new wtb(vh4Var.getParentActivity());
            } else if (i == 3) {
                View th4Var = new th4(this, vh4Var.getParentActivity(), vh4Var);
                th4Var.setLayoutParams(new uf9(-1, -2));
                lxb.h(nwb.d6, null, th4Var);
                view2 = th4Var;
            } else if (i == 4) {
                View ni5Var = new ni5(vh4Var.getParentActivity(), 1, 0, false);
                lxb.h(nwb.d6, null, ni5Var);
                view = ni5Var;
            } else if (i == 5) {
                View wq4Var = new wq4(vh4Var.getParentActivity());
                lxb.h(nwb.d6, null, wq4Var);
                view = wq4Var;
            }
            return new re9(view2);
        }
        Activity parentActivity = vh4Var.getParentActivity();
        jh4 jh4Var = new jh4(parentActivity);
        la9 la9Var = new la9(parentActivity);
        la9Var.f(R.raw.folder_share, 90, 90, null);
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        la9Var.d();
        la9Var.setImportantForAccessibility(2);
        jh4Var.addView(la9Var, k1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        dya dyaVar = new dya(parentActivity);
        jh4Var.a = dyaVar;
        lxb.X(dyaVar, nwb.B6, null);
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setGravity(17);
        dyaVar.setLines(2);
        jh4Var.addView(dyaVar, k1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = jh4Var;
        view2 = view;
        return new re9(view2);
    }
}
