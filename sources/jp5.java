// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jp5 extends tn9 {
    public final Context c;
    public final /* synthetic */ kp5 d;

    public jp5(kp5 kp5Var, Context context) {
        this.d = kp5Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        kp5 kp5Var = this.d;
        return b == kp5Var.r || b == kp5Var.n || b == kp5Var.s || b == 0;
    }

    @Override // zn9
    public final int b() {
        kp5 kp5Var = this.d;
        if (kp5Var.e) {
            return 0;
        }
        return kp5Var.x;
    }

    @Override // zn9
    public final int d(int i) {
        kp5 kp5Var = this.d;
        if (i == kp5Var.n || i == kp5Var.s || i == kp5Var.r) {
            return 0;
        }
        if (i == kp5Var.w || i == kp5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        kp5 kp5Var = this.d;
        if (i2 == 0) {
            u5c u5cVar = (u5c) view;
            if (i == kp5Var.n) {
                u5cVar.b(uo6.M0(2131751685, null), true);
                return;
            } else if (i == kp5Var.s) {
                u5cVar.b(uo6.M0(2131745014, null), false);
                return;
            } else {
                if (i == kp5Var.r) {
                    u5cVar.b(uo6.M0(2131745584, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                v3c v3cVar = (v3c) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = kp5Var.f;
                v3cVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                v3cVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        m4c m4cVar = (m4c) view;
        if (i == kp5Var.w) {
            m4cVar.setText("");
            return;
        }
        if (i == kp5Var.h) {
            TLRPC.Chat O0 = kp5Var.getMessagesController().O0(Long.valueOf(kp5Var.d));
            if (!fh2.T(O0) || O0.megagroup) {
                m4cVar.setText(uo6.M0(2131748550, null));
            } else {
                m4cVar.setText(uo6.M0(2131752317, null));
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout u5cVar = new u5c(context);
            f8c.h(d7c.X5, null, u5cVar);
            frameLayout = u5cVar;
        } else if (i != 1) {
            v3c v3cVar = new v3c(context);
            TextView textView = new TextView(context);
            v3cVar.a = textView;
            f8c.X(textView, d7c.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((uo6.a0 ? 5 : 3) | 16);
            v3cVar.addView(textView, eff.d(-1, -2.0f, (uo6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            f8c.h(d7c.X5, null, v3cVar);
            frameLayout = v3cVar;
        } else {
            frameLayout = new m4c(context);
        }
        return new en9(frameLayout);
    }
}
