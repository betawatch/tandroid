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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ji4 extends fg9 {
    public final /* synthetic */ ki4 c;

    public ji4(ki4 ki4Var) {
        this.c = ki4Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 4;
    }

    @Override // lg9
    public final int b() {
        return this.c.H;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        ki4 ki4Var = this.c;
        if (i == ki4Var.O || i == ki4Var.K) {
            return 2;
        }
        if (i == ki4Var.I) {
            return 3;
        }
        if (i < ki4Var.M || i >= ki4Var.N) {
            return (i == ki4Var.L || i == ki4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        ki4 ki4Var = this.c;
        ArrayList arrayList = ki4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ki4Var.d;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            ki4Var.Q = (yh4) view;
            ki4Var.m0();
            return;
        }
        if (i2 == 2) {
            qvb qvbVar = (qvb) view;
            if (i != ki4Var.O) {
                qvbVar.setFixedSize(12);
                return;
            }
            qvbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                qvbVar.setText(ki6.M0(2131750705, null));
                return;
            } else {
                qvbVar.setText(ki6.M0(2131750706, null));
                return;
            }
        }
        if (i2 == 3) {
            ci4 ci4Var = (ci4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = ci4Var.n;
            yva yvaVar = ci4Var.c;
            ImageView imageView = ci4Var.d;
            ac acVar = ci4Var.f;
            ac acVar2 = ci4Var.h;
            ci4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            yvaVar.l(str3, false);
            if (ci4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = ci4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ci4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                ci4Var.w = f;
                bi4 bi4Var = ci4Var.e;
                bi4Var.d = f;
                bi4Var.invalidate();
                acVar.setAlpha(ci4Var.w);
                acVar2.setAlpha(ci4Var.w);
                imageView.setAlpha(ci4Var.w);
                ci4Var.n.setAlpha(1.0f - ci4Var.w);
                yvaVar.setAlpha(ci4Var.w);
                ci4Var.b.setAlpha(1.0f - ci4Var.w);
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
                kr4 kr4Var = (kr4) view;
                if (kr4Var == ki4Var.P) {
                    ki4Var.P = null;
                }
                if (i == ki4Var.J) {
                    kr4Var.b(ki6.M0(2131748870, null), false);
                    kr4Var.a("", null);
                    return;
                }
                ki4Var.P = kr4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    ki4Var.l0(false);
                    return;
                } else {
                    kr4Var.b(ki6.M0(2131750712, null), false);
                    kr4Var.a("", null);
                    return;
                }
            }
            return;
        }
        mj5 mj5Var = (mj5) view;
        Long l = (Long) ki4Var.h.get(i - ki4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = ki4Var.getMessagesController().X1(l);
            str = X1 != null ? wlc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = ki4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = bf2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = ki6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = ki6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (bf2.V(M0)) {
                    str2 = ki6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = ki6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            mj5Var.setForbiddenCheck(false);
            mj5Var.c(ki4Var.e.contains(l), false);
        } else {
            mj5Var.setForbiddenCheck(true);
            mj5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? ki6.M0(2131750730, null) : ki6.M0(2131750698, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = bf2.V(chat) ? ki6.M0(2131750728, null) : ki6.M0(2131750717, null);
            }
        }
        mj5Var.setTag(l);
        mj5Var.d(chat, str, str2);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        ki4 ki4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new qvb(ki4Var.getParentActivity());
            } else if (i == 3) {
                View ii4Var = new ii4(this, ki4Var.getParentActivity(), ki4Var);
                ii4Var.setLayoutParams(new tg9(-1, -2));
                izb.h(gyb.X5, null, ii4Var);
                view2 = ii4Var;
            } else if (i == 4) {
                View mj5Var = new mj5(ki4Var.getParentActivity(), 1, 0, false);
                izb.h(gyb.X5, null, mj5Var);
                view = mj5Var;
            } else if (i == 5) {
                View kr4Var = new kr4(ki4Var.getParentActivity());
                izb.h(gyb.X5, null, kr4Var);
                view = kr4Var;
            }
            return new qf9(view2);
        }
        Activity parentActivity = ki4Var.getParentActivity();
        yh4 yh4Var = new yh4(parentActivity);
        jb9 jb9Var = new jb9(parentActivity);
        jb9Var.f(R.raw.folder_share, 90, 90, null);
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.d();
        jb9Var.setImportantForAccessibility(2);
        yh4Var.addView(jb9Var, l3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        nza nzaVar = new nza(parentActivity);
        yh4Var.a = nzaVar;
        izb.X(nzaVar, gyb.v6, null);
        nzaVar.setTextSize(1, 14.0f);
        nzaVar.setGravity(17);
        nzaVar.setLines(2);
        yh4Var.addView(nzaVar, l3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = yh4Var;
        view2 = view;
        return new qf9(view2);
    }
}
