// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class tgb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nhb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgb(nhb nhbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nhbVar;
                super(null);
                this.currentAccount = nhbVar.c;
                break;
            default:
                this.b = nhbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, su5
    public final Activity getParentActivity() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
        }
        return nhbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rtb getResourceProvider() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                return new nv0(nhbVar.a, (byte) 8);
            default:
                return new nv0(nhbVar.a, (byte) 9);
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
