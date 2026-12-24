// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bp5 extends omb {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bp5(Context context, View view, int i, h8c h8cVar, byte b) {
        super(context, view, i, h8cVar);
        this.O = b;
    }

    @Override // omb, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                break;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // omb, android.view.View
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
