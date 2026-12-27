// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ttb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ttb(nub nubVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nubVar;
                super(null);
                this.currentAccount = nubVar.c;
                break;
            default:
                this.b = nubVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
        }
        return nubVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                return new gx0(nubVar.a, (byte) 8);
            default:
                return new gx0(nubVar.a, (byte) 9);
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
