// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hib extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hib(bjb bjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bjbVar;
                super(null);
                this.currentAccount = bjbVar.c;
                break;
            default:
                this.b = bjbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
        }
        return bjbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hvb getResourceProvider() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                return new ov0(bjbVar.a, (byte) 8);
            default:
                return new ov0(bjbVar.a, (byte) 9);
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
