// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eh5 extends sd9 {
    public final Context c;
    public final /* synthetic */ fh5 d;

    public eh5(fh5 fh5Var, Context context) {
        this.d = fh5Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        fh5 fh5Var = this.d;
        return b == fh5Var.r || b == fh5Var.n || b == fh5Var.s || b == 0;
    }

    @Override // yd9
    public final int b() {
        fh5 fh5Var = this.d;
        if (fh5Var.e) {
            return 0;
        }
        return fh5Var.x;
    }

    @Override // yd9
    public final int d(int i) {
        fh5 fh5Var = this.d;
        if (i == fh5Var.n || i == fh5Var.s || i == fh5Var.r) {
            return 0;
        }
        if (i == fh5Var.w || i == fh5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        fh5 fh5Var = this.d;
        if (i2 == 0) {
            bub bubVar = (bub) view;
            if (i == fh5Var.n) {
                bubVar.b(ag6.M0(2131751719, null), true);
                return;
            } else if (i == fh5Var.s) {
                bubVar.b(ag6.M0(2131745130, null), false);
                return;
            } else {
                if (i == fh5Var.r) {
                    bubVar.b(ag6.M0(2131745694, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                csb csbVar = (csb) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = fh5Var.f;
                csbVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                csbVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        tsb tsbVar = (tsb) view;
        if (i == fh5Var.w) {
            tsbVar.setText("");
            return;
        }
        if (i == fh5Var.h) {
            TLRPC.Chat M0 = fh5Var.getMessagesController().M0(Long.valueOf(fh5Var.d));
            if (!ne2.T(M0) || M0.megagroup) {
                tsbVar.setText(ag6.M0(2131748654, null));
            } else {
                tsbVar.setText(ag6.M0(2131752350, null));
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout bubVar = new bub(context);
            jwb.h(lvb.d6, null, bubVar);
            frameLayout = bubVar;
        } else if (i != 1) {
            csb csbVar = new csb(context);
            TextView textView = new TextView(context);
            csbVar.a = textView;
            jwb.X(textView, lvb.G6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ag6.a0 ? 5 : 3) | 16);
            csbVar.addView(textView, j0f.d(-1, -2.0f, (ag6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            jwb.h(lvb.d6, null, csbVar);
            frameLayout = csbVar;
        } else {
            frameLayout = new tsb(context);
        }
        return new dd9(frameLayout);
    }
}
