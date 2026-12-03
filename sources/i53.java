// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class i53 extends b63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // b63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((l53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((q53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // b63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((l53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((q53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
