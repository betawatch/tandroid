// default package

import android.os.Bundle;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n05 b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ tec d;

    public /* synthetic */ m05(n05 n05Var, n57 n57Var, tec tecVar, byte b) {
        this.a = b;
        this.b = n05Var;
        this.c = n57Var;
        this.d = tecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tec tecVar = this.d;
        n57 n57Var = this.c;
        n05 n05Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new m05(n05Var, n57Var, tecVar, (byte) 1));
                break;
            default:
                nb2 nb2Var = n05Var.c;
                if (n57.E0(n57Var.k) != (-tecVar.channel_id)) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tecVar.channel_id);
                    bundle.putInt("message_id", tecVar.launch_msg_id);
                    LaunchActivity.R().presentFragment(new ku1(bundle));
                    break;
                } else {
                    nb2Var.getDelegate().Z(nb2Var, tecVar.launch_msg_id, 0.0f, 0.0f, false);
                    break;
                }
        }
    }
}
