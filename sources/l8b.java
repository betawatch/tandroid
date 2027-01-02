// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l8b extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8b(e9b e9bVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = e9bVar;
                super(null);
                this.currentAccount = e9bVar.c;
                break;
            default:
                this.b = e9bVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, qs5
    public final Activity getParentActivity() {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
        }
        return e9bVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                return new rv0(e9bVar.a, (byte) 8);
            default:
                return new rv0(e9bVar.a, (byte) 9);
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
