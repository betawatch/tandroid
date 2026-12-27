// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class d1a extends j0a {
    public final m1a c0;
    public final m1a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1a(n1a n1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(n1aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        m1a m1aVar = new m1a(n1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = m1aVar;
        this.d0 = new m1a[]{m1aVar};
    }

    @Override // j0a
    public final int I() {
        return this.f0;
    }

    @Override // j0a
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // j0a
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // j0a
    public final rod[] M() {
        return this.d0;
    }

    @Override // j0a
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // j0a
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // j0a
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        m1a m1aVar = this.c0;
        if (j0 != 0) {
            m1aVar.c = (this.b.left + j0) - m1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            m1aVar.d(canvas, m1aVar.W);
            canvas.restore();
        } else {
            m1aVar.d(canvas, m1aVar.W);
        }
        canvas.restore();
    }

    @Override // j0a
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        m1a m1aVar = this.c0;
        if (j0 != 0) {
            m1aVar.c = (this.b.left + j0) - m1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            m1aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            m1aVar.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // j0a
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // j0a, vv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // j0a
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            m1a m1aVar = this.c0;
            m1aVar.c = (i + j0) - m1aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        m1a m1aVar = this.c0;
        boolean z = this.e0;
        n1a n1aVar = this.a;
        if (z) {
            M = (((n1aVar.C + n1aVar.T) - n1aVar.S) - m1aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!n1aVar.H()) {
                return 0;
            }
            M = (((n1aVar.C + n1aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
            r = m1aVar.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // j0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        j0a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // j0a
    public final boolean v(CharacterStyle characterStyle, int i, b0a b0aVar) {
        if (!this.c0.o(characterStyle, b0aVar)) {
            return false;
        }
        Rect rect = this.b;
        b0aVar.e = (j0() + rect.left) - r0.f;
        b0aVar.f = i + rect.top + this.f0;
        return true;
    }

    @Override // j0a
    public final boolean w() {
        return this.e0;
    }
}
