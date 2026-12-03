// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public class lp7 extends lz0 implements otb {
    public kfc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public lp7(Context context, ViewGroup viewGroup, rtb rtbVar) {
        super(context, null, true, false, rtbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, true, new yw4((Object) this, (byte) 22), this.H0);
        this.O1 = kfcVar;
        return kfcVar;
    }

    @Override // lz0
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (ol.M(56.0f) + ol.m)) - this.E.getBottom());
        }
    }

    @Override // ky0
    public final void T(Canvas canvas) {
        float width;
        float f;
        by0 by0Var = this.c;
        float height = by0Var.getHeight();
        float max = Math.max(height - ol.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < by0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = by0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return wtb.v0(wtb.a7, this.H0);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.a7));
    }

    @Override // ky0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            ol.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        ol.j3(this, ol.B(T0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // ky0
    public final void t0(int i) {
        super.t0(i);
        ol.p3(this, 0, false, null);
    }

    @Override // otb
    public final void updateColors() {
        int T0 = T0();
        this.Q1.setColor(T0);
        o0(T0);
        H(T0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
