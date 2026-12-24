// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class bfa extends FrameLayout implements us7 {
    public final mb9 a;
    public final /* synthetic */ dfa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bfa(dfa dfaVar, Context context) {
        super(context);
        this.b = dfaVar;
        this.a = new mb9((byte) 3);
    }

    @Override // ts7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // us7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        dfa dfaVar = this.b;
        qob qobVar = dfaVar.r;
        if (dfaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = qobVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        dfaVar.setOffset(f);
        qobVar.f0 = f;
        vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        fob fobVar = qobVar.w;
        if (fobVar != null) {
            fobVar.invalidate();
        }
    }

    @Override // ts7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // ts7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // ts7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        dfa dfaVar = this.b;
        qob qobVar = dfaVar.r;
        if (dfaVar.y <= 0) {
            float f = qobVar.f0;
            float f2 = dfaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            dfaVar.setOffset(f2);
            qobVar.f0 = f2;
            vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            fob fobVar = qobVar.w;
            if (fobVar != null) {
                fobVar.invalidate();
            }
        }
    }

    @Override // ts7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
