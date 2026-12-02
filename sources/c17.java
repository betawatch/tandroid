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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c17 extends Binder implements io5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public c17(d17 d17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(d17Var);
    }

    public final void a(eo5 eo5Var) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var == null || eo5Var == null) {
            return;
        }
        d17Var.f.register(eo5Var, new o27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (d17Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [eo5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        eo5 eo5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        yk8 yk8Var = null;
        co5 co5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof eo5)) {
                    co5 co5Var2 = new co5();
                    co5Var2.a = readStrongBinder;
                    eo5Var = co5Var2;
                } else {
                    eo5Var = (eo5) queryLocalInterface;
                }
            }
            a(eo5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof eo5)) {
                    co5 co5Var3 = new co5();
                    co5Var3.a = readStrongBinder2;
                    co5Var = co5Var3;
                } else {
                    co5Var = (eo5) queryLocalInterface2;
                }
            }
            d17 d17Var = (d17) this.a.get();
            if (d17Var != null && co5Var != null) {
                d17Var.f.unregister(co5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (d17Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            d17 d17Var2 = (d17) this.a.get();
            if (d17Var2 != null) {
                yk8Var = d17Var2.g;
                mx6 mx6Var = d17Var2.i;
                if (yk8Var != null) {
                    float f = yk8Var.d;
                    long j = yk8Var.n;
                    int i4 = yk8Var.a;
                    long j2 = yk8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (mx6Var != null) {
                            Bundle bundle3 = mx6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = yk8Var.c;
                        long j7 = yk8Var.e;
                        int i5 = yk8Var.f;
                        CharSequence charSequence = yk8Var.h;
                        List list = yk8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        yk8Var = new yk8(yk8Var.a, j5, j6, yk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, yk8Var.s, yk8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (yk8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            yk8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            d17 d17Var3 = (d17) this.a.get();
            i3 = d17Var3 != null ? d17Var3.j : -1;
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
            d17 d17Var4 = (d17) this.a.get();
            i3 = d17Var4 != null ? d17Var4.k : -1;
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
        d17 d17Var5 = (d17) this.a.get();
        if (d17Var5 != null && (bundle = d17Var5.e) != null) {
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
