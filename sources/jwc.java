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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jwc implements ood {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public jwc(Context context, Looper looper, eob eobVar) {
        this.c = new wqb(context.getApplicationContext(), (byte) 3);
        this.d = eobVar.a(looper, null);
        this.e = eobVar.a(Looper.getMainLooper(), null);
    }

    @Override // ood
    public final ArrayList a(lu5 lu5Var) {
        if (((qif) this.e) == null) {
            zzb();
        }
        qif qifVar = (qif) this.e;
        n4f.h(qifVar);
        if (!this.a) {
            try {
                qifVar.V(qifVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new bl7("Failed to init thin image labeler.", e);
            }
        }
        int i = lu5Var.b;
        int i2 = lu5Var.c;
        int a = f5e.a(lu5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = lu5Var.a;
        n4f.h(bitmap);
        ix7 ix7Var = new ix7(bitmap);
        try {
            Parcel R = qifVar.R();
            int i3 = utd.a;
            R.writeStrongBinder(ix7Var);
            R.writeInt(1);
            int r = q6f.r(R, 20293);
            q6f.q(R, 1, 4);
            R.writeInt(-1);
            q6f.q(R, 2, 4);
            R.writeInt(i);
            q6f.q(R, 3, 4);
            R.writeInt(i2);
            q6f.q(R, 4, 4);
            R.writeInt(a);
            q6f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            q6f.s(R, r);
            Parcel T = qifVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(ajf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                ajf ajfVar = (ajf) obj;
                arrayList.add(new kq5(ajfVar.b, ajfVar.d, ajfVar.a, ajfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new bl7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        gob gobVar = (gob) this.d;
        if (z && z2) {
            gobVar.e(new q14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        gob gobVar2 = (gob) this.e;
        gobVar2.a.postDelayed(new umc(this, atomicBoolean, (byte) 25), 1000L);
        gobVar.e(new cb1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                b(true, z);
            }
        }
    }

    @Override // ood
    public final void zzb() {
        xif sifVar;
        Context context = (Context) this.c;
        if (((qif) this.e) != null) {
            return;
        }
        try {
            IBinder b = zu3.c(context, zu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = vif.b;
            if (b == null) {
                sifVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                sifVar = queryLocalInterface instanceof xif ? (xif) queryLocalInterface : new sif(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((sif) sifVar).Z(new ix7(context), new fjf(((nq5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new bl7("Failed to create thin image labeler.", e);
        } catch (wu3 unused) {
            if (!this.b) {
                f08.a(context);
                this.b = true;
            }
            throw new bl7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // ood
    public final void zzc() {
        qif qifVar = (qif) this.e;
        if (qifVar != null) {
            try {
                qifVar.V(qifVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public jwc(Context context, nq5 nq5Var) {
        this.c = context;
        this.d = nq5Var;
    }
}
