// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qib extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qib(kjb kjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = kjbVar;
                super(null);
                this.currentAccount = kjbVar.c;
                break;
            default:
                this.b = kjbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, hv5
    public final Activity getParentActivity() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
        }
        return kjbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                return new tv0(kjbVar.a, (byte) 8);
            default:
                return new tv0(kjbVar.a, (byte) 9);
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
