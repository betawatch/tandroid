// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class r33 extends k43 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r33(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // k43
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((u33) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((z33) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // k43
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((u33) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((z33) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
