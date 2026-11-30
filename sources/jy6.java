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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jy6 extends Binder implements ml5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public jy6(ky6 ky6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ky6Var);
    }

    public final void a(il5 il5Var) {
        ky6 ky6Var = (ky6) this.a.get();
        if (ky6Var == null || il5Var == null) {
            return;
        }
        ky6Var.f.register(il5Var, new vz6("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ky6Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [il5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        il5 il5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        uh8 uh8Var = null;
        gl5 gl5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof il5)) {
                    gl5 gl5Var2 = new gl5();
                    gl5Var2.a = readStrongBinder;
                    il5Var = gl5Var2;
                } else {
                    il5Var = (il5) queryLocalInterface;
                }
            }
            a(il5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof il5)) {
                    gl5 gl5Var3 = new gl5();
                    gl5Var3.a = readStrongBinder2;
                    gl5Var = gl5Var3;
                } else {
                    gl5Var = (il5) queryLocalInterface2;
                }
            }
            ky6 ky6Var = (ky6) this.a.get();
            if (ky6Var != null && gl5Var != null) {
                ky6Var.f.unregister(gl5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ky6Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ky6 ky6Var2 = (ky6) this.a.get();
            if (ky6Var2 != null) {
                uh8Var = ky6Var2.g;
                tu6 tu6Var = ky6Var2.i;
                if (uh8Var != null) {
                    float f = uh8Var.d;
                    long j = uh8Var.n;
                    int i4 = uh8Var.a;
                    long j2 = uh8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (tu6Var != null) {
                            Bundle bundle3 = tu6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = uh8Var.c;
                        long j7 = uh8Var.e;
                        int i5 = uh8Var.f;
                        CharSequence charSequence = uh8Var.h;
                        List list = uh8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        uh8Var = new uh8(uh8Var.a, j5, j6, uh8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, uh8Var.s, uh8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (uh8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            uh8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ky6 ky6Var3 = (ky6) this.a.get();
            i3 = ky6Var3 != null ? ky6Var3.j : -1;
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
            ky6 ky6Var4 = (ky6) this.a.get();
            i3 = ky6Var4 != null ? ky6Var4.k : -1;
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
        ky6 ky6Var5 = (ky6) this.a.get();
        if (ky6Var5 != null && (bundle = ky6Var5.e) != null) {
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
