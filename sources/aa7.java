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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class aa7 extends Binder implements uw5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public aa7(ba7 ba7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ba7Var);
    }

    public final void a(qw5 qw5Var) {
        ba7 ba7Var = (ba7) this.a.get();
        if (ba7Var == null || qw5Var == null) {
            return;
        }
        ba7Var.f.register(qw5Var, new mb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ba7Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [qw5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        qw5 qw5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        sv8 sv8Var = null;
        ow5 ow5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof qw5)) {
                    ow5 ow5Var2 = new ow5();
                    ow5Var2.a = readStrongBinder;
                    qw5Var = ow5Var2;
                } else {
                    qw5Var = (qw5) queryLocalInterface;
                }
            }
            a(qw5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof qw5)) {
                    ow5 ow5Var3 = new ow5();
                    ow5Var3.a = readStrongBinder2;
                    ow5Var = ow5Var3;
                } else {
                    ow5Var = (qw5) queryLocalInterface2;
                }
            }
            ba7 ba7Var = (ba7) this.a.get();
            if (ba7Var != null && ow5Var != null) {
                ba7Var.f.unregister(ow5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ba7Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ba7 ba7Var2 = (ba7) this.a.get();
            if (ba7Var2 != null) {
                sv8Var = ba7Var2.g;
                m67 m67Var = ba7Var2.i;
                if (sv8Var != null) {
                    float f = sv8Var.d;
                    long j = sv8Var.n;
                    int i4 = sv8Var.a;
                    long j2 = sv8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (m67Var != null) {
                            Bundle bundle3 = m67Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = sv8Var.c;
                        long j7 = sv8Var.e;
                        int i5 = sv8Var.f;
                        CharSequence charSequence = sv8Var.h;
                        List list = sv8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        sv8Var = new sv8(sv8Var.a, j5, j6, sv8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, sv8Var.s, sv8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (sv8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            sv8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ba7 ba7Var3 = (ba7) this.a.get();
            i3 = ba7Var3 != null ? ba7Var3.j : -1;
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
            ba7 ba7Var4 = (ba7) this.a.get();
            i3 = ba7Var4 != null ? ba7Var4.k : -1;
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
        ba7 ba7Var5 = (ba7) this.a.get();
        if (ba7Var5 != null && (bundle = ba7Var5.e) != null) {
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
