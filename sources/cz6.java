// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cz6 extends Binder implements hm5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public cz6(dz6 dz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(dz6Var);
    }

    public final void a(dm5 dm5Var) {
        dz6 dz6Var = (dz6) this.a.get();
        if (dz6Var == null || dm5Var == null) {
            return;
        }
        dz6Var.f.register(dm5Var, new o07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (dz6Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [dm5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        dm5 dm5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        di8 di8Var = null;
        bm5 bm5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof dm5)) {
                    bm5 bm5Var2 = new bm5();
                    bm5Var2.a = readStrongBinder;
                    dm5Var = bm5Var2;
                } else {
                    dm5Var = (dm5) queryLocalInterface;
                }
            }
            a(dm5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof dm5)) {
                    bm5 bm5Var3 = new bm5();
                    bm5Var3.a = readStrongBinder2;
                    bm5Var = bm5Var3;
                } else {
                    bm5Var = (dm5) queryLocalInterface2;
                }
            }
            dz6 dz6Var = (dz6) this.a.get();
            if (dz6Var != null && bm5Var != null) {
                dz6Var.f.unregister(bm5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (dz6Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            dz6 dz6Var2 = (dz6) this.a.get();
            if (dz6Var2 != null) {
                di8Var = dz6Var2.g;
                nv6 nv6Var = dz6Var2.i;
                if (di8Var != null) {
                    float f = di8Var.d;
                    long j = di8Var.n;
                    int i4 = di8Var.a;
                    long j2 = di8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (nv6Var != null) {
                            Bundle bundle3 = nv6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = di8Var.c;
                        long j7 = di8Var.e;
                        int i5 = di8Var.f;
                        CharSequence charSequence = di8Var.h;
                        List list = di8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        di8Var = new di8(di8Var.a, j5, j6, di8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, di8Var.s, di8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (di8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            di8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            dz6 dz6Var3 = (dz6) this.a.get();
            i3 = dz6Var3 != null ? dz6Var3.j : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 45) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(0);
            return true;
        }
        if (i == 47) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            dz6 dz6Var4 = (dz6) this.a.get();
            i3 = dz6Var4 != null ? dz6Var4.k : -1;
            parcel2.getClass();
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i != 50) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        dz6 dz6Var5 = (dz6) this.a.get();
        if (dz6Var5 != null && (bundle = dz6Var5.e) != null) {
            bundle2 = new Bundle(bundle);
        }
        parcel2.getClass();
        parcel2.writeNoException();
        if (bundle2 == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        bundle2.writeToParcel(parcel2, 1);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
