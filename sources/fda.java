// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fda extends FrameLayout implements sr7 {
    public final r99 a;
    public final /* synthetic */ hda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fda(hda hdaVar, Context context) {
        super(context);
        this.b = hdaVar;
        this.a = new r99((byte) 3);
    }

    @Override // rr7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // sr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        hda hdaVar = this.b;
        smb smbVar = hdaVar.r;
        if (hdaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = smbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        hdaVar.setOffset(f);
        smbVar.f0 = f;
        hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        hmb hmbVar = smbVar.w;
        if (hmbVar != null) {
            hmbVar.invalidate();
        }
    }

    @Override // rr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // rr7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // rr7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        hda hdaVar = this.b;
        smb smbVar = hdaVar.r;
        if (hdaVar.y <= 0) {
            float f = smbVar.f0;
            float f2 = hdaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            hdaVar.setOffset(f2);
            smbVar.f0 = f2;
            hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            hmb hmbVar = smbVar.w;
            if (hmbVar != null) {
                hmbVar.invalidate();
            }
        }
    }

    @Override // rr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
