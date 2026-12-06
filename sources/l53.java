// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class l53 extends e63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // e63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((o53) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((t53) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // e63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((o53) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((t53) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
