// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cg5 extends sb9 {
    public final Context c;
    public final /* synthetic */ dg5 d;

    public cg5(dg5 dg5Var, Context context) {
        this.d = dg5Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        dg5 dg5Var = this.d;
        return b == dg5Var.r || b == dg5Var.n || b == dg5Var.s || b == 0;
    }

    @Override // bc9
    public final int b() {
        dg5 dg5Var = this.d;
        if (dg5Var.e) {
            return 0;
        }
        return dg5Var.x;
    }

    @Override // bc9
    public final int d(int i) {
        dg5 dg5Var = this.d;
        if (i == dg5Var.n || i == dg5Var.s || i == dg5Var.r) {
            return 0;
        }
        if (i == dg5Var.w || i == dg5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        dg5 dg5Var = this.d;
        if (i2 == 0) {
            trb trbVar = (trb) view;
            if (i == dg5Var.n) {
                trbVar.b(ve6.M0(2131751719, null), true);
                return;
            } else if (i == dg5Var.s) {
                trbVar.b(ve6.M0(2131745178, null), false);
                return;
            } else {
                if (i == dg5Var.r) {
                    trbVar.b(ve6.M0(2131745742, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                upb upbVar = (upb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = dg5Var.f;
                upbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                upbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        lqb lqbVar = (lqb) view;
        if (i == dg5Var.w) {
            lqbVar.setText("");
            return;
        }
        if (i == dg5Var.h) {
            TLRPC.Chat M0 = dg5Var.getMessagesController().M0(Long.valueOf(dg5Var.d));
            if (!ae2.T(M0) || M0.megagroup) {
                lqbVar.setText(ve6.M0(2131748657, null));
            } else {
                lqbVar.setText(ve6.M0(2131752350, null));
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout trbVar = new trb(context);
            aub.h(ctb.d6, null, trbVar);
            frameLayout = trbVar;
        } else if (i != 1) {
            upb upbVar = new upb(context);
            TextView textView = new TextView(context);
            upbVar.a = textView;
            aub.X(textView, ctb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ve6.a0 ? 5 : 3) | 16);
            upbVar.addView(textView, uxe.d(-1, -2.0f, (ve6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            aub.h(ctb.d6, null, upbVar);
            frameLayout = upbVar;
        } else {
            frameLayout = new lqb(context);
        }
        return new db9(frameLayout);
    }
}
