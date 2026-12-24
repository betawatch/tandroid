// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mj5 extends teb {
    public final /* synthetic */ byte L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj5(Context context, View view, int i, k0c k0cVar, byte b) {
        super(context, view, i, k0cVar);
        this.L = b;
    }

    @Override // teb, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.L) {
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

    @Override // teb, android.view.View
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
