// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r92 extends p22 {
    public final l54 J;
    public final ye9 K;
    public final byte L;
    public final is M;
    public int N;

    /* JADX WARN: Multi-variable type inference failed */
    public r92(int i, b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        this.L = i;
        l54 l54Var = new l54(context, ewbVar);
        this.J = l54Var;
        l54Var.setText(jh6.M0(2131747842, null));
        l54Var.setOnTouchListener(null);
        l54Var.setTextSize(16);
        addView(l54Var, b1f.c(-2.0f, -1));
        l54Var.a(R.raw.media_forbidden, ru7.f2, ru7.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            l54Var.setText(ve2.L(7, h0));
        } else if (i == 3) {
            l54Var.setText(ve2.L(18, h0));
        } else if (i == 4) {
            l54Var.setText(ve2.L(19, h0));
        } else {
            l54Var.setText(ve2.L(22, h0));
        }
        l54Var.c();
        ye9 ye9Var = new ye9(context, ewbVar);
        this.K = ye9Var;
        ye9Var.setSectionsType(2);
        ye9Var.setVerticalScrollBarEnabled(false);
        ye9Var.setLayoutManager(new pa6());
        ye9Var.setClipToPadding(false);
        is isVar = new is(this, b);
        this.M = isVar;
        ye9Var.setAdapter(isVar);
        ye9Var.setPadding(0, 0, 0, am.M(48.0f));
        ye9Var.setOnScrollListener(new y(this, (byte) 24));
        addView(ye9Var, b1f.c(-1.0f, -1));
        a(ye9Var);
    }

    @Override // p22
    public final void N(int i, int i2) {
        b32 b32Var = this.d;
        int max = Math.max(0, i2 - b32Var.N0());
        if (this.N != max) {
            this.N = max;
            this.M.f();
        }
        int M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - am.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        ye9 ye9Var = this.K;
        if (ye9Var.getPaddingTop() != i3) {
            ye9Var.setPadding(am.M(6.0f), i3, am.M(6.0f), am.M(48.0f));
        }
    }

    @Override // p22
    public int getCurrentItemTop() {
        ye9 ye9Var = this.K;
        if (ye9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = ye9Var.getChildAt(0);
        ie9 ie9Var = (ie9) ye9Var.H(childAt);
        int top = childAt.getTop() - am.M(8.0f);
        if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ie9Var == null || ie9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - am.M(50.0f);
        this.J.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return am.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return am.M(4.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.K.getPaddingTop();
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
