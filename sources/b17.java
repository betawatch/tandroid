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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b17 extends Binder implements ho5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public b17(c17 c17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(c17Var);
    }

    public final void a(do5 do5Var) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var == null || do5Var == null) {
            return;
        }
        c17Var.f.register(do5Var, new n27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (c17Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [do5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        do5 do5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        xk8 xk8Var = null;
        bo5 bo5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof do5)) {
                    bo5 bo5Var2 = new bo5();
                    bo5Var2.a = readStrongBinder;
                    do5Var = bo5Var2;
                } else {
                    do5Var = (do5) queryLocalInterface;
                }
            }
            a(do5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof do5)) {
                    bo5 bo5Var3 = new bo5();
                    bo5Var3.a = readStrongBinder2;
                    bo5Var = bo5Var3;
                } else {
                    bo5Var = (do5) queryLocalInterface2;
                }
            }
            c17 c17Var = (c17) this.a.get();
            if (c17Var != null && bo5Var != null) {
                c17Var.f.unregister(bo5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (c17Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            c17 c17Var2 = (c17) this.a.get();
            if (c17Var2 != null) {
                xk8Var = c17Var2.g;
                lx6 lx6Var = c17Var2.i;
                if (xk8Var != null) {
                    float f = xk8Var.d;
                    long j = xk8Var.n;
                    int i4 = xk8Var.a;
                    long j2 = xk8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (lx6Var != null) {
                            Bundle bundle3 = lx6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = xk8Var.c;
                        long j7 = xk8Var.e;
                        int i5 = xk8Var.f;
                        CharSequence charSequence = xk8Var.h;
                        List list = xk8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        xk8Var = new xk8(xk8Var.a, j5, j6, xk8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, xk8Var.s, xk8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (xk8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            xk8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            c17 c17Var3 = (c17) this.a.get();
            i3 = c17Var3 != null ? c17Var3.j : -1;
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
            c17 c17Var4 = (c17) this.a.get();
            i3 = c17Var4 != null ? c17Var4.k : -1;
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
        c17 c17Var5 = (c17) this.a.get();
        if (c17Var5 != null && (bundle = c17Var5.e) != null) {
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
