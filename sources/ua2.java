// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ua2 extends r32 {
    public final v84 M;
    public final bn9 N;
    public final byte O;
    public final ks P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public ua2(int i, d42 d42Var, f6c f6cVar, Context context) {
        super(d42Var, f6cVar, context);
        this.O = i;
        v84 v84Var = new v84(context, f6cVar);
        this.M = v84Var;
        v84Var.setText(on6.M0(2131747790, null));
        v84Var.setOnTouchListener(null);
        v84Var.setTextSize(16);
        addView(v84Var, zdf.c(-2.0f, -1));
        v84Var.a(R.raw.media_forbidden, v18.f2, v18.f2);
        TLRPC.Chat g0 = this.d.g0();
        byte b = 4;
        if (i == 1) {
            v84Var.setText(dg2.L(7, g0));
        } else if (i == 3) {
            v84Var.setText(dg2.L(18, g0));
        } else if (i == 4) {
            v84Var.setText(dg2.L(19, g0));
        } else {
            v84Var.setText(dg2.L(22, g0));
        }
        v84Var.c();
        bn9 bn9Var = new bn9(context, f6cVar);
        this.N = bn9Var;
        bn9Var.setSectionsType(2);
        bn9Var.setVerticalScrollBarEnabled(false);
        bn9Var.setLayoutManager(new ug6());
        bn9Var.setClipToPadding(false);
        ks ksVar = new ks(this, b);
        this.P = ksVar;
        bn9Var.setAdapter(ksVar);
        bn9Var.setPadding(0, 0, 0, cm.M(48.0f));
        bn9Var.setOnScrollListener(new x(this, (byte) 24));
        addView(bn9Var, zdf.c(-1.0f, -1));
        a(bn9Var);
    }

    @Override // r32
    public final void M(int i, int i2) {
        d42 d42Var = this.d;
        int max = Math.max(0, i2 - d42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (d42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        bn9 bn9Var = this.N;
        if (bn9Var.getPaddingTop() != i3) {
            bn9Var.setPadding(cm.M(6.0f), i3, cm.M(6.0f), cm.M(48.0f));
        }
    }

    @Override // r32
    public int getCurrentItemTop() {
        bn9 bn9Var = this.N;
        if (bn9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = bn9Var.getChildAt(0);
        lm9 lm9Var = (lm9) bn9Var.J(childAt);
        int top = childAt.getTop() - cm.M(8.0f);
        if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || lm9Var == null || lm9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - cm.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return cm.M(12.0f) + top;
    }

    @Override // r32
    public int getFirstOffset() {
        return cm.M(4.0f) + getListTopPadding();
    }

    @Override // r32
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // r32
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
