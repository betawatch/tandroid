// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbb b;

    public /* synthetic */ cbb(hbb hbbVar, byte b) {
        this.a = b;
        this.b = hbbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hbb hbbVar = this.b;
        switch (b) {
            case 0:
                hbbVar.a1();
                break;
            default:
                hbbVar.d1();
                break;
        }
    }
}
