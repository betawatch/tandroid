// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lj5 extends dg9 {
    public final Context c;
    public final /* synthetic */ mj5 d;

    public lj5(mj5 mj5Var, Context context) {
        this.d = mj5Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        mj5 mj5Var = this.d;
        return b == mj5Var.r || b == mj5Var.n || b == mj5Var.s || b == 0;
    }

    @Override // jg9
    public final int b() {
        mj5 mj5Var = this.d;
        if (mj5Var.e) {
            return 0;
        }
        return mj5Var.x;
    }

    @Override // jg9
    public final int d(int i) {
        mj5 mj5Var = this.d;
        if (i == mj5Var.n || i == mj5Var.s || i == mj5Var.r) {
            return 0;
        }
        if (i == mj5Var.w || i == mj5Var.h) {
            return 1;
        }
        return i == 0 ? 2 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        mj5 mj5Var = this.d;
        if (i2 == 0) {
            wwb wwbVar = (wwb) view;
            if (i == mj5Var.n) {
                wwbVar.b(ii6.M0(2131751721, null), true);
                return;
            } else if (i == mj5Var.s) {
                wwbVar.b(ii6.M0(2131745092, null), false);
                return;
            } else {
                if (i == mj5Var.r) {
                    wwbVar.b(ii6.M0(2131745662, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                xub xubVar = (xub) view;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = mj5Var.f;
                xubVar.a.setText(tL_chatInviteExported != null ? tL_chatInviteExported.link : "error");
                xubVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        ovb ovbVar = (ovb) view;
        if (i == mj5Var.w) {
            ovbVar.setText("");
            return;
        }
        if (i == mj5Var.h) {
            TLRPC.Chat M0 = mj5Var.getMessagesController().M0(Long.valueOf(mj5Var.d));
            if (!bf2.T(M0) || M0.megagroup) {
                ovbVar.setText(ii6.M0(2131748629, null));
            } else {
                ovbVar.setText(ii6.M0(2131752352, null));
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout wwbVar = new wwb(context);
            gzb.h(eyb.X5, null, wwbVar);
            frameLayout = wwbVar;
        } else if (i != 1) {
            xub xubVar = new xub(context);
            TextView textView = new TextView(context);
            xubVar.a = textView;
            gzb.X(textView, eyb.A6, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ii6.a0 ? 5 : 3) | 16);
            xubVar.addView(textView, j3f.d(-1, -2.0f, (ii6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
            gzb.h(eyb.X5, null, xubVar);
            frameLayout = xubVar;
        } else {
            frameLayout = new ovb(context);
        }
        return new of9(frameLayout);
    }
}
