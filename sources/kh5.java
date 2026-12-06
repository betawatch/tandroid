// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kh5 extends be9 {
    public final Context c;
    public final /* synthetic */ lh5 d;

    public kh5(lh5 lh5Var, Context context) {
        this.d = lh5Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        lh5 lh5Var = this.d;
        return b == lh5Var.r || b == lh5Var.n || b == lh5Var.s || b == 0;
    }

    @Override // ie9
    public final int b() {
        lh5 lh5Var = this.d;
        if (lh5Var.e) {
            return 0;
        }
        return lh5Var.x;
    }

    @Override // ie9
    public final int d(int i) {
        lh5 lh5Var = this.d;
        if (i == lh5Var.n || i == lh5Var.s || i == lh5Var.r) {
            return 0;
        }
        if (i == lh5Var.w || i == lh5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        lh5 lh5Var = this.d;
        if (i2 == 0) {
            iub iubVar = (iub) view;
            if (i == lh5Var.n) {
                iubVar.b(fg6.M0(2131751720, null), true);
                return;
            } else if (i == lh5Var.s) {
                iubVar.b(fg6.M0(2131745131, null), false);
                return;
            } else {
                if (i == lh5Var.r) {
                    iubVar.b(fg6.M0(2131745695, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                jsb jsbVar = (jsb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = lh5Var.f;
                jsbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                jsbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        atb atbVar = (atb) view;
        if (i == lh5Var.w) {
            atbVar.setText("");
            return;
        }
        if (i == lh5Var.h) {
            TLRPC.Chat M0 = lh5Var.getMessagesController().M0(Long.valueOf(lh5Var.d));
            if (!se2.T(M0) || M0.megagroup) {
                atbVar.setText(fg6.M0(2131748655, null));
            } else {
                atbVar.setText(fg6.M0(2131752351, null));
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout iubVar = new iub(context);
            qwb.h(svb.d6, null, iubVar);
            frameLayout = iubVar;
        } else if (i != 1) {
            jsb jsbVar = new jsb(context);
            TextView textView = new TextView(context);
            jsbVar.a = textView;
            qwb.X(textView, svb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((fg6.a0 ? 5 : 3) | 16);
            jsbVar.addView(textView, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            qwb.h(svb.d6, null, jsbVar);
            frameLayout = jsbVar;
        } else {
            frameLayout = new atb(context);
        }
        return new md9(frameLayout);
    }
}
