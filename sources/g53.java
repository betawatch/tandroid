// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class g53 extends z53 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // z53
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentHeight = ((j53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((o53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // z53
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentWidth = ((j53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((o53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
