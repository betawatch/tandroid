// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gj5 extends zab {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj5(Context context, View view, int i, wie wieVar, byte b) {
        super(context, view, i, wieVar);
        this.O = b;
    }

    @Override // zab, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                break;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // zab, android.view.View
    public final void setVisibility(int i) {
        switch (this.O) {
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
