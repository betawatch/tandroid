// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gch extends iig {
    public final IBinder g;
    public final /* synthetic */ bi0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gch(bi0 bi0Var, int i, IBinder iBinder, Bundle bundle) {
        super(bi0Var, i, bundle);
        this.h = bi0Var;
        this.g = iBinder;
    }

    @Override // iig
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            z6i.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            bi0 bi0Var = this.h;
            String l = bi0Var.l();
            w6b w6bVar = bi0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = bi0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = bi0Var.b(iBinder);
            if (b == null || !(bi0Var.y(2, 4, b) || bi0Var.y(3, 4, b))) {
                return false;
            }
            bi0Var.z = null;
            Bundle g = bi0Var.g();
            if (w6bVar == null) {
                return true;
            }
            ((c55) w6bVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // iig
    public final void b(gt2 gt2Var) {
        bi0 bi0Var = this.h;
        ina inaVar = bi0Var.u;
        if (inaVar != null) {
            ((d55) inaVar.b).onConnectionFailed(gt2Var);
        }
        bi0Var.s(gt2Var);
    }
}
