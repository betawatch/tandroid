// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pb2 extends m42 {
    public final aa4 M;
    public final un9 N;
    public final byte O;
    public final lt P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public pb2(int i, y42 y42Var, z6c z6cVar, Context context) {
        super(y42Var, z6cVar, context);
        this.O = i;
        aa4 aa4Var = new aa4(context, z6cVar);
        this.M = aa4Var;
        aa4Var.setText(uo6.M0(2131747749, null));
        aa4Var.setOnTouchListener(null);
        aa4Var.setTextSize(16);
        addView(aa4Var, eff.c(-2.0f, -1));
        aa4Var.a(R.raw.media_forbidden, v28.f2, v28.f2);
        TLRPC.Chat g0 = this.d.g0();
        byte b = 4;
        if (i == 1) {
            aa4Var.setText(fh2.L(7, g0));
        } else if (i == 3) {
            aa4Var.setText(fh2.L(18, g0));
        } else if (i == 4) {
            aa4Var.setText(fh2.L(19, g0));
        } else {
            aa4Var.setText(fh2.L(22, g0));
        }
        aa4Var.c();
        un9 un9Var = new un9(context, z6cVar);
        this.N = un9Var;
        un9Var.setSectionsType(2);
        un9Var.setVerticalScrollBarEnabled(false);
        un9Var.setLayoutManager(new bi6());
        un9Var.setClipToPadding(false);
        lt ltVar = new lt(this, b);
        this.P = ltVar;
        un9Var.setAdapter(ltVar);
        un9Var.setPadding(0, 0, 0, cn.M(48.0f));
        un9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(un9Var, eff.c(-1.0f, -1));
        a(un9Var);
    }

    @Override // m42
    public final void M(int i, int i2) {
        y42 y42Var = this.d;
        int max = Math.max(0, i2 - y42Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (y42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        un9 un9Var = this.N;
        if (un9Var.getPaddingTop() != i3) {
            un9Var.setPadding(cn.M(6.0f), i3, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override // m42
    public int getCurrentItemTop() {
        un9 un9Var = this.N;
        if (un9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = un9Var.getChildAt(0);
        en9 en9Var = (en9) un9Var.J(childAt);
        int top = childAt.getTop() - cn.M(8.0f);
        if (top > 0 && en9Var != null && en9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || en9Var == null || en9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - cn.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return cn.M(12.0f) + top;
    }

    @Override // m42
    public int getFirstOffset() {
        return cn.M(4.0f) + getListTopPadding();
    }

    @Override // m42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // m42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
