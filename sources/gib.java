// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gib implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lib b;

    public /* synthetic */ gib(lib libVar, byte b) {
        this.a = b;
        this.b = libVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lib libVar = this.b;
        switch (b) {
            case 0:
                libVar.U0();
                break;
            default:
                libVar.X0();
                break;
        }
    }
}
