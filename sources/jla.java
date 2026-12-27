// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jla extends FrameLayout implements py7 {
    public final bh9 a;
    public final /* synthetic */ lla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jla(lla llaVar, Context context) {
        super(context);
        this.b = llaVar;
        this.a = new bh9((byte) 3);
    }

    @Override // oy7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        lla llaVar = this.b;
        gvb gvbVar = llaVar.r;
        if (llaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = gvbVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        llaVar.setOffset(f);
        gvbVar.i0 = f;
        fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        vub vubVar = gvbVar.w;
        if (vubVar != null) {
            vubVar.invalidate();
        }
    }

    @Override // oy7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // oy7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        lla llaVar = this.b;
        gvb gvbVar = llaVar.r;
        if (llaVar.y <= 0) {
            float f = gvbVar.i0;
            float f2 = llaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            llaVar.setOffset(f2);
            gvbVar.i0 = f2;
            fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            vub vubVar = gvbVar.w;
            if (vubVar != null) {
                vubVar.invalidate();
            }
        }
    }

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
