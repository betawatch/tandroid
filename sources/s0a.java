// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class s0a extends yz9 {
    public final c1a c0;
    public final c1a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0a(d1a d1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(d1aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        c1a c1aVar = new c1a(d1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = c1aVar;
        this.d0 = new c1a[]{c1aVar};
    }

    @Override // yz9
    public final int I() {
        return this.f0;
    }

    @Override // yz9
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // yz9
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.d0;
    }

    @Override // yz9
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // yz9
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // yz9
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        c1a c1aVar = this.c0;
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - c1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            c1aVar.d(canvas, c1aVar.W);
            canvas.restore();
        } else {
            c1aVar.d(canvas, c1aVar.W);
        }
        canvas.restore();
    }

    @Override // yz9
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        c1a c1aVar = this.c0;
        if (j0 != 0) {
            c1aVar.c = (this.b.left + j0) - c1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            c1aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            c1aVar.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // yz9
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // yz9, cv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // yz9
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            c1a c1aVar = this.c0;
            c1aVar.c = (i + j0) - c1aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        c1a c1aVar = this.c0;
        boolean z = this.e0;
        d1a d1aVar = this.a;
        if (z) {
            M = (((d1aVar.C + d1aVar.T) - d1aVar.S) - c1aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!d1aVar.H()) {
                return 0;
            }
            M = (((d1aVar.C + d1aVar.T) - cm.M(14.0f)) - rect.right) - rect.left;
            r = c1aVar.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // yz9
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        yz9.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // yz9
    public final boolean v(CharacterStyle characterStyle, int i, qz9 qz9Var) {
        if (!this.c0.o(characterStyle, qz9Var)) {
            return false;
        }
        Rect rect = this.b;
        qz9Var.e = (j0() + rect.left) - r0.f;
        qz9Var.f = i + rect.top + this.f0;
        return true;
    }

    @Override // yz9
    public final boolean w() {
        return this.e0;
    }
}
