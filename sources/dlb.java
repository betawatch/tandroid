// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dlb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlb(xlb xlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = xlbVar;
                super(null);
                this.currentAccount = xlbVar.c;
                break;
            default:
                this.b = xlbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
        }
        return xlbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ayb getResourceProvider() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(xlbVar.a, (byte) 8);
            default:
                return new yv0(xlbVar.a, (byte) 9);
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
