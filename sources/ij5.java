// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ij5 extends scb {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij5(Context context, View view, int i, ule uleVar, byte b) {
        super(context, view, i, uleVar);
        this.O = b;
    }

    @Override // scb, android.view.ViewGroup, android.view.View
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

    @Override // scb, android.view.View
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
