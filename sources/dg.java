// default package

import android.os.Bundle;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;
    public final /* synthetic */ e c;
    public final /* synthetic */ AlertDialog$Builder d;

    public /* synthetic */ dg(s8d s8dVar, e eVar, AlertDialog$Builder alertDialog$Builder, byte b) {
        this.a = b;
        this.b = s8dVar;
        this.c = eVar;
        this.d = alertDialog$Builder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        AlertDialog$Builder alertDialog$Builder = this.d;
        e eVar = this.c;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                }
                alertDialog$Builder.a.M0.run();
                break;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", s8dVar.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    eVar.presentFragment(new ProfileActivity(bundle2, null));
                }
                alertDialog$Builder.a.M0.run();
                break;
        }
    }
}
