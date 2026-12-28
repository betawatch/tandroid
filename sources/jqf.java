// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jqf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lqf b;

    public /* synthetic */ jqf(lqf lqfVar, byte b) {
        this.a = b;
        this.b = lqfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lqf lqfVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lqfVar.getResourceProvider(), lqfVar.getParentActivity());
                alertDialog$Builder.a.X = ki6.M0(2131742567, null);
                h50.v(null, 2131747396, alertDialog$Builder, null);
                break;
            default:
                lqfVar.l0();
                break;
        }
    }
}
