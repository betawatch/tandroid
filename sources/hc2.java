// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hc2 extends xe9 {
    public final Context c;
    public final /* synthetic */ kc2 d;

    public hc2(kc2 kc2Var, Context context) {
        this.d = kc2Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 2;
    }

    @Override // df9
    public final int b() {
        kc2 kc2Var = this.d;
        if (!kc2Var.x || kc2Var.y) {
            return kc2Var.N;
        }
        return 0;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        kc2 kc2Var = this.d;
        if (i == kc2Var.G || i == kc2Var.J) {
            return 2;
        }
        if (i < kc2Var.H || i >= kc2Var.I) {
            return i == kc2Var.L ? 4 : 1;
        }
        return 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        kc2 kc2Var = this.d;
        boolean z = kc2Var.s;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            ip6 ip6Var = (ip6) view;
            ip6Var.setTag(Integer.valueOf(i));
            TLRPC.Chat chat = (TLRPC.Chat) kc2Var.w.get(i - kc2Var.H);
            String K = ve2.K(chat, false);
            ip6Var.c(chat, null, TextUtils.isEmpty(K) ? null : j10.i("@", K), (i == kc2Var.I - 1 && kc2Var.h.linked_chat_id == 0) ? false : true);
            return;
        }
        if (i2 == 1) {
            rtb rtbVar = (rtb) view;
            if (i == kc2Var.M) {
                rtbVar.setText(jh6.M0(2131752263, null));
                return;
            } else {
                if (i == kc2Var.K) {
                    if (z) {
                        rtbVar.setText(jh6.M0(2131751346, null));
                        return;
                    } else {
                        rtbVar.setText(jh6.M0(2131751342, null));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 2) {
            fp6 fp6Var = (fp6) view;
            if (!z) {
                int i3 = jwb.p7;
                fp6Var.a(i3, i3);
                fp6Var.b(R.drawable.msg_remove, 5, jh6.M0(2131751332, null), false);
            } else if (kc2Var.h.linked_chat_id == 0) {
                fp6Var.a(jwb.v6, jwb.u6);
                fp6Var.b(R.drawable.msg_groups, 5, jh6.M0(2131751344, null), true);
            } else {
                int i4 = jwb.p7;
                fp6Var.a(i4, i4);
                fp6Var.b(R.drawable.msg_remove, 5, jh6.M0(2131751330, null), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout ip6Var;
        kc2 kc2Var = this.d;
        boolean z = kc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ip6Var = new rtb(context);
            } else if (i == 2) {
                ip6Var = new fp6(context, null);
            } else if (i != 4) {
                ec2 ec2Var = new ec2(context);
                dc2 dc2Var = new dc2(context);
                dc2Var.c = djc.t0;
                dc2Var.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
                dc2Var.setOrientation(1);
                lf0 lf0Var = new lf0(context);
                dc2Var.a = lf0Var;
                tg6 tg6Var = new tg6(lf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", am.M(104.0f), am.M(104.0f));
                dc2Var.b = tg6Var;
                lf0Var.setImageDrawable(tg6Var);
                dc2Var.addView(lf0Var, b1f.t(ru7.o1, ru7.o1, 49, 0, 2, 0, 0));
                ec2Var.addView(dc2Var, b1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                hxb.X(textView, jwb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (z) {
                    TLRPC.ChatFull chatFull = kc2Var.h;
                    if (chatFull == null || chatFull.linked_chat_id == 0) {
                        textView.setText(jh6.M0(2131751345, null));
                    } else {
                        TLRPC.Chat M0 = kc2Var.getMessagesController().M0(Long.valueOf(kc2Var.h.linked_chat_id));
                        if (M0 != null) {
                            gp9.r("DiscussionChannelGroupSetHelp2", null, 2131751347, new Object[]{M0.title}, textView);
                        }
                    }
                } else {
                    TLRPC.Chat M02 = kc2Var.getMessagesController().M0(Long.valueOf(kc2Var.h.linked_chat_id));
                    if (M02 != null) {
                        gp9.r("DiscussionGroupHelp", null, 2131751343, new Object[]{M02.title}, textView);
                    }
                }
                ec2Var.addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                ec2Var.setTag(-33024);
                ip6Var = ec2Var;
            } else {
                TLRPC.Chat chat = z ? (TLRPC.Chat) kc2Var.w.get(0) : kc2Var.f;
                gc2 gc2Var = new gc2(this, context, chat, chat);
                kc2Var.E = gc2Var;
                ip6Var = gc2Var;
            }
        } else {
            ip6Var = new ip6(this.c, 6, 2, false, null);
        }
        return new ie9(ip6Var);
    }
}
