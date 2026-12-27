// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class c2a extends i1a {
    public final l2a c0;
    public final l2a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(m2aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        l2a l2aVar = new l2a(m2aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = l2aVar;
        this.d0 = new l2a[]{l2aVar};
    }

    @Override // i1a
    public final int I() {
        return this.f0;
    }

    @Override // i1a
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // i1a
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // i1a
    public final aqd[] M() {
        return this.d0;
    }

    @Override // i1a
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // i1a
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // i1a
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        l2a l2aVar = this.c0;
        if (j0 != 0) {
            l2aVar.c = (this.b.left + j0) - l2aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            l2aVar.d(canvas, l2aVar.W);
            canvas.restore();
        } else {
            l2aVar.d(canvas, l2aVar.W);
        }
        canvas.restore();
    }

    @Override // i1a
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        l2a l2aVar = this.c0;
        if (j0 != 0) {
            l2aVar.c = (this.b.left + j0) - l2aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            l2aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            l2aVar.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // i1a
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // i1a, jw7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // i1a
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            l2a l2aVar = this.c0;
            l2aVar.c = (i + j0) - l2aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        l2a l2aVar = this.c0;
        boolean z = this.e0;
        m2a m2aVar = this.a;
        if (z) {
            M = (((m2aVar.C + m2aVar.T) - m2aVar.S) - l2aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!m2aVar.H()) {
                return 0;
            }
            M = (((m2aVar.C + m2aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
            r = l2aVar.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // i1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        i1a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // i1a
    public final boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        if (!this.c0.o(characterStyle, a1aVar)) {
            return false;
        }
        Rect rect = this.b;
        a1aVar.e = (j0() + rect.left) - r0.f;
        a1aVar.f = i + rect.top + this.f0;
        return true;
    }

    @Override // i1a
    public final boolean w() {
        return this.e0;
    }
}
