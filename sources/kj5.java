// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kj5 extends cg9 {
    public final Context c;
    public final /* synthetic */ lj5 d;

    public kj5(lj5 lj5Var, Context context) {
        this.d = lj5Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        lj5 lj5Var = this.d;
        return b == lj5Var.r || b == lj5Var.n || b == lj5Var.s || b == 0;
    }

    @Override // ig9
    public final int b() {
        lj5 lj5Var = this.d;
        if (lj5Var.e) {
            return 0;
        }
        return lj5Var.x;
    }

    @Override // ig9
    public final int d(int i) {
        lj5 lj5Var = this.d;
        if (i == lj5Var.n || i == lj5Var.s || i == lj5Var.r) {
            return 0;
        }
        if (i == lj5Var.w || i == lj5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        lj5 lj5Var = this.d;
        if (i2 == 0) {
            uwb uwbVar = (uwb) view;
            if (i == lj5Var.n) {
                uwbVar.b(hi6.M0(2131751721, null), true);
                return;
            } else if (i == lj5Var.s) {
                uwbVar.b(hi6.M0(2131745092, null), false);
                return;
            } else {
                if (i == lj5Var.r) {
                    uwbVar.b(hi6.M0(2131745662, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                vub vubVar = (vub) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = lj5Var.f;
                vubVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                vubVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        mvb mvbVar = (mvb) view;
        if (i == lj5Var.w) {
            mvbVar.setText("");
            return;
        }
        if (i == lj5Var.h) {
            TLRPC.Chat M0 = lj5Var.getMessagesController().M0(Long.valueOf(lj5Var.d));
            if (!bf2.T(M0) || M0.megagroup) {
                mvbVar.setText(hi6.M0(2131748629, null));
            } else {
                mvbVar.setText(hi6.M0(2131752352, null));
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout uwbVar = new uwb(context);
            ezb.h(cyb.X5, null, uwbVar);
            frameLayout = uwbVar;
        } else if (i != 1) {
            vub vubVar = new vub(context);
            TextView textView = new TextView(context);
            vubVar.a = textView;
            ezb.X(textView, cyb.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((hi6.a0 ? 5 : 3) | 16);
            vubVar.addView(textView, h3f.d(-1, -2.0f, (hi6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            ezb.h(cyb.X5, null, vubVar);
            frameLayout = vubVar;
        } else {
            frameLayout = new mvb(context);
        }
        return new nf9(frameLayout);
    }
}
