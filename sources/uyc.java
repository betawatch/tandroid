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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uyc implements xqd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public uyc(Context context, Looper looper, pqb pqbVar) {
        this.c = new jgc(context.getApplicationContext(), (byte) 4);
        this.d = pqbVar.a(looper, null);
        this.e = pqbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        rqb rqbVar = (rqb) this.d;
        byte b = 5;
        if (z && z2) {
            rqbVar.e(new k24(this, z, z2, b));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        rqb rqbVar2 = (rqb) this.e;
        rqbVar2.a.postDelayed(new qxc(this, atomicBoolean, b), 1000L);
        rqbVar.e(new pb1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // xqd
    public final ArrayList d(qw5 qw5Var) {
        if (((zkf) this.e) == null) {
            zzb();
        }
        zkf zkfVar = (zkf) this.e;
        z6f.h(zkfVar);
        if (!this.a) {
            try {
                zkfVar.V(zkfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new xm7("Failed to init thin image labeler.", e);
            }
        }
        int i = qw5Var.b;
        int i2 = qw5Var.c;
        int a = g8e.a(qw5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = qw5Var.a;
        z6f.h(bitmap);
        ez7 ez7Var = new ez7(bitmap);
        try {
            Parcel R = zkfVar.R();
            int i3 = cwd.a;
            R.writeStrongBinder(ez7Var);
            R.writeInt(1);
            int r = c9f.r(R, 20293);
            c9f.q(R, 1, 4);
            R.writeInt(-1);
            c9f.q(R, 2, 4);
            R.writeInt(i);
            c9f.q(R, 3, 4);
            R.writeInt(i2);
            c9f.q(R, 4, 4);
            R.writeInt(a);
            c9f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            c9f.s(R, r);
            Parcel T = zkfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(jlf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                jlf jlfVar = (jlf) obj;
                arrayList.add(new ps5(jlfVar.b, jlfVar.d, jlfVar.a, jlfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new xm7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // xqd
    public final void zzb() {
        glf blfVar;
        Context context = (Context) this.c;
        if (((zkf) this.e) != null) {
            return;
        }
        try {
            IBinder b = tv3.c(context, tv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = elf.b;
            if (b == null) {
                blfVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                blfVar = queryLocalInterface instanceof glf ? (glf) queryLocalInterface : new blf(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((blf) blfVar).Z(new ez7(context), new olf(((ss5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new xm7("Failed to create thin image labeler.", e);
        } catch (qv3 unused) {
            if (!this.b) {
                i28.a(context);
                this.b = true;
            }
            throw new xm7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // xqd
    public final void zzc() {
        zkf zkfVar = (zkf) this.e;
        if (zkfVar != null) {
            try {
                zkfVar.V(zkfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public uyc(Context context, ss5 ss5Var) {
        this.c = context;
        this.d = ss5Var;
    }
}
