// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mjb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(gkb gkbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = gkbVar;
                super(null);
                this.currentAccount = gkbVar.c;
                break;
            default:
                this.b = gkbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, lw5
    public final Activity getParentActivity() {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
        }
        return gkbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final iwb getResourceProvider() {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(gkbVar.a, (byte) 8);
            default:
                return new yv0(gkbVar.a, (byte) 9);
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
