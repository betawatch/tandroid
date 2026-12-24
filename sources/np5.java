// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class np5 extends to9 {
    public final Context c;
    public final /* synthetic */ op5 d;

    public np5(op5 op5Var, Context context) {
        this.d = op5Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        op5 op5Var = this.d;
        return b == op5Var.r || b == op5Var.n || b == op5Var.s || b == 0;
    }

    @Override // zo9
    public final int b() {
        op5 op5Var = this.d;
        if (op5Var.e) {
            return 0;
        }
        return op5Var.x;
    }

    @Override // zo9
    public final int d(int i) {
        op5 op5Var = this.d;
        if (i == op5Var.n || i == op5Var.s || i == op5Var.r) {
            return 0;
        }
        if (i == op5Var.w || i == op5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        op5 op5Var = this.d;
        if (i2 == 0) {
            b7c b7cVar = (b7c) view;
            if (i == op5Var.n) {
                b7cVar.b(xo6.M0(2131751685, null), true);
                return;
            } else if (i == op5Var.s) {
                b7cVar.b(xo6.M0(2131745011, null), false);
                return;
            } else {
                if (i == op5Var.r) {
                    b7cVar.b(xo6.M0(2131745581, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                b5c b5cVar = (b5c) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = op5Var.f;
                b5cVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                b5cVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        s5c s5cVar = (s5c) view;
        if (i == op5Var.w) {
            s5cVar.setText("");
            return;
        }
        if (i == op5Var.h) {
            TLRPC.Chat N0 = op5Var.getMessagesController().N0(Long.valueOf(op5Var.d));
            if (!hh2.T(N0) || N0.megagroup) {
                s5cVar.setText(xo6.M0(2131748547, null));
            } else {
                s5cVar.setText(xo6.M0(2131752317, null));
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout b7cVar = new b7c(context);
            n9c.h(l8c.X5, null, b7cVar);
            frameLayout = b7cVar;
        } else if (i != 1) {
            b5c b5cVar = new b5c(context);
            TextView textView = new TextView(context);
            b5cVar.a = textView;
            n9c.X(textView, l8c.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((xo6.a0 ? 5 : 3) | 16);
            b5cVar.addView(textView, mgf.d(-1, -2.0f, (xo6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            n9c.h(l8c.X5, null, b5cVar);
            frameLayout = b5cVar;
        } else {
            frameLayout = new s5c(context);
        }
        return new eo9(frameLayout);
    }
}
