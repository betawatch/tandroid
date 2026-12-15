// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dda extends FrameLayout implements qr7 {
    public final p99 a;
    public final /* synthetic */ fda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dda(fda fdaVar, Context context) {
        super(context);
        this.b = fdaVar;
        this.a = new p99((byte) 3);
    }

    @Override // pr7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // qr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        fda fdaVar = this.b;
        qmb qmbVar = fdaVar.r;
        if (fdaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = qmbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        fdaVar.setOffset(f);
        qmbVar.f0 = f;
        ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        fmb fmbVar = qmbVar.w;
        if (fmbVar != null) {
            fmbVar.invalidate();
        }
    }

    @Override // pr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // pr7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // pr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        fda fdaVar = this.b;
        qmb qmbVar = fdaVar.r;
        if (fdaVar.y <= 0) {
            float f = qmbVar.f0;
            float f2 = fdaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            fdaVar.setOffset(f2);
            qmbVar.f0 = f2;
            ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            fmb fmbVar = qmbVar.w;
            if (fmbVar != null) {
                fmbVar.invalidate();
            }
        }
    }

    @Override // pr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
