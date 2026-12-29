// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public class kt7 extends d01 implements rle {
    public f8f R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public kt7(Context context, ViewGroup viewGroup, ule uleVar) {
        super(context, (e) null, true, false, uleVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new jz4((Object) this, (byte) 22), this.K0);
        this.R1 = f8fVar;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return null;
    }

    @Override // d01
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (nm.M(56.0f) + nm.m)) - this.H.getBottom());
        }
    }

    @Override // dz0
    public final void S(Canvas canvas) {
        float width;
        float f;
        uy0 uy0Var = this.c;
        float height = uy0Var.getHeight();
        float max = Math.max(height - nm.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < uy0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = uy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return yle.u0(yle.U6, this.K0);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.U6));
    }

    @Override // dz0, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            nm.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        nm.n3(this, nm.B(U0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // dz0
    public final void u0(int i) {
        super.u0(i);
        nm.t3(this, 0, false, null);
    }

    @Override // rle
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
