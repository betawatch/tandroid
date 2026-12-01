// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class o43 extends h53 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o43(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // h53
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((r43) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((w43) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // h53
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((r43) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((w43) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
