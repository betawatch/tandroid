// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qe2 extends to9 {
    public final Context c;
    public final /* synthetic */ te2 d;

    public qe2(te2 te2Var, Context context) {
        this.d = te2Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 2;
    }

    @Override // zo9
    public final int b() {
        te2 te2Var = this.d;
        if (!te2Var.x || te2Var.y) {
            return te2Var.Q;
        }
        return 0;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        te2 te2Var = this.d;
        if (i == te2Var.J || i == te2Var.M) {
            return 2;
        }
        if (i < te2Var.K || i >= te2Var.L) {
            return i == te2Var.O ? 4 : 1;
        }
        return 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        te2 te2Var = this.d;
        boolean z = te2Var.s;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            yw6 yw6Var = (yw6) view;
            yw6Var.setTag(Integer.valueOf(i));
            TLRPC.Chat chat = (TLRPC.Chat) te2Var.w.get(i - te2Var.K);
            String K = hh2.K(chat, false);
            yw6Var.c(chat, null, TextUtils.isEmpty(K) ? null : y50.i("@", K), (i == te2Var.L - 1 && te2Var.h.linked_chat_id == 0) ? false : true);
            return;
        }
        if (i2 == 1) {
            s5c s5cVar = (s5c) view;
            if (i == te2Var.P) {
                s5cVar.setText(xo6.M0(2131752228, null));
                return;
            } else {
                if (i == te2Var.N) {
                    if (z) {
                        s5cVar.setText(xo6.M0(2131751310, null));
                        return;
                    } else {
                        s5cVar.setText(xo6.M0(2131751306, null));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 2) {
            vw6 vw6Var = (vw6) view;
            if (!z) {
                int i3 = l8c.j7;
                vw6Var.a(i3, i3);
                vw6Var.b(R.drawable.msg_remove, 5, xo6.M0(2131751296, null), false);
            } else if (te2Var.h.linked_chat_id == 0) {
                vw6Var.a(l8c.p6, l8c.o6);
                vw6Var.b(R.drawable.msg_groups, 5, xo6.M0(2131751308, null), true);
            } else {
                int i4 = l8c.j7;
                vw6Var.a(i4, i4);
                vw6Var.b(R.drawable.msg_remove, 5, xo6.M0(2131751294, null), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout yw6Var;
        te2 te2Var = this.d;
        boolean z = te2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                yw6Var = new s5c(context);
            } else if (i == 2) {
                yw6Var = new vw6(context, null);
            } else if (i != 4) {
                ne2 ne2Var = new ne2(context);
                me2 me2Var = new me2(context);
                me2Var.c = hwc.w0;
                me2Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                me2Var.setOrientation(1);
                yg0 yg0Var = new yg0(context);
                me2Var.a = yg0Var;
                ho6 ho6Var = new ho6(yg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", cn.M(104.0f), cn.M(104.0f));
                me2Var.b = ho6Var;
                yg0Var.setImageDrawable(ho6Var);
                me2Var.addView(yg0Var, mgf.t(j38.o1, j38.o1, 49, 0, 2, 0, 0));
                ne2Var.addView(me2Var, mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                n9c.X(textView, l8c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (z) {
                    TLRPC.ChatFull chatFull = te2Var.h;
                    if (chatFull == null || chatFull.linked_chat_id == 0) {
                        textView.setText(xo6.M0(2131751309, null));
                    } else {
                        TLRPC.Chat N0 = te2Var.getMessagesController().N0(Long.valueOf(te2Var.h.linked_chat_id));
                        if (N0 != null) {
                            dg9.r("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{N0.title}, textView);
                        }
                    }
                } else {
                    TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(te2Var.h.linked_chat_id));
                    if (N02 != null) {
                        dg9.r("DiscussionGroupHelp", null, 2131751307, new Object[]{N02.title}, textView);
                    }
                }
                ne2Var.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                ne2Var.setTag(-33024);
                yw6Var = ne2Var;
            } else {
                TLRPC.Chat chat = z ? (TLRPC.Chat) te2Var.w.get(0) : te2Var.f;
                pe2 pe2Var = new pe2(this, context, chat, chat);
                te2Var.H = pe2Var;
                yw6Var = pe2Var;
            }
        } else {
            yw6Var = new yw6(6, 2, null, this.c, false);
        }
        return new eo9(yw6Var);
    }
}
