// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class p9a extends FrameLayout implements ep7 {
    public final w59 a;
    public final /* synthetic */ r9a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9a(r9a r9aVar, Context context) {
        super(context);
        this.b = r9aVar;
        this.a = new w59((byte) 3);
    }

    @Override // dp7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // ep7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        r9a r9aVar = this.b;
        hib hibVar = r9aVar.r;
        if (r9aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = hibVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        r9aVar.setOffset(f);
        hibVar.f0 = f;
        ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        whb whbVar = hibVar.w;
        if (whbVar != null) {
            whbVar.invalidate();
        }
    }

    @Override // dp7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // dp7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // dp7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        r9a r9aVar = this.b;
        hib hibVar = r9aVar.r;
        if (r9aVar.y <= 0) {
            float f = hibVar.f0;
            float f2 = r9aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            r9aVar.setOffset(f2);
            hibVar.f0 = f2;
            ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            whb whbVar = hibVar.w;
            if (whbVar != null) {
                whbVar.invalidate();
            }
        }
    }

    @Override // dp7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
