// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class alb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alb(ulb ulbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ulbVar;
                super(null);
                this.currentAccount = ulbVar.c;
                break;
            default:
                this.b = ulbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
        }
        return ulbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yxb getResourceProvider() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(ulbVar.a, (byte) 8);
            default:
                return new yv0(ulbVar.a, (byte) 9);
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
