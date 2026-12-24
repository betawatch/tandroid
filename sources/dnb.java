// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class dnb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnb(xnb xnbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = xnbVar;
                super(null);
                this.currentAccount = xnbVar.c;
                break;
            default:
                this.b = xnbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, vx5
    public final Activity getParentActivity() {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
        }
        return xnbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                return new uv0(xnbVar.a, (byte) 8);
            default:
                return new uv0(xnbVar.a, (byte) 9);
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
