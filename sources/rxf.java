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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rxf implements zog {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public rxf(Context context, Looper looper, peb pebVar) {
        this.c = new u38(context.getApplicationContext(), (byte) 27);
        this.d = pebVar.a(looper, null);
        this.e = pebVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        reb rebVar = (reb) this.d;
        if (z && z2) {
            rebVar.f(new wz3(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((reb) this.e).g(new nsf(this, atomicBoolean, (byte) 11), 1000L);
        rebVar.f(new xa1((Object) this, (Object) atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override // zog
    public final ArrayList e(tr5 tr5Var) {
        if (((vii) this.e) == null) {
            zzb();
        }
        vii viiVar = (vii) this.e;
        c7i.h(viiVar);
        if (!this.a) {
            try {
                viiVar.V(viiVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new jh7("Failed to init thin image labeler.", e);
            }
        }
        int i = tr5Var.b;
        int i2 = tr5Var.c;
        int a = eoh.a(tr5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = tr5Var.a;
        c7i.h(bitmap);
        xt7 xt7Var = new xt7(bitmap);
        try {
            Parcel R = viiVar.R();
            int i3 = dug.a;
            R.writeStrongBinder(xt7Var);
            R.writeInt(1);
            int r = c9i.r(R, 20293);
            c9i.q(R, 1, 4);
            R.writeInt(-1);
            c9i.q(R, 2, 4);
            R.writeInt(i);
            c9i.q(R, 3, 4);
            R.writeInt(i2);
            c9i.q(R, 4, 4);
            R.writeInt(a);
            c9i.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            c9i.s(R, r);
            Parcel T = viiVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(fji.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                fji fjiVar = (fji) obj;
                arrayList.add(new vn5(fjiVar.b, fjiVar.d, fjiVar.a, fjiVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new jh7("Failed to run thin image labeler.", e2);
        }
    }

    @Override // zog
    public final void zzb() {
        cji xiiVar;
        Context context = (Context) this.c;
        if (((vii) this.e) != null) {
            return;
        }
        try {
            IBinder b = lt3.c(context, lt3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = aji.b;
            if (b == null) {
                xiiVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                xiiVar = queryLocalInterface instanceof cji ? (cji) queryLocalInterface : new xii(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((xii) xiiVar).Z(new xt7(context), new jji(((yn5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new jh7("Failed to create thin image labeler.", e);
        } catch (it3 unused) {
            if (!this.b) {
                lx7.a(context);
                this.b = true;
            }
            throw new jh7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // zog
    public final void zzc() {
        vii viiVar = (vii) this.e;
        if (viiVar != null) {
            try {
                viiVar.V(viiVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public rxf(Context context, yn5 yn5Var) {
        this.c = context;
        this.d = yn5Var;
    }
}
