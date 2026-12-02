// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class of5 extends a8b {
    public final /* synthetic */ byte L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ of5(Context context, View view, int i, atb atbVar, byte b) {
        super(context, view, i, atbVar);
        this.L = b;
    }

    @Override // a8b, android.view.ViewGroup, android.view.View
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

    @Override // a8b, android.view.View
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
