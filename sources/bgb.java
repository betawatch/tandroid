// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class bgb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgb(vgb vgbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = vgbVar;
                super(null);
                this.currentAccount = vgbVar.c;
                break;
            default:
                this.b = vgbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
        }
        return vgbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final atb getResourceProvider() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                return new bv0(vgbVar.a, (byte) 8);
            default:
                return new bv0(vgbVar.a, (byte) 9);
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
