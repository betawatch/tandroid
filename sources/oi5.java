// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oi5 extends gf9 {
    public final Context c;
    public final /* synthetic */ pi5 d;

    public oi5(pi5 pi5Var, Context context) {
        this.d = pi5Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        pi5 pi5Var = this.d;
        return b == pi5Var.r || b == pi5Var.n || b == pi5Var.s || b == 0;
    }

    @Override // mf9
    public final int b() {
        pi5 pi5Var = this.d;
        if (pi5Var.e) {
            return 0;
        }
        return pi5Var.x;
    }

    @Override // mf9
    public final int d(int i) {
        pi5 pi5Var = this.d;
        if (i == pi5Var.n || i == pi5Var.s || i == pi5Var.r) {
            return 0;
        }
        if (i == pi5Var.w || i == pi5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        pi5 pi5Var = this.d;
        if (i2 == 0) {
            evb evbVar = (evb) view;
            if (i == pi5Var.n) {
                evbVar.b(kh6.M0(2131751720, null), true);
                return;
            } else if (i == pi5Var.s) {
                evbVar.b(kh6.M0(2131745122, null), false);
                return;
            } else {
                if (i == pi5Var.r) {
                    evbVar.b(kh6.M0(2131745686, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ftb ftbVar = (ftb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = pi5Var.f;
                ftbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                ftbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        wtb wtbVar = (wtb) view;
        if (i == pi5Var.w) {
            wtbVar.setText("");
            return;
        }
        if (i == pi5Var.h) {
            TLRPC.Chat M0 = pi5Var.getMessagesController().M0(Long.valueOf(pi5Var.d));
            if (!we2.T(M0) || M0.megagroup) {
                wtbVar.setText(kh6.M0(2131748646, null));
            } else {
                wtbVar.setText(kh6.M0(2131752351, null));
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout evbVar = new evb(context);
            lxb.h(nwb.d6, null, evbVar);
            frameLayout = evbVar;
        } else if (i != 1) {
            ftb ftbVar = new ftb(context);
            TextView textView = new TextView(context);
            ftbVar.a = textView;
            lxb.X(textView, nwb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((kh6.a0 ? 5 : 3) | 16);
            ftbVar.addView(textView, k1f.d(-1, -2.0f, (kh6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            lxb.h(nwb.d6, null, ftbVar);
            frameLayout = ftbVar;
        } else {
            frameLayout = new wtb(context);
        }
        return new re9(frameLayout);
    }
}
