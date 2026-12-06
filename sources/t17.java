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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t17 extends Binder implements wo5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public t17(u17 u17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(u17Var);
    }

    public final void a(so5 so5Var) {
        u17 u17Var = (u17) this.a.get();
        if (u17Var == null || so5Var == null) {
            return;
        }
        u17Var.f.register(so5Var, new f37("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (u17Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [so5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        so5 so5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        mm8 mm8Var = null;
        qo5 qo5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof so5)) {
                    qo5 qo5Var2 = new qo5();
                    qo5Var2.a = readStrongBinder;
                    so5Var = qo5Var2;
                } else {
                    so5Var = (so5) queryLocalInterface;
                }
            }
            a(so5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof so5)) {
                    qo5 qo5Var3 = new qo5();
                    qo5Var3.a = readStrongBinder2;
                    qo5Var = qo5Var3;
                } else {
                    qo5Var = (so5) queryLocalInterface2;
                }
            }
            u17 u17Var = (u17) this.a.get();
            if (u17Var != null && qo5Var != null) {
                u17Var.f.unregister(qo5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (u17Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            u17 u17Var2 = (u17) this.a.get();
            if (u17Var2 != null) {
                mm8Var = u17Var2.g;
                dy6 dy6Var = u17Var2.i;
                if (mm8Var != null) {
                    float f = mm8Var.d;
                    long j = mm8Var.n;
                    int i4 = mm8Var.a;
                    long j2 = mm8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (dy6Var != null) {
                            Bundle bundle3 = dy6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = mm8Var.c;
                        long j7 = mm8Var.e;
                        int i5 = mm8Var.f;
                        CharSequence charSequence = mm8Var.h;
                        List list = mm8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        mm8Var = new mm8(mm8Var.a, j5, j6, mm8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, mm8Var.s, mm8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (mm8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            mm8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            u17 u17Var3 = (u17) this.a.get();
            i3 = u17Var3 != null ? u17Var3.j : -1;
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
            u17 u17Var4 = (u17) this.a.get();
            i3 = u17Var4 != null ? u17Var4.k : -1;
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
        u17 u17Var5 = (u17) this.a.get();
        if (u17Var5 != null && (bundle = u17Var5.e) != null) {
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
