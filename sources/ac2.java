// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ac2 extends lc9 {
    public final Context c;
    public final /* synthetic */ dc2 d;

    public ac2(dc2 dc2Var, Context context) {
        this.d = dc2Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 2;
    }

    @Override // sc9
    public final int b() {
        dc2 dc2Var = this.d;
        if (!dc2Var.x || dc2Var.y) {
            return dc2Var.N;
        }
        return 0;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        dc2 dc2Var = this.d;
        if (i == dc2Var.G || i == dc2Var.J) {
            return 2;
        }
        if (i < dc2Var.H || i >= dc2Var.I) {
            return i == dc2Var.L ? 4 : 1;
        }
        return 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        dc2 dc2Var = this.d;
        boolean z = dc2Var.s;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            mn6 mn6Var = (mn6) view;
            mn6Var.setTag(Integer.valueOf(i));
            TLRPC.Chat chat = (TLRPC.Chat) dc2Var.w.get(i - dc2Var.H);
            String K = oe2.K(chat, false);
            mn6Var.c(chat, null, TextUtils.isEmpty(K) ? null : a10.i("@", K), (i == dc2Var.I - 1 && dc2Var.h.linked_chat_id == 0) ? false : true);
            return;
        }
        if (i2 == 1) {
            grb grbVar = (grb) view;
            if (i == dc2Var.M) {
                grbVar.setText(qf6.M0(2131752261, null));
                return;
            } else {
                if (i == dc2Var.K) {
                    if (z) {
                        grbVar.setText(qf6.M0(2131751344, null));
                        return;
                    } else {
                        grbVar.setText(qf6.M0(2131751340, null));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 2) {
            jn6 jn6Var = (jn6) view;
            if (!z) {
                int i3 = wtb.p7;
                jn6Var.a(i3, i3);
                jn6Var.b(R.drawable.msg_remove, 5, qf6.M0(2131751330, null), false);
            } else if (dc2Var.h.linked_chat_id == 0) {
                jn6Var.a(wtb.v6, wtb.u6);
                jn6Var.b(R.drawable.msg_groups, 5, qf6.M0(2131751342, null), true);
            } else {
                int i4 = wtb.p7;
                jn6Var.a(i4, i4);
                jn6Var.b(R.drawable.msg_remove, 5, qf6.M0(2131751328, null), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout mn6Var;
        dc2 dc2Var = this.d;
        boolean z = dc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                mn6Var = new grb(context);
            } else if (i == 2) {
                mn6Var = new jn6(context);
            } else if (i != 4) {
                wb2 wb2Var = new wb2(context);
                vb2 vb2Var = new vb2(context);
                vb2Var.c = ygc.t0;
                vb2Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                vb2Var.setOrientation(1);
                bf0 bf0Var = new bf0(context);
                vb2Var.a = bf0Var;
                af6 af6Var = new af6(bf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", pl.M(104.0f), pl.M(104.0f));
                vb2Var.b = af6Var;
                bf0Var.setImageDrawable(af6Var);
                vb2Var.addView(bf0Var, sye.t(es7.o1, es7.o1, 49, 0, 2, 0, 0));
                wb2Var.addView(vb2Var, sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                uub.X(textView, wtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (z) {
                    TLRPC.ChatFull chatFull = dc2Var.h;
                    if (chatFull == null || chatFull.linked_chat_id == 0) {
                        textView.setText(qf6.M0(2131751343, null));
                    } else {
                        TLRPC.Chat M0 = dc2Var.getMessagesController().M0(Long.valueOf(dc2Var.h.linked_chat_id));
                        if (M0 != null) {
                            ep9.q("DiscussionChannelGroupSetHelp2", null, 2131751345, new Object[]{M0.title}, textView);
                        }
                    }
                } else {
                    TLRPC.Chat M02 = dc2Var.getMessagesController().M0(Long.valueOf(dc2Var.h.linked_chat_id));
                    if (M02 != null) {
                        ep9.q("DiscussionGroupHelp", null, 2131751341, new Object[]{M02.title}, textView);
                    }
                }
                wb2Var.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                wb2Var.setTag(-33024);
                mn6Var = wb2Var;
            } else {
                TLRPC.Chat chat = z ? (TLRPC.Chat) dc2Var.w.get(0) : dc2Var.f;
                zb2 zb2Var = new zb2(this, context, chat, chat);
                dc2Var.E = zb2Var;
                mn6Var = zb2Var;
            }
        } else {
            mn6Var = new mn6(this.c, 6, 2, false, null);
        }
        return new wb9(mn6Var);
    }
}
