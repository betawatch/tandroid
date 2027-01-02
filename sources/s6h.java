// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s6h implements ServiceConnection {
    public final int a;
    public final /* synthetic */ ai0 b;

    public s6h(ai0 ai0Var, int i) {
        this.b = ai0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ai0 ai0Var = this.b;
        if (iBinder == null) {
            ai0Var.z();
            return;
        }
        synchronized (ai0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            ai0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof uig)) ? new uig(iBinder) : (uig) queryLocalInterface;
        }
        ai0 ai0Var2 = this.b;
        int i = this.a;
        jjh jjhVar = new jjh(ai0Var2, 0, null);
        bpg bpgVar = ai0Var2.k;
        bpgVar.sendMessage(bpgVar.obtainMessage(7, i, -1, jjhVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ai0 ai0Var = this.b;
        synchronized (ai0Var.m) {
            ai0Var.n = null;
        }
        ai0 ai0Var2 = this.b;
        int i = this.a;
        bpg bpgVar = ai0Var2.k;
        bpgVar.sendMessage(bpgVar.obtainMessage(6, i, 1));
    }
}
