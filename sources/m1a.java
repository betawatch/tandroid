// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class m1a extends i1a {
    public final l2a c0;
    public final l2a d0;
    public final boolean e0;
    public final aqd[] f0;

    public m1a(m2a m2aVar, Rect rect, int i, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(m2aVar, rect, i);
        l2a l2aVar = !TextUtils.isEmpty(spannableStringBuilder) ? new l2a(m2aVar, spannableStringBuilder, this.c) : null;
        this.c0 = l2aVar;
        l2a l2aVar2 = TextUtils.isEmpty(spannableStringBuilder2) ? null : new l2a(m2aVar, spannableStringBuilder2, this.c);
        this.d0 = l2aVar2;
        this.e0 = m2aVar.H();
        ArrayList arrayList = new ArrayList(2);
        if (l2aVar != null) {
            arrayList.add(l2aVar);
        }
        if (l2aVar2 != null) {
            arrayList.add(l2aVar2);
        }
        this.f0 = (aqd[]) arrayList.toArray(new aqd[0]);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        int i = rect.top;
        l2a l2aVar = this.c0;
        int k0 = k0() + (l2aVar != null ? l2aVar.b.getHeight() : 0) + i;
        l2a l2aVar2 = this.d0;
        return k0 + (l2aVar2 != null ? l2aVar2.b.getHeight() : 0) + rect.bottom;
    }

    @Override // i1a
    public final int K() {
        int i;
        int i2;
        Rect rect = this.b;
        l2a l2aVar = this.d0;
        if (l2aVar != null) {
            i = l2aVar.q() + rect.left;
            i2 = rect.right;
        } else {
            i = rect.left;
            l2a l2aVar2 = this.c0;
            if (l2aVar2 != null) {
                return l2aVar2.q() + i + rect.right;
            }
            i2 = rect.right;
        }
        return i + i2;
    }

    @Override // i1a
    public final int L() {
        l2a l2aVar = this.c0;
        int max = l2aVar != null ? Math.max(0, l2aVar.r()) : 0;
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            max = Math.max(max, l2aVar2.r());
        }
        Rect rect = this.b;
        return rect.left + max + rect.right;
    }

    @Override // i1a
    public final aqd[] M() {
        return this.f0;
    }

    @Override // i1a
    public final void U() {
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.k(this.b0);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.k(this.b0);
        }
    }

    @Override // i1a
    public final void W() {
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.h(this.b0);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.h(this.b0);
        }
    }

    @Override // i1a
    public final void X(Canvas canvas) {
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.d(canvas, l2aVar.W);
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            canvas.save();
            canvas.translate(j0(), k0() + (l2aVar != null ? l2aVar.b.getHeight() : 0));
            l2aVar2.d(canvas, l2aVar2.W);
            canvas.restore();
        }
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        l2a l2aVar = this.c0;
        int height = l2aVar != null ? l2aVar.b.getHeight() : 0;
        int k0 = k0();
        float y = motionEvent.getY();
        int i = this.b.top;
        float f = y - i;
        if (l2aVar != null && f >= 0.0f && f < height) {
            motionEvent.offsetLocation(0.0f, -i);
            boolean t = l2aVar.t(motionEvent);
            motionEvent.offsetLocation(0.0f, r5.top);
            return t;
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 == null || f < height + k0) {
            return false;
        }
        int j0 = j0();
        motionEvent.offsetLocation(-j0, -r6);
        boolean t2 = l2aVar2.t(motionEvent);
        motionEvent.offsetLocation(j0, i + height + k0);
        return t2;
    }

    @Override // i1a
    public final void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        l2a l2aVar = this.c0;
        if (l2aVar != null) {
            l2aVar.c = i - l2aVar.f;
            l2aVar.d = i2;
            l2aVar.e = i3;
        }
        l2a l2aVar2 = this.d0;
        if (l2aVar2 != null) {
            l2aVar2.c = (j0() + i) - l2aVar2.f;
            l2aVar2.d = k0() + (l2aVar != null ? l2aVar.b.getHeight() : 0) + i2;
            l2aVar2.e = i3;
        }
    }

    public final int j0() {
        l2a l2aVar = this.d0;
        if (l2aVar == null || !this.e0) {
            return 0;
        }
        int i = this.a.C;
        Rect rect = this.b;
        return Math.max(0, ((i - rect.left) - rect.right) - l2aVar.r());
    }

    public final int k0() {
        if (this.c0 == null || this.d0 == null) {
            return 0;
        }
        return an.M(4.0f);
    }

    @Override // i1a
    public final void l(SpannableStringBuilder spannableStringBuilder) {
        StaticLayout staticLayout;
        i1a.m(spannableStringBuilder, this.c0, null);
        l2a l2aVar = this.d0;
        if (l2aVar == null || (staticLayout = l2aVar.b) == null || TextUtils.isEmpty(staticLayout.getText())) {
            return;
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append(staticLayout.getText());
    }

    @Override // i1a
    public final boolean w() {
        return false;
    }
}
