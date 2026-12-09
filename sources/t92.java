// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t92 extends t22 {
    public final n54 J;
    public final hf9 K;
    public final byte L;
    public final is M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public t92(int i, f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        this.L = i;
        n54 n54Var = new n54(context, iwbVar);
        this.J = n54Var;
        n54Var.setText(kh6.M0(2131747850, null));
        n54Var.setOnTouchListener(null);
        n54Var.setTextSize(16);
        addView(n54Var, k1f.c(-2.0f, -1));
        n54Var.a(R.raw.media_forbidden, dv7.f2, dv7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            n54Var.setText(we2.L(7, h0));
        } else if (i == 3) {
            n54Var.setText(we2.L(18, h0));
        } else if (i == 4) {
            n54Var.setText(we2.L(19, h0));
        } else {
            n54Var.setText(we2.L(22, h0));
        }
        n54Var.c();
        hf9 hf9Var = new hf9(context, iwbVar);
        this.K = hf9Var;
        hf9Var.setSectionsType(2);
        hf9Var.setVerticalScrollBarEnabled(false);
        hf9Var.setLayoutManager(new ra6());
        hf9Var.setClipToPadding(false);
        is isVar = new is(this, b);
        this.M = isVar;
        hf9Var.setAdapter(isVar);
        hf9Var.setPadding(0, 0, 0, bm.M(48.0f));
        hf9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(hf9Var, k1f.c(-1.0f, -1));
        a(hf9Var);
    }

    @Override // t22
    public final void N(int i, int i2) {
        f32 f32Var = this.d;
        int max = Math.max(0, i2 - f32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (f32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        hf9 hf9Var = this.K;
        if (hf9Var.getPaddingTop() != i3) {
            hf9Var.setPadding(bm.M(6.0f), i3, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override // t22
    public int getCurrentItemTop() {
        hf9 hf9Var = this.K;
        if (hf9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = hf9Var.getChildAt(0);
        re9 re9Var = (re9) hf9Var.H(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || re9Var == null || re9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - bm.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return bm.M(12.0f) + top;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // t22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // t22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
