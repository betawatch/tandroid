// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ mva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.e2();
                break;
            case 1:
                kxaVar.onBackPressed();
                break;
            case 2:
                kxaVar.U1(false);
                break;
            case 3:
                kxaVar.g2();
                break;
            case 4:
                kxaVar.onBackPressed();
                break;
            default:
                kxaVar.Y1();
                break;
        }
    }
}
