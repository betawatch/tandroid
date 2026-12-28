// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hca extends FrameLayout implements xr7 {
    public final b99 a;
    public final /* synthetic */ jca b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hca(jca jcaVar, Context context) {
        super(context);
        this.b = jcaVar;
        this.a = new b99((byte) 3);
    }

    @Override // wr7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // xr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jca jcaVar = this.b;
        qkb qkbVar = jcaVar.r;
        if (jcaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = qkbVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        jcaVar.setOffset(f);
        qkbVar.i0 = f;
        bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        fkb fkbVar = qkbVar.w;
        if (fkbVar != null) {
            fkbVar.invalidate();
        }
    }

    @Override // wr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // wr7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // wr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        jca jcaVar = this.b;
        qkb qkbVar = jcaVar.r;
        if (jcaVar.y <= 0) {
            float f = qkbVar.i0;
            float f2 = jcaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            jcaVar.setOffset(f2);
            qkbVar.i0 = f2;
            bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            fkb fkbVar = qkbVar.w;
            if (fkbVar != null) {
                fkbVar.invalidate();
            }
        }
    }

    @Override // wr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
