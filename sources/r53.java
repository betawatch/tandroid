// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class r53 extends k63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // k63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((u53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((z53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // k63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((u53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((z53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
