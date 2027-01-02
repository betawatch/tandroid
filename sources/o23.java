// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class o23 extends h33 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ FrameLayout U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o23(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.T = b;
        this.U = frameLayout;
    }

    @Override // h33
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentHeight = ((r23) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((w23) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // h33
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.T;
        FrameLayout frameLayout = this.U;
        switch (b) {
            case 0:
                currentWidth = ((r23) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((w23) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
