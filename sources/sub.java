// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class sub extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sub(lvb lvbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = lvbVar;
                super(null);
                this.currentAccount = lvbVar.c;
                break;
            default:
                this.b = lvbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
        }
        return lvbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                return new gx0(lvbVar.a, (byte) 8);
            default:
                return new gx0(lvbVar.a, (byte) 9);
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
