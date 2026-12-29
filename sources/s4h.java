// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s4h extends tag {
    public final IBinder g;
    public final /* synthetic */ hi0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4h(hi0 hi0Var, int i, IBinder iBinder, Bundle bundle) {
        super(hi0Var, i, bundle);
        this.h = hi0Var;
        this.g = iBinder;
    }

    @Override // tag
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            ryh.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            hi0 hi0Var = this.h;
            String l = hi0Var.l();
            ovf ovfVar = hi0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = hi0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = hi0Var.b(iBinder);
            if (b == null || !(hi0Var.y(2, 4, b) || hi0Var.y(3, 4, b))) {
                return false;
            }
            hi0Var.z = null;
            Bundle g = hi0Var.g();
            if (ovfVar == null) {
                return true;
            }
            ((x75) ovfVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // tag
    public final void b(wu2 wu2Var) {
        hi0 hi0Var = this.h;
        q8b q8bVar = hi0Var.u;
        if (q8bVar != null) {
            ((y75) q8bVar.b).onConnectionFailed(wu2Var);
        }
        hi0Var.s(wu2Var);
    }
}
