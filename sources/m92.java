// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m92 extends i22 {
    public final a64 J;
    public final bi9 K;
    public final byte L;
    public final js M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public m92(int i, u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.L = i;
        a64 a64Var = new a64(context, k0cVar);
        this.J = a64Var;
        a64Var.setText(wi6.M0(2131747777, null));
        a64Var.setOnTouchListener(null);
        a64Var.setTextSize(16);
        addView(a64Var, n6f.c(-2.0f, -1));
        a64Var.a(R.raw.media_forbidden, xw7.f2, xw7.f2);
        TLRPC.Chat g0 = this.d.g0();
        byte b = 4;
        if (i == 1) {
            a64Var.setText(bf2.L(7, g0));
        } else if (i == 3) {
            a64Var.setText(bf2.L(18, g0));
        } else if (i == 4) {
            a64Var.setText(bf2.L(19, g0));
        } else {
            a64Var.setText(bf2.L(22, g0));
        }
        a64Var.c();
        bi9 bi9Var = new bi9(context, k0cVar);
        this.K = bi9Var;
        bi9Var.setSectionsType(2);
        bi9Var.setVerticalScrollBarEnabled(false);
        bi9Var.setLayoutManager(new cc6());
        bi9Var.setClipToPadding(false);
        js jsVar = new js(this, b);
        this.M = jsVar;
        bi9Var.setAdapter(jsVar);
        bi9Var.setPadding(0, 0, 0, bm.M(48.0f));
        bi9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(bi9Var, n6f.c(-1.0f, -1));
        a(bi9Var);
    }

    @Override // i22
    public final void N(int i, int i2) {
        u22 u22Var = this.d;
        int max = Math.max(0, i2 - u22Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        bi9 bi9Var = this.K;
        if (bi9Var.getPaddingTop() != i3) {
            bi9Var.setPadding(bm.M(6.0f), i3, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // i22
    public int getCurrentItemTop() {
        bi9 bi9Var = this.K;
        if (bi9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = bi9Var.getChildAt(0);
        lh9 lh9Var = (lh9) bi9Var.J(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || lh9Var == null || lh9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - bm.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return bm.M(12.0f) + top;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // i22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
