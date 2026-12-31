// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c82 extends g12 {
    public final j44 M;
    public final rb9 N;
    public final byte O;
    public final xs P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public c82(int i, s12 s12Var, wue wueVar, Context context) {
        super(s12Var, wueVar, context);
        this.O = i;
        j44 j44Var = new j44(context, wueVar);
        this.M = j44Var;
        j44Var.setText(rf6.M0(2131747716, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, g2i.c(-2.0f, -1));
        j44Var.a(R.raw.media_forbidden, ws7.f2, ws7.f2);
        iqb g0 = this.d.g0();
        if (i == 1) {
            j44Var.setText(gd2.L(7, g0));
        } else if (i == 3) {
            j44Var.setText(gd2.L(18, g0));
        } else if (i == 4) {
            j44Var.setText(gd2.L(19, g0));
        } else {
            j44Var.setText(gd2.L(22, g0));
        }
        j44Var.c();
        rb9 rb9Var = new rb9(context, wueVar);
        this.N = rb9Var;
        rb9Var.setSectionsType(2);
        rb9Var.setVerticalScrollBarEnabled(false);
        rb9Var.setLayoutManager(new l86());
        rb9Var.setClipToPadding(false);
        xs xsVar = new xs(this, (byte) 5);
        this.P = xsVar;
        rb9Var.setAdapter(xsVar);
        rb9Var.setPadding(0, 0, 0, pm.M(48.0f));
        rb9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(rb9Var, g2i.c(-1.0f, -1));
        a(rb9Var);
    }

    @Override // g12
    public final void L(int i, int i2) {
        s12 s12Var = this.d;
        int max = Math.max(0, i2 - s12Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (s12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        rb9 rb9Var = this.N;
        if (rb9Var.getPaddingTop() != i3) {
            rb9Var.setPadding(pm.M(6.0f), i3, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override // g12
    public int getCurrentItemTop() {
        rb9 rb9Var = this.N;
        if (rb9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = rb9Var.getChildAt(0);
        bb9 bb9Var = (bb9) rb9Var.J(childAt);
        int top = childAt.getTop() - pm.M(8.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || bb9Var == null || bb9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - pm.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return pm.M(12.0f) + top;
    }

    @Override // g12
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // g12
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // g12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
