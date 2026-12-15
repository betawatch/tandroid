// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tkb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(nlb nlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nlbVar;
                super(null);
                this.currentAccount = nlbVar.c;
                break;
            default:
                this.b = nlbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, fx5
    public final Activity getParentActivity() {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
        }
        return nlbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rxb getResourceProvider() {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(nlbVar.a, (byte) 8);
            default:
                return new yv0(nlbVar.a, (byte) 9);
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
