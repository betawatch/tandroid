// default package

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q0a implements ServiceConnection {
    public zo5 a;
    public final /* synthetic */ r0a b;

    public q0a(r0a r0aVar) {
        this.b = r0aVar;
    }

    public final boolean a() {
        return this.a != null;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        zo5 zo5Var = this.a;
        if (zo5Var != null) {
            xo5 xo5Var = (xo5) zo5Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = jm2.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = xo5Var.a(obtain, 1);
            boolean z = a.readInt() != 0;
            a.recycle();
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zo5 xo5Var;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = yo5.a;
        if (iBinder == null) {
            xo5Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            xo5Var = queryLocalInterface instanceof zo5 ? (zo5) queryLocalInterface : new xo5(iBinder);
        }
        this.a = xo5Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
        if (this.b.a) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
