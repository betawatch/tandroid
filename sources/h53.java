// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h53 extends a63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // a63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((k53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((p53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // a63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((k53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((p53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
