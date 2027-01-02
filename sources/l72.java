// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l72 extends t02 {
    public final q24 M;
    public final a89 N;
    public final byte O;
    public final xs P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public l72(int i, f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        this.O = i;
        q24 q24Var = new q24(context, aveVar);
        this.M = q24Var;
        q24Var.setText(md6.M0(2131747716, null));
        q24Var.setOnTouchListener(null);
        q24Var.setTextSize(16);
        addView(q24Var, f2i.c(-2.0f, -1));
        q24Var.a(R.raw.media_forbidden, jq7.f2, jq7.f2);
        jlb h0 = this.d.h0();
        if (i == 1) {
            q24Var.setText(lc2.L(7, h0));
        } else if (i == 3) {
            q24Var.setText(lc2.L(18, h0));
        } else if (i == 4) {
            q24Var.setText(lc2.L(19, h0));
        } else {
            q24Var.setText(lc2.L(22, h0));
        }
        q24Var.c();
        a89 a89Var = new a89(context, aveVar);
        this.N = a89Var;
        a89Var.setSectionsType(2);
        a89Var.setVerticalScrollBarEnabled(false);
        a89Var.setLayoutManager(new h66());
        a89Var.setClipToPadding(false);
        xs xsVar = new xs(this, (byte) 5);
        this.P = xsVar;
        a89Var.setAdapter(xsVar);
        a89Var.setPadding(0, 0, 0, pm.M(48.0f));
        a89Var.setOnScrollListener(new x(this, (byte) 25));
        addView(a89Var, f2i.c(-1.0f, -1));
        a(a89Var);
    }

    @Override // t02
    public final void M(int i, int i2) {
        f12 f12Var = this.d;
        int max = Math.max(0, i2 - f12Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        a89 a89Var = this.N;
        if (a89Var.getPaddingTop() != i3) {
            a89Var.setPadding(pm.M(6.0f), i3, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override // t02
    public int getCurrentItemTop() {
        a89 a89Var = this.N;
        if (a89Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = a89Var.getChildAt(0);
        k79 k79Var = (k79) a89Var.J(childAt);
        int top = childAt.getTop() - pm.M(8.0f);
        if (top > 0 && k79Var != null && k79Var.b() == 0) {
            i = top;
        }
        if (top < 0 || k79Var == null || k79Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - pm.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return pm.M(12.0f) + top;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
