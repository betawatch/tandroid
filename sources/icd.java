// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class icd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcd b;

    public /* synthetic */ icd(mcd mcdVar, byte b) {
        this.a = b;
        this.b = mcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mcd mcdVar = this.b;
        switch (b) {
            case 0:
                sk2 sk2Var = mcdVar.a;
                if (sk2Var.getParent() instanceof View) {
                    ((View) sk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                mcdVar.v();
                break;
        }
    }
}
