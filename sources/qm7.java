// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class qm7 extends nz0 implements xue {
    public jgf R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public qm7(Context context, ViewGroup viewGroup, ave aveVar) {
        super(context, (e) null, true, false, aveVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new zu4((Object) this, (byte) 22), this.K0);
        this.R1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (pm.M(56.0f) + pm.m)) - this.H.getBottom());
        }
    }

    @Override // ny0
    public final void S(Canvas canvas) {
        float width;
        float f;
        ey0 ey0Var = this.c;
        float height = ey0Var.getHeight();
        float max = Math.max(height - pm.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < ey0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = ey0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return eve.u0(eve.U6, this.K0);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.U6));
    }

    @Override // ny0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            pm.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        pm.n3(this, pm.B(U0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // ny0
    public final void u0(int i) {
        super.u0(i);
        pm.t3(this, 0, false, null);
    }

    @Override // xue
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        p0(U0);
        E(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
