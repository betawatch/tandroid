// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rma extends FrameLayout implements gz7 {
    public final gi9 a;
    public final /* synthetic */ tma b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rma(tma tmaVar, Context context) {
        super(context);
        this.b = tmaVar;
        this.a = new gi9((byte) 3);
    }

    @Override // fz7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // gz7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tma tmaVar = this.b;
        lwb lwbVar = tmaVar.r;
        if (tmaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = lwbVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        tmaVar.setOffset(f);
        lwbVar.i0 = f;
        jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        awb awbVar = lwbVar.w;
        if (awbVar != null) {
            awbVar.invalidate();
        }
    }

    @Override // fz7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // fz7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // fz7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        tma tmaVar = this.b;
        lwb lwbVar = tmaVar.r;
        if (tmaVar.y <= 0) {
            float f = lwbVar.i0;
            float f2 = tmaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            tmaVar.setOffset(f2);
            lwbVar.i0 = f2;
            jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            awb awbVar = lwbVar.w;
            if (awbVar != null) {
                awbVar.invalidate();
            }
        }
    }

    @Override // fz7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
