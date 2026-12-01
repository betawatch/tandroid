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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j07 extends Binder implements on5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public j07(k07 k07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(k07Var);
    }

    public final void a(kn5 kn5Var) {
        k07 k07Var = (k07) this.a.get();
        if (k07Var == null || kn5Var == null) {
            return;
        }
        k07Var.f.register(kn5Var, new v17("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (k07Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [kn5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        kn5 kn5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        gk8 gk8Var = null;
        in5 in5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof kn5)) {
                    in5 in5Var2 = new in5();
                    in5Var2.a = readStrongBinder;
                    kn5Var = in5Var2;
                } else {
                    kn5Var = (kn5) queryLocalInterface;
                }
            }
            a(kn5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof kn5)) {
                    in5 in5Var3 = new in5();
                    in5Var3.a = readStrongBinder2;
                    in5Var = in5Var3;
                } else {
                    in5Var = (kn5) queryLocalInterface2;
                }
            }
            k07 k07Var = (k07) this.a.get();
            if (k07Var != null && in5Var != null) {
                k07Var.f.unregister(in5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (k07Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            k07 k07Var2 = (k07) this.a.get();
            if (k07Var2 != null) {
                gk8Var = k07Var2.g;
                uw6 uw6Var = k07Var2.i;
                if (gk8Var != null) {
                    float f = gk8Var.d;
                    long j = gk8Var.n;
                    int i4 = gk8Var.a;
                    long j2 = gk8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (uw6Var != null) {
                            Bundle bundle3 = uw6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = gk8Var.c;
                        long j7 = gk8Var.e;
                        int i5 = gk8Var.f;
                        CharSequence charSequence = gk8Var.h;
                        List list = gk8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        gk8Var = new gk8(gk8Var.a, j5, j6, gk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, gk8Var.s, gk8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (gk8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            gk8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            k07 k07Var3 = (k07) this.a.get();
            i3 = k07Var3 != null ? k07Var3.j : -1;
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
            k07 k07Var4 = (k07) this.a.get();
            i3 = k07Var4 != null ? k07Var4.k : -1;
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
        k07 k07Var5 = (k07) this.a.get();
        if (k07Var5 != null && (bundle = k07Var5.e) != null) {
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
