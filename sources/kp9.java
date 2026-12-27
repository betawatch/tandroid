// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kp9 implements IBinder.DeathRecipient {
    public final Messenger a;
    public final de b;
    public final Messenger c;
    public int f;
    public int h;
    public final /* synthetic */ qp9 r;
    public int d = 1;
    public int e = 1;
    public final SparseArray n = new SparseArray();

    public kp9(qp9 qp9Var, Messenger messenger) {
        this.r = qp9Var;
        this.a = messenger;
        de deVar = new de(this);
        this.b = deVar;
        this.c = new Messenger(deVar);
    }

    public final void a(int i) {
        int i2 = this.d;
        this.d = i2 + 1;
        b(5, i2, i, null, null);
    }

    public final boolean b(int i, int i2, int i3, Object obj, Bundle bundle) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.arg1 = i2;
        obtain.arg2 = i3;
        obtain.obj = obj;
        obtain.setData(bundle);
        obtain.replyTo = this.c;
        try {
            this.a.send(obtain);
            return true;
        } catch (DeadObjectException unused) {
            return false;
        } catch (RemoteException e) {
            if (i == 2) {
                return false;
            }
            Log.e("MediaRouteProviderProxy", "Could not send message to service.", e);
            return false;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.r.s.post(new jp9(this, (byte) 1));
    }

    public final void c(int i, int i2) {
        Bundle i3 = dd9.i(i2, "volume");
        int i4 = this.d;
        this.d = i4 + 1;
        b(7, i4, i, null, i3);
    }

    public final void d(int i, int i2) {
        Bundle i3 = dd9.i(i2, "volume");
        int i4 = this.d;
        this.d = i4 + 1;
        b(8, i4, i, null, i3);
    }
}
