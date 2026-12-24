// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class ct7 extends sz0 implements h0c {
    public jmc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public ct7(Context context, ViewGroup viewGroup, k0c k0cVar) {
        super(context, (e) null, true, false, k0cVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ny4((Object) this, (byte) 22), this.H0);
        this.O1 = jmcVar;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return null;
    }

    @Override // sz0
    public void K0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (bm.M(56.0f) + bm.m)) - this.E.getBottom());
        }
    }

    @Override // ry0
    public final void T(Canvas canvas) {
        float width;
        float f;
        iy0 iy0Var = this.c;
        float height = iy0Var.getHeight();
        float max = Math.max(height - bm.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < iy0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = iy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int U0() {
        return p0c.u0(p0c.U6, this.H0);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.U6));
    }

    @Override // ry0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            bm.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        bm.m3(this, bm.B(U0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // ry0
    public final void u0(int i) {
        super.u0(i);
        bm.s3(this, 0, false, null);
    }

    @Override // h0c
    public final void updateColors() {
        int U0 = U0();
        this.Q1.setColor(U0);
        p0(U0);
        G(U0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
