// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class flb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flb(zlb zlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = zlbVar;
                super(null);
                this.currentAccount = zlbVar.c;
                break;
            default:
                this.b = zlbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, kx5
    public final Activity getParentActivity() {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
        }
        return zlbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cyb getResourceProvider() {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(zlbVar.a, (byte) 8);
            default:
                return new yv0(zlbVar.a, (byte) 9);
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
