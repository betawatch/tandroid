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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class an4 extends tn9 {
    public final /* synthetic */ bn4 c;

    public an4(bn4 bn4Var) {
        this.c = bn4Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 4;
    }

    @Override // zn9
    public final int b() {
        return this.c.K;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        bn4 bn4Var = this.c;
        if (i == bn4Var.R || i == bn4Var.N) {
            return 2;
        }
        if (i == bn4Var.L) {
            return 3;
        }
        if (i < bn4Var.P || i >= bn4Var.Q) {
            return (i == bn4Var.O || i == bn4Var.M) ? 5 : 0;
        }
        return 4;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        String str;
        String str2;
        TLRPC.Chat chat;
        bn4 bn4Var = this.c;
        ArrayList arrayList = bn4Var.f;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = bn4Var.d;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            bn4Var.T = (pm4) view;
            bn4Var.s0();
            return;
        }
        if (i2 == 2) {
            m4c m4cVar = (m4c) view;
            if (i != bn4Var.R) {
                m4cVar.setFixedSize(12);
                return;
            }
            m4cVar.setFixedSize(0);
            if (tL_exportedChatlistInvite == null || arrayList.isEmpty()) {
                m4cVar.setText(uo6.M0(2131750669, null));
                return;
            } else {
                m4cVar.setText(uo6.M0(2131750670, null));
                return;
            }
        }
        if (i2 == 3) {
            tm4 tm4Var = (tm4) view;
            String str3 = tL_exportedChatlistInvite == null ? null : tL_exportedChatlistInvite.url;
            TextView textView = tm4Var.n;
            q4b q4bVar = tm4Var.c;
            ImageView imageView = tm4Var.d;
            ac acVar = tm4Var.f;
            ac acVar2 = tm4Var.h;
            tm4Var.s = str3;
            if (str3 != null) {
                if (str3.startsWith("http://")) {
                    str3 = str3.substring(7);
                }
                if (str3.startsWith("https://")) {
                    str3 = str3.substring(8);
                }
            }
            q4bVar.l(str3, false);
            if (tm4Var.w != (str3 == null ? 0 : 1)) {
                ValueAnimator valueAnimator = tm4Var.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    tm4Var.x = null;
                }
                float f = str3 != null ? 1.0f : 0.0f;
                tm4Var.w = f;
                sm4 sm4Var = tm4Var.e;
                sm4Var.d = f;
                sm4Var.invalidate();
                acVar.setAlpha(tm4Var.w);
                acVar2.setAlpha(tm4Var.w);
                imageView.setAlpha(tm4Var.w);
                tm4Var.n.setAlpha(1.0f - tm4Var.w);
                q4bVar.setAlpha(tm4Var.w);
                tm4Var.b.setAlpha(1.0f - tm4Var.w);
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
                iw4 iw4Var = (iw4) view;
                if (iw4Var == bn4Var.S) {
                    bn4Var.S = null;
                }
                if (i == bn4Var.M) {
                    iw4Var.b(uo6.M0(2131748791, null), false);
                    iw4Var.a("", null);
                    return;
                }
                bn4Var.S = iw4Var;
                if (tL_exportedChatlistInvite != null && !arrayList.isEmpty()) {
                    bn4Var.r0(false);
                    return;
                } else {
                    iw4Var.b(uo6.M0(2131750676, null), false);
                    iw4Var.a("", null);
                    return;
                }
            }
            return;
        }
        ip5 ip5Var = (ip5) view;
        Long l = (Long) bn4Var.h.get(i - bn4Var.P);
        long longValue = l.longValue();
        if (longValue >= 0) {
            TLRPC.User b2 = bn4Var.getMessagesController().b2(l);
            str = b2 != null ? lvc.r(b2) : null;
            str2 = null;
            chat = b2;
        } else {
            TLRPC.Chat O0 = bn4Var.getMessagesController().O0(Long.valueOf(-longValue));
            if (O0 != null) {
                str = O0.title;
                if (O0.participants_count != 0) {
                    boolean V = fh2.V(O0);
                    int i3 = O0.participants_count;
                    if (V) {
                        str2 = uo6.H(',', "Subscribers", i3);
                        chat = O0;
                    } else {
                        str2 = uo6.H(',', "Members", i3);
                        chat = O0;
                    }
                } else if (fh2.V(O0)) {
                    str2 = uo6.N0("ChannelPublic");
                    chat = O0;
                } else {
                    str2 = uo6.N0("MegaPublic");
                    chat = O0;
                }
            } else {
                str = null;
                str2 = null;
                chat = O0;
            }
        }
        if (arrayList.contains(l)) {
            ip5Var.setForbiddenCheck(false);
            ip5Var.c(bn4Var.e.contains(l), false);
        } else {
            ip5Var.setForbiddenCheck(true);
            ip5Var.c(false, false);
            if (chat instanceof TLRPC.User) {
                str2 = ((TLRPC.User) chat).bot ? uo6.M0(2131750694, null) : uo6.M0(2131750662, null);
            } else if (chat instanceof TLRPC.Chat) {
                str2 = fh2.V(chat) ? uo6.M0(2131750692, null) : uo6.M0(2131750681, null);
            }
        }
        ip5Var.setTag(l);
        ip5Var.d(chat, str, str2);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        bn4 bn4Var = this.c;
        View view2 = null;
        if (i != 0) {
            if (i == 2) {
                view2 = new m4c(bn4Var.getParentActivity());
            } else if (i == 3) {
                View zm4Var = new zm4(this, bn4Var.getParentActivity(), bn4Var);
                zm4Var.setLayoutParams(new ho9(-1, -2));
                f8c.h(d7c.X5, null, zm4Var);
                view2 = zm4Var;
            } else if (i == 4) {
                View ip5Var = new ip5(bn4Var.getParentActivity(), 1, 0, false);
                f8c.h(d7c.X5, null, ip5Var);
                view = ip5Var;
            } else if (i == 5) {
                View iw4Var = new iw4(bn4Var.getParentActivity());
                f8c.h(d7c.X5, null, iw4Var);
                view = iw4Var;
            }
            return new en9(view2);
        }
        Activity parentActivity = bn4Var.getParentActivity();
        pm4 pm4Var = new pm4(parentActivity);
        yi9 yi9Var = new yi9(parentActivity);
        yi9Var.f(R.raw.folder_share, 90, 90, null);
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.d();
        yi9Var.setImportantForAccessibility(2);
        pm4Var.addView(yi9Var, eff.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
        f8b f8bVar = new f8b(parentActivity);
        pm4Var.a = f8bVar;
        f8c.X(f8bVar, d7c.v6, null);
        f8bVar.setTextSize(1, 14.0f);
        f8bVar.setGravity(17);
        f8bVar.setLines(2);
        pm4Var.addView(f8bVar, eff.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
        view = pm4Var;
        view2 = view;
        return new en9(view2);
    }
}
