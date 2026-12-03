// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k92 extends k22 {
    public final e54 J;
    public final lc9 K;
    public final byte L;
    public final vr M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public k92(int i, w22 w22Var, rtb rtbVar, Context context) {
        super(w22Var, rtbVar, context);
        this.L = i;
        e54 e54Var = new e54(context, rtbVar);
        this.J = e54Var;
        e54Var.setText(of6.M0(2131747898, null));
        e54Var.setOnTouchListener(null);
        e54Var.setTextSize(16);
        addView(e54Var, sye.c(-2.0f, -1));
        e54Var.a(R.raw.media_forbidden, ds7.f2, ds7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            e54Var.setText(ne2.L(7, h0));
        } else if (i == 3) {
            e54Var.setText(ne2.L(18, h0));
        } else if (i == 4) {
            e54Var.setText(ne2.L(19, h0));
        } else {
            e54Var.setText(ne2.L(22, h0));
        }
        e54Var.c();
        lc9 lc9Var = new lc9(context, rtbVar);
        this.K = lc9Var;
        lc9Var.setSectionsType(2);
        lc9Var.setVerticalScrollBarEnabled(false);
        lc9Var.setLayoutManager(new u86());
        lc9Var.setClipToPadding(false);
        vr vrVar = new vr(this, b);
        this.M = vrVar;
        lc9Var.setAdapter(vrVar);
        lc9Var.setPadding(0, 0, 0, ol.M(48.0f));
        lc9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(lc9Var, sye.c(-1.0f, -1));
        a(lc9Var);
    }

    @Override // k22
    public final void N(int i, int i2) {
        w22 w22Var = this.d;
        int max = Math.max(0, i2 - w22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ol.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        lc9 lc9Var = this.K;
        if (lc9Var.getPaddingTop() != i3) {
            lc9Var.setPadding(ol.M(6.0f), i3, ol.M(6.0f), ol.M(48.0f));
        }
    }

    @Override // k22
    public int getCurrentItemTop() {
        lc9 lc9Var = this.K;
        if (lc9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = lc9Var.getChildAt(0);
        vb9 vb9Var = (vb9) lc9Var.H(childAt);
        int top = childAt.getTop() - ol.M(8.0f);
        if (top > 0 && vb9Var != null && vb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || vb9Var == null || vb9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - ol.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return ol.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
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
