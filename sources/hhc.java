// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mhc b;

    public /* synthetic */ hhc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                new a19((e) mhcVar, 11, false).show();
                break;
            default:
                mhcVar.e.requestFocus();
                cn.I3(mhcVar.e);
                break;
        }
    }
}
