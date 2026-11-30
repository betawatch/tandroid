// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ld2 extends r99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ md2 d;

    public ld2(md2 md2Var, Context context) {
        this.d = md2Var;
        this.c = context;
    }

    @Override // r99
    public final int b() {
        md2 md2Var = this.d;
        return (!md2Var.d.isEmpty() ? md2Var.n.size() + 1 : 0) + 2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        View view = na9Var.a;
        int d = d(i);
        md2 md2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((kg5) view).setText(sc6.M0(2131747541, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) md2Var.n.get(i - 3);
                    boolean contains = md2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) md2Var).currentAccount;
                    ((xa0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        xnb xnbVar = (xnb) view;
        nrb.X(xnbVar.getTextView(), pqb.B6, null);
        int i3 = md2Var.s;
        if (i3 == 1) {
            xnbVar.setText(sc6.M0(2131751104, null));
        } else if (i3 == 0) {
            xnbVar.setText(sc6.M0(2131751116, null));
        } else if (i3 == 2) {
            xnbVar.setText(sc6.M0(2131751386, null));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new v89(new xnb(context));
        }
        if (i == 1) {
            return new v89(new kg5(context, 23));
        }
        if (i != 3) {
            return new v89(new xa0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        md2 md2Var = this.d;
        gl.C2(md2Var.r);
        frameLayout.addView(md2Var.r);
        frameLayout.setLayoutParams(new z99(-1, -2));
        return new v89(frameLayout);
    }
}
