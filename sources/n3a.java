// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n3a extends FrameLayout implements im7 {
    public final a29 a;
    public final /* synthetic */ p3a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3a(p3a p3aVar, Context context) {
        super(context);
        this.b = p3aVar;
        this.a = new a29((byte) 4);
    }

    @Override // hm7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // im7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        p3a p3aVar = this.b;
        v9b v9bVar = p3aVar.r;
        if (p3aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = v9bVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        p3aVar.setOffset(f);
        v9bVar.i0 = f;
        f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        l9b l9bVar = v9bVar.w;
        if (l9bVar != null) {
            l9bVar.invalidate();
        }
    }

    @Override // hm7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // hm7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // hm7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        p3a p3aVar = this.b;
        v9b v9bVar = p3aVar.r;
        if (p3aVar.y <= 0) {
            float f = v9bVar.i0;
            float f2 = p3aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            p3aVar.setOffset(f2);
            v9bVar.i0 = f2;
            f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            l9b l9bVar = v9bVar.w;
            if (l9bVar != null) {
                l9bVar.invalidate();
            }
        }
    }

    @Override // hm7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
