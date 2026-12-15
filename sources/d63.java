// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class d63 extends w63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d63(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // w63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((g63) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((l63) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // w63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((g63) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((l63) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
