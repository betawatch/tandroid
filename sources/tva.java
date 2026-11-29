// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ tva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.e2();
                break;
            case 1:
                sxaVar.onBackPressed();
                break;
            case 2:
                sxaVar.U1(false);
                break;
            case 3:
                sxaVar.g2();
                break;
            case 4:
                sxaVar.onBackPressed();
                break;
            default:
                sxaVar.Y1();
                break;
        }
    }
}
