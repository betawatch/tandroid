// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public class lr7 extends wz0 implements fwb {
    public bic O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public lr7(Context context, ViewGroup viewGroup, iwb iwbVar) {
        super(context, null, true, false, iwbVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new sx4((Object) this, (byte) 22), this.H0);
        this.O1 = bicVar;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return null;
    }

    @Override // wz0
    public void J0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (bm.M(56.0f) + bm.m)) - this.E.getBottom());
        }
    }

    @Override // vy0
    public final void T(Canvas canvas) {
        float width;
        float f;
        my0 my0Var = this.c;
        float height = my0Var.getHeight();
        float max = Math.max(height - bm.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < my0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = my0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int T0() {
        return nwb.w0(nwb.a7, this.H0);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.a7));
    }

    @Override // vy0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            bm.T(getWindow());
        }
        super.show();
        int T0 = T0();
        t0(T0);
        bm.l3(this, bm.B(T0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // vy0
    public final void t0(int i) {
        super.t0(i);
        bm.r3(this, 0, false, null);
    }

    @Override // fwb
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
