// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gq1 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm b;

    public /* synthetic */ gq1(bm bmVar, byte b) {
        this.a = b;
        this.b = bmVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.a();
                break;
            case 1:
                bmVar.a();
                break;
            default:
                bmVar.a();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.b();
                break;
            case 1:
                bmVar.b();
                break;
            default:
                bmVar.b();
                break;
        }
    }
}
