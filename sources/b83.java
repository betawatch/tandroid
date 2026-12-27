// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class b83 extends u83 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b83(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // u83
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentHeight = ((e83) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((j83) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // u83
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentWidth = ((e83) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((j83) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
