// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qo5 extends ilb {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo5(Context context, View view, int i, bqd bqdVar, byte b) {
        super(context, view, i, bqdVar);
        this.O = b;
    }

    @Override // ilb, android.view.ViewGroup, android.view.View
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

    @Override // ilb, android.view.View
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
