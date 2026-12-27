// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cp5 extends on9 {
    public final Context c;
    public final /* synthetic */ dp5 d;

    public cp5(dp5 dp5Var, Context context) {
        this.d = dp5Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int b = qo9Var.b();
        dp5 dp5Var = this.d;
        return b == dp5Var.r || b == dp5Var.n || b == dp5Var.s || b == 0;
    }

    @Override // un9
    public final int b() {
        dp5 dp5Var = this.d;
        if (dp5Var.e) {
            return 0;
        }
        return dp5Var.x;
    }

    @Override // un9
    public final int d(int i) {
        dp5 dp5Var = this.d;
        if (i == dp5Var.n || i == dp5Var.s || i == dp5Var.r) {
            return 0;
        }
        if (i == dp5Var.w || i == dp5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        dp5 dp5Var = this.d;
        if (i2 == 0) {
            wod wodVar = (wod) view;
            if (i == dp5Var.n) {
                wodVar.b(oo6.M0(2131751685, null), true);
                return;
            } else if (i == dp5Var.s) {
                wodVar.b(oo6.M0(2131745014, null), false);
                return;
            } else {
                if (i == dp5Var.r) {
                    wodVar.b(oo6.M0(2131745584, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                xmd xmdVar = (xmd) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = dp5Var.f;
                xmdVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                xmdVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        ond ondVar = (ond) view;
        if (i == dp5Var.w) {
            ondVar.setText("");
            return;
        }
        if (i == dp5Var.h) {
            TLRPC.Chat O0 = dp5Var.getMessagesController().O0(Long.valueOf(dp5Var.d));
            if (!xg2.T(O0) || O0.megagroup) {
                ondVar.setText(oo6.M0(2131748550, null));
            } else {
                ondVar.setText(oo6.M0(2131752317, null));
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout wodVar = new wod(context);
            hrd.h(fqd.X5, null, wodVar);
            frameLayout = wodVar;
        } else if (i != 1) {
            xmd xmdVar = new xmd(context);
            TextView textView = new TextView(context);
            xmdVar.a = textView;
            hrd.X(textView, fqd.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((oo6.a0 ? 5 : 3) | 16);
            xmdVar.addView(textView, hyg.d(-1, -2.0f, (oo6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            hrd.h(fqd.X5, null, xmdVar);
            frameLayout = xmdVar;
        } else {
            frameLayout = new ond(context);
        }
        return new zm9(frameLayout);
    }
}
