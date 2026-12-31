// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class udb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public udb(neb nebVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nebVar;
                super(null);
                this.currentAccount = nebVar.c;
                break;
            default:
                this.b = nebVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
        }
        return nebVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                return new vv0(nebVar.a, (byte) 8);
            default:
                return new vv0(nebVar.a, (byte) 9);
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
