// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rla extends FrameLayout implements sy7 {
    public final gh9 a;
    public final /* synthetic */ tla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(tla tlaVar, Context context) {
        super(context);
        this.b = tlaVar;
        this.a = new gh9((byte) 3);
    }

    @Override // ry7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // sy7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        tla tlaVar = this.b;
        nvb nvbVar = tlaVar.r;
        if (tlaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = nvbVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        tlaVar.setOffset(f);
        nvbVar.i0 = f;
        jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        cvb cvbVar = nvbVar.w;
        if (cvbVar != null) {
            cvbVar.invalidate();
        }
    }

    @Override // ry7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // ry7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // ry7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        tla tlaVar = this.b;
        nvb nvbVar = tlaVar.r;
        if (tlaVar.y <= 0) {
            float f = nvbVar.i0;
            float f2 = tlaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            tlaVar.setOffset(f2);
            nvbVar.i0 = f2;
            jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            cvb cvbVar = nvbVar.w;
            if (cvbVar != null) {
                cvbVar.invalidate();
            }
        }
    }

    @Override // ry7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
