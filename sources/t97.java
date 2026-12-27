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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t97 extends Binder implements nw5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public t97(u97 u97Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(u97Var);
    }

    public final void a(jw5 jw5Var) {
        u97 u97Var = (u97) this.a.get();
        if (u97Var == null || jw5Var == null) {
            return;
        }
        u97Var.f.register(jw5Var, new fb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (u97Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [jw5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        jw5 jw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        nv8 nv8Var = null;
        hw5 hw5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof jw5)) {
                    hw5 hw5Var2 = new hw5();
                    hw5Var2.a = readStrongBinder;
                    jw5Var = hw5Var2;
                } else {
                    jw5Var = (jw5) queryLocalInterface;
                }
            }
            a(jw5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof jw5)) {
                    hw5 hw5Var3 = new hw5();
                    hw5Var3.a = readStrongBinder2;
                    hw5Var = hw5Var3;
                } else {
                    hw5Var = (jw5) queryLocalInterface2;
                }
            }
            u97 u97Var = (u97) this.a.get();
            if (u97Var != null && hw5Var != null) {
                u97Var.f.unregister(hw5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (u97Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            u97 u97Var2 = (u97) this.a.get();
            if (u97Var2 != null) {
                nv8Var = u97Var2.g;
                g67 g67Var = u97Var2.i;
                if (nv8Var != null) {
                    float f = nv8Var.d;
                    long j = nv8Var.n;
                    int i4 = nv8Var.a;
                    long j2 = nv8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (g67Var != null) {
                            Bundle bundle3 = g67Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = nv8Var.c;
                        long j7 = nv8Var.e;
                        int i5 = nv8Var.f;
                        CharSequence charSequence = nv8Var.h;
                        List list = nv8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        nv8Var = new nv8(nv8Var.a, j5, j6, nv8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, nv8Var.s, nv8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (nv8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            nv8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            u97 u97Var3 = (u97) this.a.get();
            i3 = u97Var3 != null ? u97Var3.j : -1;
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
            u97 u97Var4 = (u97) this.a.get();
            i3 = u97Var4 != null ? u97Var4.k : -1;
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
        u97 u97Var5 = (u97) this.a.get();
        if (u97Var5 != null && (bundle = u97Var5.e) != null) {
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
