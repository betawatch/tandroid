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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o2d implements tud {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public o2d(Context context, Looper looper, itb itbVar) {
        this.c = new awb(context.getApplicationContext(), (byte) 3);
        this.d = itbVar.a(looper, null);
        this.e = itbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        ktb ktbVar = (ktb) this.d;
        if (z && z2) {
            ktbVar.e(new m24(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ktb ktbVar2 = (ktb) this.e;
        ktbVar2.a.postDelayed(new dtc(this, atomicBoolean, (byte) 22), 1000L);
        ktbVar.e(new mb1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // tud
    public final ArrayList d(fx5 fx5Var) {
        if (((wof) this.e) == null) {
            zzb();
        }
        wof wofVar = (wof) this.e;
        saf.h(wofVar);
        if (!this.a) {
            try {
                wofVar.V(wofVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new fo7("Failed to init thin image labeler.", e);
            }
        }
        int i = fx5Var.b;
        int i2 = fx5Var.c;
        int a = gbe.a(fx5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = fx5Var.a;
        saf.h(bitmap);
        o08 o08Var = new o08(bitmap);
        try {
            Parcel R = wofVar.R();
            int i3 = a0e.a;
            R.writeStrongBinder(o08Var);
            R.writeInt(1);
            int r = vcf.r(R, 20293);
            vcf.q(R, 1, 4);
            R.writeInt(-1);
            vcf.q(R, 2, 4);
            R.writeInt(i);
            vcf.q(R, 3, 4);
            R.writeInt(i2);
            vcf.q(R, 4, 4);
            R.writeInt(a);
            vcf.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            vcf.s(R, r);
            Parcel T = wofVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(gpf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                gpf gpfVar = (gpf) obj;
                arrayList.add(new ft5(gpfVar.b, gpfVar.d, gpfVar.a, gpfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new fo7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // tud
    public final void zzb() {
        dpf yofVar;
        Context context = (Context) this.c;
        if (((wof) this.e) != null) {
            return;
        }
        try {
            IBinder b = xv3.c(context, xv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = bpf.b;
            if (b == null) {
                yofVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                yofVar = queryLocalInterface instanceof dpf ? (dpf) queryLocalInterface : new yof(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((yof) yofVar).Z(new o08(context), new lpf(((it5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new fo7("Failed to create thin image labeler.", e);
        } catch (uv3 unused) {
            if (!this.b) {
                c48.a(context);
                this.b = true;
            }
            throw new fo7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // tud
    public final void zzc() {
        wof wofVar = (wof) this.e;
        if (wofVar != null) {
            try {
                wofVar.V(wofVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public o2d(Context context, it5 it5Var) {
        this.c = context;
        this.d = it5Var;
    }
}
