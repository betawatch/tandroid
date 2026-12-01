// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pf5 extends z7b {
    public final /* synthetic */ byte L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pf5(Context context, View view, int i, ysb ysbVar, byte b) {
        super(context, view, i, ysbVar);
        this.L = b;
    }

    @Override // z7b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.L) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().w0(false);
                break;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().w0(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // z7b, android.view.View
    public final void setVisibility(int i) {
        switch (this.L) {
            case 2:
                super.setVisibility(i);
                if (i != 0) {
                    e(false, false);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
