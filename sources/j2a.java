// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class j2a extends p1a {
    public final s2a c0;
    public final s2a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2a(t2a t2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(t2aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        s2a s2aVar = new s2a(t2aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = s2aVar;
        this.d0 = new s2a[]{s2aVar};
    }

    @Override // p1a
    public final int I() {
        return this.f0;
    }

    @Override // p1a
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // p1a
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.d0;
    }

    @Override // p1a
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // p1a
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // p1a
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        s2a s2aVar = this.c0;
        if (j0 != 0) {
            s2aVar.c = (this.b.left + j0) - s2aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            s2aVar.d(canvas, s2aVar.W);
            canvas.restore();
        } else {
            s2aVar.d(canvas, s2aVar.W);
        }
        canvas.restore();
    }

    @Override // p1a
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        s2a s2aVar = this.c0;
        if (j0 != 0) {
            s2aVar.c = (this.b.left + j0) - s2aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            s2aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            s2aVar.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // p1a
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // p1a, nw7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // p1a
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            s2a s2aVar = this.c0;
            s2aVar.c = (i + j0) - s2aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        s2a s2aVar = this.c0;
        boolean z = this.e0;
        t2a t2aVar = this.a;
        if (z) {
            M = (((t2aVar.C + t2aVar.T) - t2aVar.S) - s2aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!t2aVar.H()) {
                return 0;
            }
            M = (((t2aVar.C + t2aVar.T) - cn.M(14.0f)) - rect.right) - rect.left;
            r = s2aVar.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // p1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        p1a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // p1a
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        if (!this.c0.o(characterStyle, h1aVar)) {
            return false;
        }
        Rect rect = this.b;
        h1aVar.e = (j0() + rect.left) - r0.f;
        h1aVar.f = i + rect.top + this.f0;
        return true;
    }

    @Override // p1a
    public final boolean w() {
        return this.e0;
    }
}
