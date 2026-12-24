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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class p47 extends Binder implements kr5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public p47(q47 q47Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(q47Var);
    }

    public final void a(gr5 gr5Var) {
        q47 q47Var = (q47) this.a.get();
        if (q47Var == null || gr5Var == null) {
            return;
        }
        q47Var.f.register(gr5Var, new a67("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (q47Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [gr5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        gr5 gr5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        fq8 fq8Var = null;
        er5 er5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof gr5)) {
                    er5 er5Var2 = new er5();
                    er5Var2.a = readStrongBinder;
                    gr5Var = er5Var2;
                } else {
                    gr5Var = (gr5) queryLocalInterface;
                }
            }
            a(gr5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof gr5)) {
                    er5 er5Var3 = new er5();
                    er5Var3.a = readStrongBinder2;
                    er5Var = er5Var3;
                } else {
                    er5Var = (gr5) queryLocalInterface2;
                }
            }
            q47 q47Var = (q47) this.a.get();
            if (q47Var != null && er5Var != null) {
                q47Var.f.unregister(er5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (q47Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            q47 q47Var2 = (q47) this.a.get();
            if (q47Var2 != null) {
                fq8Var = q47Var2.g;
                z07 z07Var = q47Var2.i;
                if (fq8Var != null) {
                    float f = fq8Var.d;
                    long j = fq8Var.n;
                    int i4 = fq8Var.a;
                    long j2 = fq8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (z07Var != null) {
                            Bundle bundle3 = z07Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = fq8Var.c;
                        long j7 = fq8Var.e;
                        int i5 = fq8Var.f;
                        CharSequence charSequence = fq8Var.h;
                        List list = fq8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        fq8Var = new fq8(fq8Var.a, j5, j6, fq8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, fq8Var.s, fq8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (fq8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            fq8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            q47 q47Var3 = (q47) this.a.get();
            i3 = q47Var3 != null ? q47Var3.j : -1;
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
            q47 q47Var4 = (q47) this.a.get();
            i3 = q47Var4 != null ? q47Var4.k : -1;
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
        q47 q47Var5 = (q47) this.a.get();
        if (q47Var5 != null && (bundle = q47Var5.e) != null) {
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
