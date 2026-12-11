// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ni5 extends xe9 {
    public final Context c;
    public final /* synthetic */ oi5 d;

    public ni5(oi5 oi5Var, Context context) {
        this.d = oi5Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        oi5 oi5Var = this.d;
        return b == oi5Var.r || b == oi5Var.n || b == oi5Var.s || b == 0;
    }

    @Override // df9
    public final int b() {
        oi5 oi5Var = this.d;
        if (oi5Var.e) {
            return 0;
        }
        return oi5Var.x;
    }

    @Override // df9
    public final int d(int i) {
        oi5 oi5Var = this.d;
        if (i == oi5Var.n || i == oi5Var.s || i == oi5Var.r) {
            return 0;
        }
        if (i == oi5Var.w || i == oi5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        oi5 oi5Var = this.d;
        if (i2 == 0) {
            avb avbVar = (avb) view;
            if (i == oi5Var.n) {
                avbVar.b(jh6.M0(2131751721, null), true);
                return;
            } else if (i == oi5Var.s) {
                avbVar.b(jh6.M0(2131745108, null), false);
                return;
            } else {
                if (i == oi5Var.r) {
                    avbVar.b(jh6.M0(2131745678, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                atb atbVar = (atb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = oi5Var.f;
                atbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                atbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        rtb rtbVar = (rtb) view;
        if (i == oi5Var.w) {
            rtbVar.setText("");
            return;
        }
        if (i == oi5Var.h) {
            TLRPC.Chat M0 = oi5Var.getMessagesController().M0(Long.valueOf(oi5Var.d));
            if (!ve2.T(M0) || M0.megagroup) {
                rtbVar.setText(jh6.M0(2131748638, null));
            } else {
                rtbVar.setText(jh6.M0(2131752352, null));
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout avbVar = new avb(context);
            hxb.h(jwb.d6, null, avbVar);
            frameLayout = avbVar;
        } else if (i != 1) {
            atb atbVar = new atb(context);
            TextView textView = new TextView(context);
            atbVar.a = textView;
            hxb.X(textView, jwb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((jh6.a0 ? 5 : 3) | 16);
            atbVar.addView(textView, b1f.d(-1, -2.0f, (jh6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            hxb.h(jwb.d6, null, atbVar);
            frameLayout = atbVar;
        } else {
            frameLayout = new rtb(context);
        }
        return new ie9(frameLayout);
    }
}
