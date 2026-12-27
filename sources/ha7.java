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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ha7 extends Binder implements pw5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public ha7(ia7 ia7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ia7Var);
    }

    public final void a(lw5 lw5Var) {
        ia7 ia7Var = (ia7) this.a.get();
        if (ia7Var == null || lw5Var == null) {
            return;
        }
        ia7Var.f.register(lw5Var, new tb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ia7Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [lw5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        lw5 lw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        nw8 nw8Var = null;
        jw5 jw5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof lw5)) {
                    jw5 jw5Var2 = new jw5();
                    jw5Var2.a = readStrongBinder;
                    lw5Var = jw5Var2;
                } else {
                    lw5Var = (lw5) queryLocalInterface;
                }
            }
            a(lw5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof lw5)) {
                    jw5 jw5Var3 = new jw5();
                    jw5Var3.a = readStrongBinder2;
                    jw5Var = jw5Var3;
                } else {
                    jw5Var = (lw5) queryLocalInterface2;
                }
            }
            ia7 ia7Var = (ia7) this.a.get();
            if (ia7Var != null && jw5Var != null) {
                ia7Var.f.unregister(jw5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ia7Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ia7 ia7Var2 = (ia7) this.a.get();
            if (ia7Var2 != null) {
                nw8Var = ia7Var2.g;
                u67 u67Var = ia7Var2.i;
                if (nw8Var != null) {
                    float f = nw8Var.d;
                    long j = nw8Var.n;
                    int i4 = nw8Var.a;
                    long j2 = nw8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (u67Var != null) {
                            Bundle bundle3 = u67Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = nw8Var.c;
                        long j7 = nw8Var.e;
                        int i5 = nw8Var.f;
                        CharSequence charSequence = nw8Var.h;
                        List list = nw8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        nw8Var = new nw8(nw8Var.a, j5, j6, nw8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, nw8Var.s, nw8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (nw8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            nw8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ia7 ia7Var3 = (ia7) this.a.get();
            i3 = ia7Var3 != null ? ia7Var3.j : -1;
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
            ia7 ia7Var4 = (ia7) this.a.get();
            i3 = ia7Var4 != null ? ia7Var4.k : -1;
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
        ia7 ia7Var5 = (ia7) this.a.get();
        if (ia7Var5 != null && (bundle = ia7Var5.e) != null) {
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
