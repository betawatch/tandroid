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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kz6 extends Binder implements qm5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public kz6(lz6 lz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(lz6Var);
    }

    public final void a(mm5 mm5Var) {
        lz6 lz6Var = (lz6) this.a.get();
        if (lz6Var == null || mm5Var == null) {
            return;
        }
        lz6Var.f.register(mm5Var, new w07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (lz6Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [mm5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        mm5 mm5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        cj8 cj8Var = null;
        km5 km5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof mm5)) {
                    km5 km5Var2 = new km5();
                    km5Var2.a = readStrongBinder;
                    mm5Var = km5Var2;
                } else {
                    mm5Var = (mm5) queryLocalInterface;
                }
            }
            a(mm5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof mm5)) {
                    km5 km5Var3 = new km5();
                    km5Var3.a = readStrongBinder2;
                    km5Var = km5Var3;
                } else {
                    km5Var = (mm5) queryLocalInterface2;
                }
            }
            lz6 lz6Var = (lz6) this.a.get();
            if (lz6Var != null && km5Var != null) {
                lz6Var.f.unregister(km5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (lz6Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            lz6 lz6Var2 = (lz6) this.a.get();
            if (lz6Var2 != null) {
                cj8Var = lz6Var2.g;
                wv6 wv6Var = lz6Var2.i;
                if (cj8Var != null) {
                    float f = cj8Var.d;
                    long j = cj8Var.n;
                    int i4 = cj8Var.a;
                    long j2 = cj8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (wv6Var != null) {
                            Bundle bundle3 = wv6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = cj8Var.c;
                        long j7 = cj8Var.e;
                        int i5 = cj8Var.f;
                        CharSequence charSequence = cj8Var.h;
                        List list = cj8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        cj8Var = new cj8(cj8Var.a, j5, j6, cj8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, cj8Var.s, cj8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (cj8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            cj8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            lz6 lz6Var3 = (lz6) this.a.get();
            i3 = lz6Var3 != null ? lz6Var3.j : -1;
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
            lz6 lz6Var4 = (lz6) this.a.get();
            i3 = lz6Var4 != null ? lz6Var4.k : -1;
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
        lz6 lz6Var5 = (lz6) this.a.get();
        if (lz6Var5 != null && (bundle = lz6Var5.e) != null) {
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
