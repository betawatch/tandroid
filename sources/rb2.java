// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rb2 extends o42 {
    public final ca4 M;
    public final uo9 N;
    public final byte O;
    public final lt P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public rb2(int i, a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        this.O = i;
        ca4 ca4Var = new ca4(context, h8cVar);
        this.M = ca4Var;
        ca4Var.setText(xo6.M0(2131747746, null));
        ca4Var.setOnTouchListener(null);
        ca4Var.setTextSize(16);
        addView(ca4Var, mgf.c(-2.0f, -1));
        ca4Var.a(R.raw.media_forbidden, j38.f2, j38.f2);
        TLRPC.Chat g0 = this.d.g0();
        byte b = 4;
        if (i == 1) {
            ca4Var.setText(hh2.L(7, g0));
        } else if (i == 3) {
            ca4Var.setText(hh2.L(18, g0));
        } else if (i == 4) {
            ca4Var.setText(hh2.L(19, g0));
        } else {
            ca4Var.setText(hh2.L(22, g0));
        }
        ca4Var.c();
        uo9 uo9Var = new uo9(context, h8cVar);
        this.N = uo9Var;
        uo9Var.setSectionsType(2);
        uo9Var.setVerticalScrollBarEnabled(false);
        uo9Var.setLayoutManager(new di6());
        uo9Var.setClipToPadding(false);
        lt ltVar = new lt(this, b);
        this.P = ltVar;
        uo9Var.setAdapter(ltVar);
        uo9Var.setPadding(0, 0, 0, cn.M(48.0f));
        uo9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(uo9Var, mgf.c(-1.0f, -1));
        a(uo9Var);
    }

    @Override // o42
    public final void M(int i, int i2) {
        a52 a52Var = this.d;
        int max = Math.max(0, i2 - a52Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        uo9 uo9Var = this.N;
        if (uo9Var.getPaddingTop() != i3) {
            uo9Var.setPadding(cn.M(6.0f), i3, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override // o42
    public int getCurrentItemTop() {
        uo9 uo9Var = this.N;
        if (uo9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = uo9Var.getChildAt(0);
        eo9 eo9Var = (eo9) uo9Var.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || eo9Var == null || eo9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - cn.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return cn.M(12.0f) + top;
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override // o42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
