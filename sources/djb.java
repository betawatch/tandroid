// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class djb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djb(xjb xjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = xjbVar;
                super(null);
                this.currentAccount = xjbVar.c;
                break;
            default:
                this.b = xjbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
        }
        return xjbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                return new gw0(xjbVar.a, (byte) 8);
            default:
                return new gw0(xjbVar.a, (byte) 9);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        byte b = this.a;
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 0:
                this.b.T();
                return false;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 1:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }
}
