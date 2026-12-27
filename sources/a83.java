// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class a83 extends t83 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a83(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // t83
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentHeight = ((d83) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((i83) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // t83
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentWidth = ((d83) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((i83) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
