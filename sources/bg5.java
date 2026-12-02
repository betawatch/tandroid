// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bg5 extends tb9 {
    public final Context c;
    public final /* synthetic */ cg5 d;

    public bg5(cg5 cg5Var, Context context) {
        this.d = cg5Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        cg5 cg5Var = this.d;
        return b == cg5Var.r || b == cg5Var.n || b == cg5Var.s || b == 0;
    }

    @Override // cc9
    public final int b() {
        cg5 cg5Var = this.d;
        if (cg5Var.e) {
            return 0;
        }
        return cg5Var.x;
    }

    @Override // cc9
    public final int d(int i) {
        cg5 cg5Var = this.d;
        if (i == cg5Var.n || i == cg5Var.s || i == cg5Var.r) {
            return 0;
        }
        if (i == cg5Var.w || i == cg5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        cg5 cg5Var = this.d;
        if (i2 == 0) {
            vrb vrbVar = (vrb) view;
            if (i == cg5Var.n) {
                vrbVar.b(ue6.M0(2131751719, null), true);
                return;
            } else if (i == cg5Var.s) {
                vrbVar.b(ue6.M0(2131745173, null), false);
                return;
            } else {
                if (i == cg5Var.r) {
                    vrbVar.b(ue6.M0(2131745737, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                wpb wpbVar = (wpb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = cg5Var.f;
                wpbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                wpbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        nqb nqbVar = (nqb) view;
        if (i == cg5Var.w) {
            nqbVar.setText("");
            return;
        }
        if (i == cg5Var.h) {
            TLRPC.Chat M0 = cg5Var.getMessagesController().M0(Long.valueOf(cg5Var.d));
            if (!ae2.T(M0) || M0.megagroup) {
                nqbVar.setText(ue6.M0(2131748654, null));
            } else {
                nqbVar.setText(ue6.M0(2131752350, null));
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout vrbVar = new vrb(context);
            cub.h(etb.d6, null, vrbVar);
            frameLayout = vrbVar;
        } else if (i != 1) {
            wpb wpbVar = new wpb(context);
            TextView textView = new TextView(context);
            wpbVar.a = textView;
            cub.X(textView, etb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ue6.a0 ? 5 : 3) | 16);
            wpbVar.addView(textView, vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            cub.h(etb.d6, null, wpbVar);
            frameLayout = wpbVar;
        } else {
            frameLayout = new nqb(context);
        }
        return new eb9(frameLayout);
    }
}
