// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public class mp7 extends mz0 implements ptb {
    public lfc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public mp7(Context context, ViewGroup viewGroup, stb stbVar) {
        super(context, null, true, false, stbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ax4((Object) this, (byte) 22), this.H0);
        this.O1 = lfcVar;
        return lfcVar;
    }

    @Override // mz0
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (pl.M(56.0f) + pl.m)) - this.E.getBottom());
        }
    }

    @Override // ly0
    public final void T(Canvas canvas) {
        float width;
        float f;
        cy0 cy0Var = this.c;
        float height = cy0Var.getHeight();
        float max = Math.max(height - pl.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < cy0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = cy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return wtb.v0(wtb.a7, this.H0);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.a7));
    }

    @Override // ly0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            pl.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        pl.k3(this, pl.B(T0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // ly0
    public final void t0(int i) {
        super.t0(i);
        pl.q3(this, 0, false, null);
    }

    @Override // ptb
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
