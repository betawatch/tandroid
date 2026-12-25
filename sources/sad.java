// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sad implements x2e {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public sad(Context context, Looper looper, yzb yzbVar) {
        this.c = new f5b(context.getApplicationContext(), (byte) 7);
        this.d = yzbVar.a(looper, null);
        this.e = yzbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        a0c a0cVar = (a0c) this.d;
        byte b = 5;
        if (z && z2) {
            a0cVar.f(new n64(this, z, z2, b));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((a0c) this.e).g(new l9d(this, atomicBoolean, b), 1000L);
        a0cVar.f(new dd1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // x2e
    public final ArrayList e(t26 t26Var) {
        if (((ywf) this.e) == null) {
            zzb();
        }
        ywf ywfVar = (ywf) this.e;
        rjf.h(ywfVar);
        if (!this.a) {
            try {
                ywfVar.V(ywfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new st7("Failed to init thin image labeler.", e);
            }
        }
        int i = t26Var.b;
        int i2 = t26Var.c;
        int a = xqe.a(t26Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = t26Var.a;
        rjf.h(bitmap);
        m68 m68Var = new m68(bitmap);
        try {
            Parcel R = ywfVar.R();
            int i3 = d8e.a;
            R.writeStrongBinder(m68Var);
            R.writeInt(1);
            int r = nlf.r(R, 20293);
            nlf.q(R, 1, 4);
            R.writeInt(-1);
            nlf.q(R, 2, 4);
            R.writeInt(i);
            nlf.q(R, 3, 4);
            R.writeInt(i2);
            nlf.q(R, 4, 4);
            R.writeInt(a);
            nlf.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            nlf.s(R, r);
            Parcel T = ywfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(hxf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                hxf hxfVar = (hxf) obj;
                arrayList.add(new sy5(hxfVar.b, hxfVar.d, hxfVar.a, hxfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new st7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // x2e
    public final void zzb() {
        exf axfVar;
        Context context = (Context) this.c;
        if (((ywf) this.e) != null) {
            return;
        }
        try {
            IBinder b = pz3.c(context, pz3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = dxf.b;
            if (b == null) {
                axfVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                axfVar = queryLocalInterface instanceof exf ? (exf) queryLocalInterface : new axf(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((axf) axfVar).Z(new m68(context), new mxf(((vy5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new st7("Failed to create thin image labeler.", e);
        } catch (mz3 unused) {
            if (!this.b) {
                s98.a(context);
                this.b = true;
            }
            throw new st7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // x2e
    public final void zzc() {
        ywf ywfVar = (ywf) this.e;
        if (ywfVar != null) {
            try {
                ywfVar.V(ywfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public sad(Context context, vy5 vy5Var) {
        this.c = context;
        this.d = vy5Var;
    }
}
