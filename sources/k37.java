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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k37 extends Binder implements xq5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public k37(l37 l37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(l37Var);
    }

    public final void a(tq5 tq5Var) {
        l37 l37Var = (l37) this.a.get();
        if (l37Var == null || tq5Var == null) {
            return;
        }
        l37Var.f.register(tq5Var, new w47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (l37Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [tq5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        tq5 tq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        no8 no8Var = null;
        rq5 rq5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof tq5)) {
                    rq5 rq5Var2 = new rq5();
                    rq5Var2.a = readStrongBinder;
                    tq5Var = rq5Var2;
                } else {
                    tq5Var = (tq5) queryLocalInterface;
                }
            }
            a(tq5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof tq5)) {
                    rq5 rq5Var3 = new rq5();
                    rq5Var3.a = readStrongBinder2;
                    rq5Var = rq5Var3;
                } else {
                    rq5Var = (tq5) queryLocalInterface2;
                }
            }
            l37 l37Var = (l37) this.a.get();
            if (l37Var != null && rq5Var != null) {
                l37Var.f.unregister(rq5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (l37Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            l37 l37Var2 = (l37) this.a.get();
            if (l37Var2 != null) {
                no8Var = l37Var2.g;
                vz6 vz6Var = l37Var2.i;
                if (no8Var != null) {
                    float f = no8Var.d;
                    long j = no8Var.n;
                    int i4 = no8Var.a;
                    long j2 = no8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (vz6Var != null) {
                            Bundle bundle3 = vz6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = no8Var.c;
                        long j7 = no8Var.e;
                        int i5 = no8Var.f;
                        CharSequence charSequence = no8Var.h;
                        List list = no8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        no8Var = new no8(no8Var.a, j5, j6, no8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, no8Var.s, no8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (no8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            no8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            l37 l37Var3 = (l37) this.a.get();
            i3 = l37Var3 != null ? l37Var3.j : -1;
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
            l37 l37Var4 = (l37) this.a.get();
            i3 = l37Var4 != null ? l37Var4.k : -1;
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
        l37 l37Var5 = (l37) this.a.get();
        if (l37Var5 != null && (bundle = l37Var5.e) != null) {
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
