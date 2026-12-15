// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ij5 extends zf9 {
    public final Context c;
    public final /* synthetic */ jj5 d;

    public ij5(jj5 jj5Var, Context context) {
        this.d = jj5Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        jj5 jj5Var = this.d;
        return b == jj5Var.r || b == jj5Var.n || b == jj5Var.s || b == 0;
    }

    @Override // fg9
    public final int b() {
        jj5 jj5Var = this.d;
        if (jj5Var.e) {
            return 0;
        }
        return jj5Var.x;
    }

    @Override // fg9
    public final int d(int i) {
        jj5 jj5Var = this.d;
        if (i == jj5Var.n || i == jj5Var.s || i == jj5Var.r) {
            return 0;
        }
        if (i == jj5Var.w || i == jj5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        jj5 jj5Var = this.d;
        if (i2 == 0) {
            nwb nwbVar = (nwb) view;
            if (i == jj5Var.n) {
                nwbVar.b(fi6.M0(2131751721, null), true);
                return;
            } else if (i == jj5Var.s) {
                nwbVar.b(fi6.M0(2131745092, null), false);
                return;
            } else {
                if (i == jj5Var.r) {
                    nwbVar.b(fi6.M0(2131745662, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oub oubVar = (oub) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = jj5Var.f;
                oubVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                oubVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        fvb fvbVar = (fvb) view;
        if (i == jj5Var.w) {
            fvbVar.setText("");
            return;
        }
        if (i == jj5Var.h) {
            TLRPC.Chat M0 = jj5Var.getMessagesController().M0(Long.valueOf(jj5Var.d));
            if (!bf2.T(M0) || M0.megagroup) {
                fvbVar.setText(fi6.M0(2131748629, null));
            } else {
                fvbVar.setText(fi6.M0(2131752352, null));
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout nwbVar = new nwb(context);
            xyb.h(vxb.X5, null, nwbVar);
            frameLayout = nwbVar;
        } else if (i != 1) {
            oub oubVar = new oub(context);
            TextView textView = new TextView(context);
            oubVar.a = textView;
            xyb.X(textView, vxb.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((fi6.a0 ? 5 : 3) | 16);
            oubVar.addView(textView, x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            xyb.h(vxb.X5, null, oubVar);
            frameLayout = oubVar;
        } else {
            frameLayout = new fvb(context);
        }
        return new kf9(frameLayout);
    }
}
