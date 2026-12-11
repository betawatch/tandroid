// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hjb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjb(bkb bkbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bkbVar;
                super(null);
                this.currentAccount = bkbVar.c;
                break;
            default:
                this.b = bkbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, jw5
    public final Activity getParentActivity() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
        }
        return bkbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ewb getResourceProvider() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(bkbVar.a, (byte) 8);
            default:
                return new yv0(bkbVar.a, (byte) 9);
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
