// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ib2 extends g42 {
    public final v94 M;
    public final pn9 N;
    public final byte O;
    public final jt P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public ib2(int i, s42 s42Var, bqd bqdVar, Context context) {
        super(s42Var, bqdVar, context);
        this.O = i;
        v94 v94Var = new v94(context, bqdVar);
        this.M = v94Var;
        v94Var.setText(oo6.M0(2131747749, null));
        v94Var.setOnTouchListener(null);
        v94Var.setTextSize(16);
        addView(v94Var, hyg.c(-2.0f, -1));
        v94Var.a(R.raw.media_forbidden, q28.f2, q28.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            v94Var.setText(xg2.L(7, h0));
        } else if (i == 3) {
            v94Var.setText(xg2.L(18, h0));
        } else if (i == 4) {
            v94Var.setText(xg2.L(19, h0));
        } else {
            v94Var.setText(xg2.L(22, h0));
        }
        v94Var.c();
        pn9 pn9Var = new pn9(context, bqdVar);
        this.N = pn9Var;
        pn9Var.setSectionsType(2);
        pn9Var.setVerticalScrollBarEnabled(false);
        pn9Var.setLayoutManager(new vh6());
        pn9Var.setClipToPadding(false);
        jt jtVar = new jt(this, b);
        this.P = jtVar;
        pn9Var.setAdapter(jtVar);
        pn9Var.setPadding(0, 0, 0, an.M(48.0f));
        pn9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(pn9Var, hyg.c(-1.0f, -1));
        a(pn9Var);
    }

    @Override // g42
    public final void L(int i, int i2) {
        s42 s42Var = this.d;
        int max = Math.max(0, i2 - s42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        pn9 pn9Var = this.N;
        if (pn9Var.getPaddingTop() != i3) {
            pn9Var.setPadding(an.M(6.0f), i3, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override // g42
    public int getCurrentItemTop() {
        pn9 pn9Var = this.N;
        if (pn9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = pn9Var.getChildAt(0);
        zm9 zm9Var = (zm9) pn9Var.J(childAt);
        int top = childAt.getTop() - an.M(8.0f);
        if (top > 0 && zm9Var != null && zm9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || zm9Var == null || zm9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - an.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return an.M(12.0f) + top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
