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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j37 extends Binder implements wq5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public j37(k37 k37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(k37Var);
    }

    public final void a(sq5 sq5Var) {
        k37 k37Var = (k37) this.a.get();
        if (k37Var == null || sq5Var == null) {
            return;
        }
        k37Var.f.register(sq5Var, new v47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (k37Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [sq5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        sq5 sq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        mo8 mo8Var = null;
        qq5 qq5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof sq5)) {
                    qq5 qq5Var2 = new qq5();
                    qq5Var2.a = readStrongBinder;
                    sq5Var = qq5Var2;
                } else {
                    sq5Var = (sq5) queryLocalInterface;
                }
            }
            a(sq5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof sq5)) {
                    qq5 qq5Var3 = new qq5();
                    qq5Var3.a = readStrongBinder2;
                    qq5Var = qq5Var3;
                } else {
                    qq5Var = (sq5) queryLocalInterface2;
                }
            }
            k37 k37Var = (k37) this.a.get();
            if (k37Var != null && qq5Var != null) {
                k37Var.f.unregister(qq5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (k37Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            k37 k37Var2 = (k37) this.a.get();
            if (k37Var2 != null) {
                mo8Var = k37Var2.g;
                uz6 uz6Var = k37Var2.i;
                if (mo8Var != null) {
                    float f = mo8Var.d;
                    long j = mo8Var.n;
                    int i4 = mo8Var.a;
                    long j2 = mo8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (uz6Var != null) {
                            Bundle bundle3 = uz6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = mo8Var.c;
                        long j7 = mo8Var.e;
                        int i5 = mo8Var.f;
                        CharSequence charSequence = mo8Var.h;
                        List list = mo8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        mo8Var = new mo8(mo8Var.a, j5, j6, mo8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, mo8Var.s, mo8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (mo8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            mo8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            k37 k37Var3 = (k37) this.a.get();
            i3 = k37Var3 != null ? k37Var3.j : -1;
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
            k37 k37Var4 = (k37) this.a.get();
            i3 = k37Var4 != null ? k37Var4.k : -1;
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
        k37 k37Var5 = (k37) this.a.get();
        if (k37Var5 != null && (bundle = k37Var5.e) != null) {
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
