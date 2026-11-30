// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class pdb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pdb(jeb jebVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = jebVar;
                super(null);
                this.currentAccount = jebVar.c;
                break;
            default:
                this.b = jebVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, yr5
    public final Activity getParentActivity() {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
        }
        return jebVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                return new pu0(jebVar.a, (byte) 8);
            default:
                return new pu0(jebVar.a, (byte) 9);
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
