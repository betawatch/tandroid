// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ugb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ugb(ohb ohbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ohbVar;
                super(null);
                this.currentAccount = ohbVar.c;
                break;
            default:
                this.b = ohbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, uu5
    public final Activity getParentActivity() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
        }
        return ohbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                return new ov0(ohbVar.a, (byte) 8);
            default:
                return new ov0(ohbVar.a, (byte) 9);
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
