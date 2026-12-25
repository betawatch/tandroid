// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pe2 extends tn9 {
    public final Context c;
    public final /* synthetic */ se2 d;

    public pe2(se2 se2Var, Context context) {
        this.d = se2Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 2;
    }

    @Override // zn9
    public final int b() {
        se2 se2Var = this.d;
        if (!se2Var.x || se2Var.y) {
            return se2Var.Q;
        }
        return 0;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        se2 se2Var = this.d;
        if (i == se2Var.J || i == se2Var.M) {
            return 2;
        }
        if (i < se2Var.K || i >= se2Var.L) {
            return i == se2Var.O ? 4 : 1;
        }
        return 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        se2 se2Var = this.d;
        boolean z = se2Var.s;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            ww6 ww6Var = (ww6) view;
            ww6Var.setTag(Integer.valueOf(i));
            TLRPC.Chat chat = (TLRPC.Chat) se2Var.w.get(i - se2Var.K);
            String K = fh2.K(chat, false);
            ww6Var.c(chat, null, TextUtils.isEmpty(K) ? null : y50.i("@", K), (i == se2Var.L - 1 && se2Var.h.linked_chat_id == 0) ? false : true);
            return;
        }
        if (i2 == 1) {
            m4c m4cVar = (m4c) view;
            if (i == se2Var.P) {
                m4cVar.setText(uo6.M0(2131752228, null));
                return;
            } else {
                if (i == se2Var.N) {
                    if (z) {
                        m4cVar.setText(uo6.M0(2131751310, null));
                        return;
                    } else {
                        m4cVar.setText(uo6.M0(2131751306, null));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 2) {
            sw6 sw6Var = (sw6) view;
            if (!z) {
                int i3 = d7c.j7;
                sw6Var.a(i3, i3);
                sw6Var.b(R.drawable.msg_remove, 5, uo6.M0(2131751296, null), false);
            } else if (se2Var.h.linked_chat_id == 0) {
                sw6Var.a(d7c.p6, d7c.o6);
                sw6Var.b(R.drawable.msg_groups, 5, uo6.M0(2131751308, null), true);
            } else {
                int i4 = d7c.j7;
                sw6Var.a(i4, i4);
                sw6Var.b(R.drawable.msg_remove, 5, uo6.M0(2131751294, null), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout ww6Var;
        se2 se2Var = this.d;
        boolean z = se2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ww6Var = new m4c(context);
            } else if (i == 2) {
                ww6Var = new sw6(context, null);
            } else if (i != 4) {
                me2 me2Var = new me2(context);
                le2 le2Var = new le2(context);
                le2Var.c = yuc.w0;
                le2Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                le2Var.setOrientation(1);
                yg0 yg0Var = new yg0(context);
                le2Var.a = yg0Var;
                eo6 eo6Var = new eo6(yg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", cn.M(104.0f), cn.M(104.0f));
                le2Var.b = eo6Var;
                yg0Var.setImageDrawable(eo6Var);
                le2Var.addView(yg0Var, eff.t(v28.o1, v28.o1, 49, 0, 2, 0, 0));
                me2Var.addView(le2Var, eff.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                f8c.X(textView, d7c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (z) {
                    TLRPC.ChatFull chatFull = se2Var.h;
                    if (chatFull == null || chatFull.linked_chat_id == 0) {
                        textView.setText(uo6.M0(2131751309, null));
                    } else {
                        TLRPC.Chat O0 = se2Var.getMessagesController().O0(Long.valueOf(se2Var.h.linked_chat_id));
                        if (O0 != null) {
                            hd9.q("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView);
                        }
                    }
                } else {
                    TLRPC.Chat O02 = se2Var.getMessagesController().O0(Long.valueOf(se2Var.h.linked_chat_id));
                    if (O02 != null) {
                        hd9.q("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView);
                    }
                }
                me2Var.addView(textView, eff.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                me2Var.setTag(-33024);
                ww6Var = me2Var;
            } else {
                TLRPC.Chat chat = z ? (TLRPC.Chat) se2Var.w.get(0) : se2Var.f;
                oe2 oe2Var = new oe2(this, context, chat, chat);
                se2Var.H = oe2Var;
                ww6Var = oe2Var;
            }
        } else {
            ww6Var = new ww6(6, 2, null, this.c, false);
        }
        return new en9(ww6Var);
    }
}
