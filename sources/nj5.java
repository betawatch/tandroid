// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nj5 extends fg9 {
    public final Context c;
    public final /* synthetic */ oj5 d;

    public nj5(oj5 oj5Var, Context context) {
        this.d = oj5Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        oj5 oj5Var = this.d;
        return b == oj5Var.r || b == oj5Var.n || b == oj5Var.s || b == 0;
    }

    @Override // lg9
    public final int b() {
        oj5 oj5Var = this.d;
        if (oj5Var.e) {
            return 0;
        }
        return oj5Var.x;
    }

    @Override // lg9
    public final int d(int i) {
        oj5 oj5Var = this.d;
        if (i == oj5Var.n || i == oj5Var.s || i == oj5Var.r) {
            return 0;
        }
        if (i == oj5Var.w || i == oj5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        oj5 oj5Var = this.d;
        if (i2 == 0) {
            ywb ywbVar = (ywb) view;
            if (i == oj5Var.n) {
                ywbVar.b(ki6.M0(2131751721, null), true);
                return;
            } else if (i == oj5Var.s) {
                ywbVar.b(ki6.M0(2131745092, null), false);
                return;
            } else {
                if (i == oj5Var.r) {
                    ywbVar.b(ki6.M0(2131745662, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                zub zubVar = (zub) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = oj5Var.f;
                zubVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                zubVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        qvb qvbVar = (qvb) view;
        if (i == oj5Var.w) {
            qvbVar.setText("");
            return;
        }
        if (i == oj5Var.h) {
            TLRPC.Chat M0 = oj5Var.getMessagesController().M0(Long.valueOf(oj5Var.d));
            if (!bf2.T(M0) || M0.megagroup) {
                qvbVar.setText(ki6.M0(2131748629, null));
            } else {
                qvbVar.setText(ki6.M0(2131752352, null));
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout ywbVar = new ywb(context);
            izb.h(gyb.X5, null, ywbVar);
            frameLayout = ywbVar;
        } else if (i != 1) {
            zub zubVar = new zub(context);
            TextView textView = new TextView(context);
            zubVar.a = textView;
            izb.X(textView, gyb.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ki6.a0 ? 5 : 3) | 16);
            zubVar.addView(textView, l3f.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            izb.h(gyb.X5, null, zubVar);
            frameLayout = zubVar;
        } else {
            frameLayout = new qvb(context);
        }
        return new qf9(frameLayout);
    }
}
