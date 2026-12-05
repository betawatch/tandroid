// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k92 extends k22 {
    public final f54 J;
    public final td9 K;
    public final byte L;
    public final wr M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public k92(int i, w22 w22Var, hvb hvbVar, Context context) {
        super(w22Var, hvbVar, context);
        this.L = i;
        f54 f54Var = new f54(context, hvbVar);
        this.J = f54Var;
        f54Var.setText(ag6.M0(2131747858, null));
        f54Var.setOnTouchListener(null);
        f54Var.setTextSize(16);
        addView(f54Var, j0f.c(-2.0f, -1));
        f54Var.a(R.raw.media_forbidden, rt7.f2, rt7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            f54Var.setText(ne2.L(7, h0));
        } else if (i == 3) {
            f54Var.setText(ne2.L(18, h0));
        } else if (i == 4) {
            f54Var.setText(ne2.L(19, h0));
        } else {
            f54Var.setText(ne2.L(22, h0));
        }
        f54Var.c();
        td9 td9Var = new td9(context, hvbVar);
        this.K = td9Var;
        td9Var.setSectionsType(2);
        td9Var.setVerticalScrollBarEnabled(false);
        td9Var.setLayoutManager(new g96());
        td9Var.setClipToPadding(false);
        wr wrVar = new wr(this, b);
        this.M = wrVar;
        td9Var.setAdapter(wrVar);
        td9Var.setPadding(0, 0, 0, pl.M(48.0f));
        td9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(td9Var, j0f.c(-1.0f, -1));
        a(td9Var);
    }

    @Override // k22
    public final void N(int i, int i2) {
        w22 w22Var = this.d;
        int max = Math.max(0, i2 - w22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        td9 td9Var = this.K;
        if (td9Var.getPaddingTop() != i3) {
            td9Var.setPadding(pl.M(6.0f), i3, pl.M(6.0f), pl.M(48.0f));
        }
    }

    @Override // k22
    public int getCurrentItemTop() {
        td9 td9Var = this.K;
        if (td9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = td9Var.getChildAt(0);
        dd9 dd9Var = (dd9) td9Var.H(childAt);
        int top = childAt.getTop() - pl.M(8.0f);
        if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || dd9Var == null || dd9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - pl.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return pl.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return pl.M(4.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
