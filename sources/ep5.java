// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ep5 extends no9 {
    public final Context c;
    public final /* synthetic */ fp5 d;

    public ep5(fp5 fp5Var, Context context) {
        this.d = fp5Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        fp5 fp5Var = this.d;
        return b == fp5Var.r || b == fp5Var.n || b == fp5Var.s || b == 0;
    }

    @Override // to9
    public final int b() {
        fp5 fp5Var = this.d;
        if (fp5Var.e) {
            return 0;
        }
        return fp5Var.x;
    }

    @Override // to9
    public final int d(int i) {
        fp5 fp5Var = this.d;
        if (i == fp5Var.n || i == fp5Var.s || i == fp5Var.r) {
            return 0;
        }
        if (i == fp5Var.w || i == fp5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        fp5 fp5Var = this.d;
        if (i2 == 0) {
            fqd fqdVar = (fqd) view;
            if (i == fp5Var.n) {
                fqdVar.b(qo6.M0(2131751685, null), true);
                return;
            } else if (i == fp5Var.s) {
                fqdVar.b(qo6.M0(2131745014, null), false);
                return;
            } else {
                if (i == fp5Var.r) {
                    fqdVar.b(qo6.M0(2131745584, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                god godVar = (god) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = fp5Var.f;
                godVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                godVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        xod xodVar = (xod) view;
        if (i == fp5Var.w) {
            xodVar.setText("");
            return;
        }
        if (i == fp5Var.h) {
            TLRPC.Chat O0 = fp5Var.getMessagesController().O0(Long.valueOf(fp5Var.d));
            if (!yg2.T(O0) || O0.megagroup) {
                xodVar.setText(qo6.M0(2131748550, null));
            } else {
                xodVar.setText(qo6.M0(2131752317, null));
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout fqdVar = new fqd(context);
            qsd.h(ord.X5, null, fqdVar);
            frameLayout = fqdVar;
        } else if (i != 1) {
            god godVar = new god(context);
            TextView textView = new TextView(context);
            godVar.a = textView;
            qsd.X(textView, ord.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((qo6.a0 ? 5 : 3) | 16);
            godVar.addView(textView, tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            qsd.h(ord.X5, null, godVar);
            frameLayout = godVar;
        } else {
            frameLayout = new xod(context);
        }
        return new yn9(frameLayout);
    }
}
