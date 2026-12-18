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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d97 extends Binder implements rv5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public d97(e97 e97Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(e97Var);
    }

    public final void a(nv5 nv5Var) {
        e97 e97Var = (e97) this.a.get();
        if (e97Var == null || nv5Var == null) {
            return;
        }
        e97Var.f.register(nv5Var, new oa7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (e97Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [nv5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        nv5 nv5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        fv8 fv8Var = null;
        lv5 lv5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof nv5)) {
                    lv5 lv5Var2 = new lv5();
                    lv5Var2.a = readStrongBinder;
                    nv5Var = lv5Var2;
                } else {
                    nv5Var = (nv5) queryLocalInterface;
                }
            }
            a(nv5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof nv5)) {
                    lv5 lv5Var3 = new lv5();
                    lv5Var3.a = readStrongBinder2;
                    lv5Var = lv5Var3;
                } else {
                    lv5Var = (nv5) queryLocalInterface2;
                }
            }
            e97 e97Var = (e97) this.a.get();
            if (e97Var != null && lv5Var != null) {
                e97Var.f.unregister(lv5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (e97Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            e97 e97Var2 = (e97) this.a.get();
            if (e97Var2 != null) {
                fv8Var = e97Var2.g;
                p57 p57Var = e97Var2.i;
                if (fv8Var != null) {
                    float f = fv8Var.d;
                    long j = fv8Var.n;
                    int i4 = fv8Var.a;
                    long j2 = fv8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (p57Var != null) {
                            Bundle bundle3 = p57Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = fv8Var.c;
                        long j7 = fv8Var.e;
                        int i5 = fv8Var.f;
                        CharSequence charSequence = fv8Var.h;
                        List list = fv8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        fv8Var = new fv8(fv8Var.a, j5, j6, fv8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, fv8Var.s, fv8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (fv8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            fv8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            e97 e97Var3 = (e97) this.a.get();
            i3 = e97Var3 != null ? e97Var3.j : -1;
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
            e97 e97Var4 = (e97) this.a.get();
            i3 = e97Var4 != null ? e97Var4.k : -1;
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
        e97 e97Var5 = (e97) this.a.get();
        if (e97Var5 != null && (bundle = e97Var5.e) != null) {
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
