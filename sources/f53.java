// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class f53 extends y53 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // y53
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentHeight = ((i53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((n53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // y53
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentWidth = ((i53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((n53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
