// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class a9a extends FrameLayout implements oo7 {
    public final e59 a;
    public final /* synthetic */ c9a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(c9a c9aVar, Context context) {
        super(context);
        this.b = c9aVar;
        this.a = new e59((byte) 3);
    }

    @Override // no7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        c9a c9aVar = this.b;
        ohb ohbVar = c9aVar.r;
        if (c9aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = ohbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        c9aVar.setOffset(f);
        ohbVar.f0 = f;
        ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        dhb dhbVar = ohbVar.w;
        if (dhbVar != null) {
            dhbVar.invalidate();
        }
    }

    @Override // no7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // no7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // no7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        c9a c9aVar = this.b;
        ohb ohbVar = c9aVar.r;
        if (c9aVar.y <= 0) {
            float f = ohbVar.f0;
            float f2 = c9aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            c9aVar.setOffset(f2);
            ohbVar.f0 = f2;
            ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            dhb dhbVar = ohbVar.w;
            if (dhbVar != null) {
                dhbVar.invalidate();
            }
        }
    }

    @Override // no7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
