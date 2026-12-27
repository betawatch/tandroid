// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jb2 extends h42 {
    public final w94 M;
    public final oo9 N;
    public final byte O;
    public final jt P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public jb2(int i, t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.O = i;
        w94 w94Var = new w94(context, krdVar);
        this.M = w94Var;
        w94Var.setText(qo6.M0(2131747749, null));
        w94Var.setOnTouchListener(null);
        w94Var.setTextSize(16);
        addView(w94Var, tzg.c(-2.0f, -1));
        w94Var.a(R.raw.media_forbidden, e38.f2, e38.f2);
        TLRPC.Chat h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            w94Var.setText(yg2.L(7, h0));
        } else if (i == 3) {
            w94Var.setText(yg2.L(18, h0));
        } else if (i == 4) {
            w94Var.setText(yg2.L(19, h0));
        } else {
            w94Var.setText(yg2.L(22, h0));
        }
        w94Var.c();
        oo9 oo9Var = new oo9(context, krdVar);
        this.N = oo9Var;
        oo9Var.setSectionsType(2);
        oo9Var.setVerticalScrollBarEnabled(false);
        oo9Var.setLayoutManager(new xh6());
        oo9Var.setClipToPadding(false);
        jt jtVar = new jt(this, b);
        this.P = jtVar;
        oo9Var.setAdapter(jtVar);
        oo9Var.setPadding(0, 0, 0, an.M(48.0f));
        oo9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(oo9Var, tzg.c(-1.0f, -1));
        a(oo9Var);
    }

    @Override // h42
    public final void L(int i, int i2) {
        t42 t42Var = this.d;
        int max = Math.max(0, i2 - t42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (t42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        oo9 oo9Var = this.N;
        if (oo9Var.getPaddingTop() != i3) {
            oo9Var.setPadding(an.M(6.0f), i3, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override // h42
    public int getCurrentItemTop() {
        oo9 oo9Var = this.N;
        if (oo9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = oo9Var.getChildAt(0);
        yn9 yn9Var = (yn9) oo9Var.J(childAt);
        int top = childAt.getTop() - an.M(8.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - an.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return an.M(12.0f) + top;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // h42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // h42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
