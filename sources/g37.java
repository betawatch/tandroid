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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g37 extends Binder implements uq5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public g37(h37 h37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(h37Var);
    }

    public final void a(qq5 qq5Var) {
        h37 h37Var = (h37) this.a.get();
        if (h37Var == null || qq5Var == null) {
            return;
        }
        h37Var.f.register(qq5Var, new s47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (h37Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [qq5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        qq5 qq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        jo8 jo8Var = null;
        oq5 oq5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof qq5)) {
                    oq5 oq5Var2 = new oq5();
                    oq5Var2.a = readStrongBinder;
                    qq5Var = oq5Var2;
                } else {
                    qq5Var = (qq5) queryLocalInterface;
                }
            }
            a(qq5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof qq5)) {
                    oq5 oq5Var3 = new oq5();
                    oq5Var3.a = readStrongBinder2;
                    oq5Var = oq5Var3;
                } else {
                    oq5Var = (qq5) queryLocalInterface2;
                }
            }
            h37 h37Var = (h37) this.a.get();
            if (h37Var != null && oq5Var != null) {
                h37Var.f.unregister(oq5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (h37Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            h37 h37Var2 = (h37) this.a.get();
            if (h37Var2 != null) {
                jo8Var = h37Var2.g;
                rz6 rz6Var = h37Var2.i;
                if (jo8Var != null) {
                    float f = jo8Var.d;
                    long j = jo8Var.n;
                    int i4 = jo8Var.a;
                    long j2 = jo8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (rz6Var != null) {
                            Bundle bundle3 = rz6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = jo8Var.c;
                        long j7 = jo8Var.e;
                        int i5 = jo8Var.f;
                        CharSequence charSequence = jo8Var.h;
                        List list = jo8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        jo8Var = new jo8(jo8Var.a, j5, j6, jo8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, jo8Var.s, jo8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (jo8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            jo8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            h37 h37Var3 = (h37) this.a.get();
            i3 = h37Var3 != null ? h37Var3.j : -1;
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
            h37 h37Var4 = (h37) this.a.get();
            i3 = h37Var4 != null ? h37Var4.k : -1;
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
        h37 h37Var5 = (h37) this.a.get();
        if (h37Var5 != null && (bundle = h37Var5.e) != null) {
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
