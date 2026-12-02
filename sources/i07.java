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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class i07 extends Binder implements nn5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public i07(j07 j07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(j07Var);
    }

    public final void a(jn5 jn5Var) {
        j07 j07Var = (j07) this.a.get();
        if (j07Var == null || jn5Var == null) {
            return;
        }
        j07Var.f.register(jn5Var, new u17("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (j07Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [jn5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        jn5 jn5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        ik8 ik8Var = null;
        hn5 hn5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof jn5)) {
                    hn5 hn5Var2 = new hn5();
                    hn5Var2.a = readStrongBinder;
                    jn5Var = hn5Var2;
                } else {
                    jn5Var = (jn5) queryLocalInterface;
                }
            }
            a(jn5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof jn5)) {
                    hn5 hn5Var3 = new hn5();
                    hn5Var3.a = readStrongBinder2;
                    hn5Var = hn5Var3;
                } else {
                    hn5Var = (jn5) queryLocalInterface2;
                }
            }
            j07 j07Var = (j07) this.a.get();
            if (j07Var != null && hn5Var != null) {
                j07Var.f.unregister(hn5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (j07Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            j07 j07Var2 = (j07) this.a.get();
            if (j07Var2 != null) {
                ik8Var = j07Var2.g;
                tw6 tw6Var = j07Var2.i;
                if (ik8Var != null) {
                    float f = ik8Var.d;
                    long j = ik8Var.n;
                    int i4 = ik8Var.a;
                    long j2 = ik8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (tw6Var != null) {
                            Bundle bundle3 = tw6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = ik8Var.c;
                        long j7 = ik8Var.e;
                        int i5 = ik8Var.f;
                        CharSequence charSequence = ik8Var.h;
                        List list = ik8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        ik8Var = new ik8(ik8Var.a, j5, j6, ik8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, ik8Var.s, ik8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (ik8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            ik8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            j07 j07Var3 = (j07) this.a.get();
            i3 = j07Var3 != null ? j07Var3.j : -1;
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
            j07 j07Var4 = (j07) this.a.get();
            i3 = j07Var4 != null ? j07Var4.k : -1;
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
        j07 j07Var5 = (j07) this.a.get();
        if (j07Var5 != null && (bundle = j07Var5.e) != null) {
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
