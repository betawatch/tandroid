// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class agb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agb(ugb ugbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ugbVar;
                super(null);
                this.currentAccount = ugbVar.c;
                break;
            default:
                this.b = ugbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
        }
        return ugbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ysb getResourceProvider() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                return new bv0(ugbVar.a, (byte) 8);
            default:
                return new bv0(ugbVar.a, (byte) 9);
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
