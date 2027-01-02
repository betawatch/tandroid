// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ mi6(ui6 ui6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ui6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        switch (this.a) {
            case 0:
                ui6 ui6Var = this.b;
                if (tLObject == null) {
                    if (bvbVar != null && bvbVar.text != null) {
                        pm.h3(new hh6(ui6Var, bvbVar, (byte) 5));
                        break;
                    }
                } else {
                    pm.h3(new yh6(ui6Var, this.c, tLObject, (byte) 4));
                    break;
                }
                break;
            default:
                pm.h3(new x95((Object) this.b, (Object) bvbVar, (Object) this.c, (Object) tLObject, (byte) 18));
                break;
        }
    }
}
