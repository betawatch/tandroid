// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class r33 extends k43 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r33(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // k43
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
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
        byte b = this.T;
        FrameLayout frameLayout = this.U;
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
