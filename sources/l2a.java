// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class l2a extends p1a {
    public final s2a c0;
    public final s2a d0;
    public final s2a[] e0;
    public final boolean f0;

    public l2a(t2a t2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2, Layout.Alignment alignment) {
        super(t2aVar, rect, i);
        this.f0 = alignment == Layout.Alignment.ALIGN_CENTER;
        s2a s2aVar = new s2a(t2aVar, spannableStringBuilder, this.c, alignment);
        this.c0 = s2aVar;
        s2a s2aVar2 = !TextUtils.isEmpty(spannableStringBuilder2) ? new s2a(t2aVar, spannableStringBuilder2, this.c, alignment) : null;
        this.d0 = s2aVar2;
        this.e0 = s2aVar2 == null ? new s2a[]{s2aVar} : new s2a[]{s2aVar, s2aVar2};
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        int j0 = j0() + this.c0.b.getHeight() + rect.top;
        s2a s2aVar = this.d0;
        return j0 + (s2aVar != null ? s2aVar.b.getHeight() : 0) + rect.bottom;
    }

    @Override // p1a
    public final int K() {
        s2a s2aVar = this.d0;
        if (s2aVar == null) {
            s2aVar = this.c0;
        }
        Rect rect = this.b;
        return s2aVar.q() + rect.left + rect.right;
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        int i = rect.left;
        int r = this.c0.r();
        s2a s2aVar = this.d0;
        return Math.max(r, s2aVar != null ? s2aVar.r() : 0) + i + rect.right;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.e0;
    }

    @Override // p1a
    public final void U() {
        this.c0.k(this.b0);
        s2a s2aVar = this.d0;
        if (s2aVar != null) {
            s2aVar.k(this.b0);
        }
    }

    @Override // p1a
    public final void W() {
        this.c0.h(this.b0);
        s2a s2aVar = this.d0;
        if (s2aVar != null) {
            s2aVar.h(this.b0);
        }
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        canvas.save();
        s2a s2aVar = this.c0;
        canvas.translate(k0(s2aVar), 0.0f);
        s2aVar.d(canvas, s2aVar.W);
        canvas.restore();
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            canvas.save();
            canvas.translate(k0(s2aVar2), j0() + s2aVar.b.getHeight());
            s2aVar2.d(canvas, s2aVar2.W);
            canvas.restore();
        }
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        int i;
        s2a s2aVar = this.c0;
        int height = s2aVar.b.getHeight();
        float y = motionEvent.getY();
        int i2 = 0;
        if (y < 0.0f || y >= height) {
            s2aVar = this.d0;
            if (s2aVar == null || y < j0() + height) {
                return false;
            }
            int k0 = k0(s2aVar);
            i2 = j0() + height;
            i = k0;
        } else {
            i = k0(s2aVar);
        }
        motionEvent.offsetLocation(-i, -i2);
        boolean t = s2aVar.t(motionEvent);
        motionEvent.offsetLocation(i, i2);
        return t;
    }

    @Override // p1a, nw7
    public final Layout a() {
        return this.c0.b;
    }

    @Override // p1a
    public final void a0(int i, int i2, int i3) {
        s2a s2aVar = this.c0;
        s2aVar.c = (k0(s2aVar) + i) - s2aVar.f;
        s2aVar.d = i2;
        s2aVar.e = i3;
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.c = (k0(s2aVar2) + i) - s2aVar2.f;
            s2aVar2.d = j0() + s2aVar.b.getHeight() + i2;
            s2aVar2.e = i3;
        }
    }

    public final int j0() {
        if (this.d0 != null) {
            return cn.M(2.0f);
        }
        return 0;
    }

    public final int k0(s2a s2aVar) {
        int M;
        int r;
        Rect rect = this.b;
        boolean z = this.f0;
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

    @Override // p1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        p1a.m(spannableStringBuilder, null, this.e0);
    }

    @Override // p1a
    public final boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        boolean o = this.c0.o(characterStyle, h1aVar);
        Rect rect = this.b;
        if (o) {
            h1aVar.e = (k0(r0) + rect.left) - r0.f;
            h1aVar.f = i + rect.top;
            return true;
        }
        s2a s2aVar = this.d0;
        if (s2aVar == null || !s2aVar.o(characterStyle, h1aVar)) {
            return false;
        }
        h1aVar.e = (k0(s2aVar) + rect.left) - s2aVar.f;
        h1aVar.f = j0() + r0.b.getHeight() + i + rect.top;
        return true;
    }

    @Override // p1a
    public final boolean w() {
        return this.f0;
    }
}
