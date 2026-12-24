// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t1a extends p1a {
    public final s2a c0;
    public final s2a d0;
    public final boolean e0;
    public final w6c[] f0;

    public t1a(t2a t2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(t2aVar, rect, i);
        s2a s2aVar = !TextUtils.isEmpty(spannableStringBuilder) ? new s2a(t2aVar, spannableStringBuilder, this.c) : null;
        this.c0 = s2aVar;
        s2a s2aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new s2a(t2aVar, spannableStringBuilder2, this.c);
        this.d0 = s2aVar2;
        this.e0 = t2aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (s2aVar != null) {
            arrayList.add(s2aVar);
        }
        if (s2aVar2 != null) {
            arrayList.add(s2aVar2);
        }
        this.f0 = (w6c[]) arrayList.toArray(new w6c[0]);
    }

    @Override // p1a
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        s2a s2aVar = this.c0;
        int k0 = k0() + (s2aVar != null ? s2aVar.b.getHeight() : 0) + i;
        s2a s2aVar2 = this.d0;
        return k0 + (s2aVar2 != null ? s2aVar2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // p1a
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        s2a s2aVar = this.d0;
        if (s2aVar != null) {
            i = s2aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            s2a s2aVar2 = this.c0;
            if (s2aVar2 != null) {
                return s2aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // p1a
    public final int L() {
        s2a s2aVar = this.c0;
        int max = s2aVar != null ? Math.max(0, s2aVar.r()) : 0;
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            max = Math.max(max, s2aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // p1a
    public final w6c[] M() {
        return this.f0;
    }

    @Override // p1a
    public final void U() {
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.k(this.b0);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.k(this.b0);
        }
    }

    @Override // p1a
    public final void W() {
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.h(this.b0);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.h(this.b0);
        }
    }

    @Override // p1a
    public final void X(Canvas canvas) {
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.d(canvas, s2aVar.W);
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (s2aVar != null ? s2aVar.b.getHeight() : 0));
            s2aVar2.d(canvas, s2aVar2.W);
            canvas.restore();
        }
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        s2a s2aVar = this.c0;
        int height = s2aVar != null ? s2aVar.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (s2aVar != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = s2aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = s2aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // p1a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        s2a s2aVar = this.c0;
        if (s2aVar != null) {
            s2aVar.c = i - s2aVar.f;
            s2aVar.d = i2;
            s2aVar.e = i3;
        }
        s2a s2aVar2 = this.d0;
        if (s2aVar2 != null) {
            s2aVar2.c = (j0() + i) - s2aVar2.f;
            s2aVar2.d = k0() + (s2aVar != null ? s2aVar.b.getHeight() : 0) + i2;
            s2aVar2.e = i3;
        }
    }

    public final int j0() {
        s2a s2aVar = this.d0;
        if (s2aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - s2aVar.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return cn.M(4.0f);
    }

    @Override // p1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        p1a.m(spannableStringBuilder, this.c0, null);
        s2a s2aVar = this.d0;
        if (s2aVar == null || (staticLayout = s2aVar.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // p1a
    public final boolean w() {
        return false;
    }
}
