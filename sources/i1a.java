// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class i1a extends o0a {
    public final r1a c0;
    public final r1a[] d0;
    public final boolean e0;
    public int f0;
    public int g0;
    public int h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1a(s1a s1aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder) {
        super(s1aVar, rect, i);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.h0 = -1;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        this.e0 = false;
        r1a r1aVar = new r1a(s1aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = r1aVar;
        this.d0 = new r1a[]{r1aVar};
    }

    @Override // o0a
    public final int I() {
        return this.f0;
    }

    @Override // o0a
    public int J() {
        Rect rect = this.b;
        return this.c0.b.getHeight() + rect.top + this.f0 + this.g0 + rect.bottom;
    }

    @Override // o0a
    public final int K() {
        Rect rect = this.b;
        return this.c0.q() + rect.left + rect.right;
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return this.c0.r() + rect.left + rect.right;
    }

    @Override // o0a
    public final p5c[] M() {
        return this.d0;
    }

    @Override // o0a
    public final void U() {
        this.c0.k(this.b0);
    }

    @Override // o0a
    public final void W() {
        this.c0.h(this.b0);
    }

    @Override // o0a
    public void X(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        r1a r1aVar = this.c0;
        if (j0 != 0) {
            r1aVar.c = (this.b.left + j0) - r1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            r1aVar.d(canvas, r1aVar.W);
            canvas.restore();
        } else {
            r1aVar.d(canvas, r1aVar.W);
        }
        canvas.restore();
    }

    @Override // o0a
    public final void Y(Canvas canvas, int i, float f) {
        canvas.save();
        canvas.translate(0.0f, this.f0);
        int j0 = j0();
        r1a r1aVar = this.c0;
        if (j0 != 0) {
            r1aVar.c = (this.b.left + j0) - r1aVar.f;
            canvas.save();
            canvas.translate(j0, 0.0f);
            r1aVar.m(canvas, i, f);
            canvas.restore();
        } else {
            r1aVar.m(canvas, i, f);
        }
        canvas.restore();
    }

    @Override // o0a
    public boolean Z(MotionEvent motionEvent) {
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -this.f0);
        boolean t = this.c0.t(motionEvent);
        motionEvent.offsetLocation(j0, this.f0);
        return t;
    }

    @Override // o0a, zv7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // o0a
    public final void a0(int i, int i2, int i3) {
        super.a0(i, i2 + this.f0, i3);
        int j0 = j0();
        if (j0 != 0) {
            r1a r1aVar = this.c0;
            r1aVar.c = (i + j0) - r1aVar.f;
        }
    }

    public final int j0() {
        int M;
        int r;
        Rect rect = this.b;
        r1a r1aVar = this.c0;
        boolean z = this.e0;
        s1a s1aVar = this.a;
        if (z) {
            M = (((s1aVar.C + s1aVar.T) - s1aVar.S) - r1aVar.r()) / 2;
            r = rect.left;
        } else {
            if (!s1aVar.H()) {
                return 0;
            }
            M = (((s1aVar.C + s1aVar.T) - cn.M(14.0f)) - rect.right) - rect.left;
            r = r1aVar.r();
        }
        return M - r;
    }

    public final void k0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        h0();
    }

    @Override // o0a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        o0a.m(spannableStringBuilder, this.c0, this.d0);
    }

    @Override // o0a
    public final boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        if (!this.c0.o(characterStyle, g0aVar)) {
            return false;
        }
        Rect rect = this.b;
        g0aVar.e = (j0() + rect.left) - r0.f;
        g0aVar.f = i + rect.top + this.f0;
        return true;
    }

    @Override // o0a
    public final boolean w() {
        return this.e0;
    }
}
