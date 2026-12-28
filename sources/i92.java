// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i92 extends j22 {
    public final g64 M;
    public final kf9 N;
    public final byte O;
    public final vs P;
    public int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public i92(int i, v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        this.O = i;
        g64 g64Var = new g64(context, wieVar);
        this.M = g64Var;
        g64Var.setText(ki6.M0(2131747749, null));
        g64Var.setOnTouchListener(null);
        g64Var.setTextSize(16);
        addView(g64Var, nqh.c(-2.0f, -1));
        g64Var.a(R.raw.media_forbidden, yv7.f2, yv7.f2);
        tub h0 = this.d.h0();
        byte b = 4;
        if (i == 1) {
            g64Var.setText(pe2.L(7, h0));
        } else if (i == 3) {
            g64Var.setText(pe2.L(18, h0));
        } else if (i == 4) {
            g64Var.setText(pe2.L(19, h0));
        } else {
            g64Var.setText(pe2.L(22, h0));
        }
        g64Var.c();
        kf9 kf9Var = new kf9(context, wieVar);
        this.N = kf9Var;
        kf9Var.setSectionsType(2);
        kf9Var.setVerticalScrollBarEnabled(false);
        kf9Var.setLayoutManager(new tb6());
        kf9Var.setClipToPadding(false);
        vs vsVar = new vs(this, b);
        this.P = vsVar;
        kf9Var.setAdapter(vsVar);
        kf9Var.setPadding(0, 0, 0, nm.M(48.0f));
        kf9Var.setOnScrollListener(new x(this, (byte) 25));
        addView(kf9Var, nqh.c(-1.0f, -1));
        a(kf9Var);
    }

    @Override // j22
    public final void M(int i, int i2) {
        v22 v22Var = this.d;
        int max = Math.max(0, i2 - v22Var.N0());
        if (this.Q != max) {
            this.Q = max;
            this.P.f();
        }
        int M = (v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(52.0f);
        int i3 = M >= 0 ? M : 0;
        kf9 kf9Var = this.N;
        if (kf9Var.getPaddingTop() != i3) {
            kf9Var.setPadding(nm.M(6.0f), i3, nm.M(6.0f), nm.M(48.0f));
        }
    }

    @Override // j22
    public int getCurrentItemTop() {
        kf9 kf9Var = this.N;
        if (kf9Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = kf9Var.getChildAt(0);
        ue9 ue9Var = (ue9) kf9Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
            i = top;
        }
        if (top < 0 || ue9Var == null || ue9Var.b() != 0) {
            top = i;
        }
        int measuredHeight = (getMeasuredHeight() - top) - nm.M(50.0f);
        this.M.setTranslationY(((measuredHeight - r4.getMeasuredHeight()) / 2) + top);
        return nm.M(12.0f) + top;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // j22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }
}
