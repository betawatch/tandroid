// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class az7 extends j11 implements w6c {
    public jtc R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public az7(Context context, ViewGroup viewGroup, z6c z6cVar) {
        super(context, (e) null, true, false, z6cVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new m35((Object) this, (byte) 22), this.K0);
        this.R1 = jtcVar;
        return jtcVar;
    }

    @Override // j11
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (cn.M(56.0f) + cn.m)) - this.H.getBottom());
        }
    }

    @Override // h01
    public final void T(Canvas canvas) {
        float width;
        float f;
        yz0 yz0Var = this.c;
        float height = yz0Var.getHeight();
        float max = Math.max(height - cn.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < yz0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = yz0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return d7c.u0(d7c.U6, this.K0);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.U6));
    }

    @Override // h01, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            cn.T(getWindow());
        }
        super.show();
        int U0 = U0();
        t0(U0);
        cn.m3(this, cn.B(U0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // h01
    public final void t0(int i) {
        super.t0(i);
        cn.s3(this, 0, false, null);
    }

    @Override // w6c
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        o0(U0);
        F(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
