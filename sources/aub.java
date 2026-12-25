// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class aub extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aub(uub uubVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = uubVar;
                super(null);
                this.currentAccount = uubVar.c;
                break;
            default:
                this.b = uubVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
        }
        return uubVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final z6c getResourceProvider() {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                return new kx0(uubVar.a, (byte) 8);
            default:
                return new kx0(uubVar.a, (byte) 9);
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
