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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qh4 extends be9 {
    public final /* synthetic */ rh4 c;

    public qh4(rh4 rh4Var) {
        this.c = rh4Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 4;
    }

    @Override // ie9
    public final int b() {
        return this.c.H;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        rh4 rh4Var = this.c;
        if (i == rh4Var.O || i == rh4Var.K) {
            return 2;
        }
        if (i == rh4Var.I) {
            return 3;
        }
        if (i < rh4Var.M || i >= rh4Var.N) {
            return (i == rh4Var.L || i == rh4Var.J) ? 5 : 0;
        }
        return 4;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        rh4 rh4Var = this.c;
        ArrayList arrayList = rh4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = rh4Var.d;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            rh4Var.Q = (fh4) view;
            rh4Var.l0();
            return;
        }
        if (i2 == 2) {
            atb atbVar = (atb) view;
            if (i != rh4Var.O) {
                atbVar.setFixedSize(12);
                return;
            }
            atbVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                atbVar.setText(fg6.M0(2131750704, null));
                return;
            } else {
                atbVar.setText(fg6.M0(2131750705, null));
                return;
            }
        }
        if (i2 == 3) {
            jh4 jh4Var = (jh4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = jh4Var.n;
            tta ttaVar = jh4Var.c;
            ImageView imageView = jh4Var.d;
            zb zbVar = jh4Var.f;
            zb zbVar2 = jh4Var.h;
            jh4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            ttaVar.l(str3, false);
            if (jh4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = jh4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    jh4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                jh4Var.w = f;
                ih4 ih4Var = jh4Var.e;
                ih4Var.d = f;
                ih4Var.invalidate();
                zbVar.setAlpha(jh4Var.w);
                zbVar2.setAlpha(jh4Var.w);
                imageView.setAlpha(jh4Var.w);
                jh4Var.n.setAlpha(1.0f - jh4Var.w);
                ttaVar.setAlpha(jh4Var.w);
                jh4Var.b.setAlpha(1.0f - jh4Var.w);
                if (str3 == null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(8);
                    zbVar.setVisibility(8);
                    zbVar2.setVisibility(8);
                    return;
                }
                textView.setVisibility(8);
                imageView.setVisibility(0);
                zbVar.setVisibility(0);
                zbVar2.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                qq4 qq4Var = (qq4) view;
                if (qq4Var == rh4Var.P) {
                    rh4Var.P = null;
                }
                if (i == rh4Var.J) {
                    qq4Var.b(fg6.M0(2131748896, null), false);
                    qq4Var.a("", null);
                    return;
                }
                rh4Var.P = qq4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    rh4Var.k0(false);
                    return;
                } else {
                    qq4Var.b(fg6.M0(2131750711, null), false);
                    qq4Var.a("", null);
                    return;
                }
            }
            return;
        }
        jh5 jh5Var = (jh5) view;
        Long l = (Long) rh4Var.h.get(i - rh4Var.M);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User X1 = rh4Var.getMessagesController().X1(l);
            str = X1 != null ? ijc.r(X1) : null;
            str2 = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = rh4Var.getMessagesController().M0(Long.valueOf(-longValue));
            if (M0 != null) {
                str = M0.title;
                if (M0.participants_count != 0) {
                    boolean V = se2.V(M0);
                    int i3 = M0.participants_count;
                    if (V) {
                        str2 = fg6.H(',', "Subscribers", i3);
                        chat = M0;
                    } else {
                        str2 = fg6.H(',', "Members", i3);
                        chat = M0;
                    }
                } else if (se2.V(M0)) {
                    str2 = fg6.N0("ChannelPublic");
                    chat = M0;
                } else {
                    str2 = fg6.N0("MegaPublic");
                    chat = M0;
                }
            } else {
                str = null;
                str2 = null;
                chat = M0;
            }
        }
        if (arrayList.contains(l)) {
            jh5Var.setForbiddenCheck(false);
            jh5Var.c(rh4Var.e.contains(l), false);
        } else {
            jh5Var.setForbiddenCheck(true);
            jh5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? fg6.M0(2131750729, null) : fg6.M0(2131750697, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = se2.V(chat) ? fg6.M0(2131750727, null) : fg6.M0(2131750716, null);
            }
        }
        jh5Var.setTag(l);
        jh5Var.d(chat, str, str2);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        rh4 rh4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new atb(rh4Var.getParentActivity());
            } else if (i == 3) {
                View ph4Var = new ph4(this, rh4Var.getParentActivity(), rh4Var);
                ph4Var.setLayoutParams(new qe9(-1, -2));
                qwb.h(svb.d6, null, ph4Var);
                view2 = ph4Var;
            } else if (i == 4) {
                View jh5Var = new jh5(rh4Var.getParentActivity(), 1, 0, false);
                qwb.h(svb.d6, null, jh5Var);
                view = jh5Var;
            } else if (i == 5) {
                View qq4Var = new qq4(rh4Var.getParentActivity());
                qwb.h(svb.d6, null, qq4Var);
                view = qq4Var;
            }
            return new md9(view2);
        }
        Activity parentActivity = rh4Var.getParentActivity();
        fh4 fh4Var = new fh4(parentActivity);
        g99 g99Var = new g99(parentActivity);
        g99Var.f(R.raw.folder_share, 90, 90, null);
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        g99Var.d();
        g99Var.setImportantForAccessibility(2);
        fh4Var.addView(g99Var, n0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        hxa hxaVar = new hxa(parentActivity);
        fh4Var.a = hxaVar;
        qwb.X(hxaVar, svb.B6, null);
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setGravity(17);
        hxaVar.setLines(2);
        fh4Var.addView(hxaVar, n0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = fh4Var;
        view2 = view;
        return new md9(view2);
    }
}
