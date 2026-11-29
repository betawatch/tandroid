// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pbb b;

    public /* synthetic */ kbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.a1();
                break;
            default:
                pbbVar.d1();
                break;
        }
    }
}
