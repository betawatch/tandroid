// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j92 extends k22 {
    public final h64 M;
    public final ch9 N;
    public final byte O;
    public final vs P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public j92(int i, w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        this.O = i;
        h64 h64Var = new h64(context, uleVar);
        this.M = h64Var;
        h64Var.setText(fj6.M0(2131747716, null));
        h64Var.setOnTouchListener(null);
        h64Var.setTextSize(16);
        addView(h64Var, euh.c(-2.0f, -1));
        h64Var.a(R.raw.media_forbidden, ex7.f2, ex7.f2);
        bxb h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            h64Var.setText(qe2.L(7, h0));
        } else if (i == 3) {
            h64Var.setText(qe2.L(18, h0));
        } else if (i == 4) {
            h64Var.setText(qe2.L(19, h0));
        } else {
            h64Var.setText(qe2.L(22, h0));
        }
        h64Var.c();
        ch9 ch9Var = new ch9(context, uleVar);
        this.N = ch9Var;
        ch9Var.setSectionsType(2);
        ch9Var.setVerticalScrollBarEnabled(false);
        ch9Var.setLayoutManager(new xb6());
        ch9Var.setClipToPadding(false);
        vs vsVar = new vs(this, b);
        this.P = vsVar;
        ch9Var.setAdapter(vsVar);
        ch9Var.setPadding(0, 0, 0, nm.M(48.0f));
        ch9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(ch9Var, euh.c(-1.0f, -1));
        a(ch9Var);
    }

    @Override // k22
    public final void M(int i, int i2) {
        w22 w22Var = this.d;
        int max = Math.max(0, i2 - w22Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        ch9 ch9Var = this.N;
        if (ch9Var.getPaddingTop() != i3) {
            ch9Var.setPadding(nm.M(6.0f), i3, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override // k22
    public int getCurrentItemTop() {
        ch9 ch9Var = this.N;
        if (ch9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = ch9Var.getChildAt(0);
        mg9 mg9Var = (mg9) ch9Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && mg9Var != null && mg9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || mg9Var == null || mg9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - nm.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return nm.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
