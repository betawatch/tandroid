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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n17 extends Binder implements qo5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public n17(o17 o17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(o17Var);
    }

    public final void a(mo5 mo5Var) {
        o17 o17Var = (o17) this.a.get();
        if (o17Var == null || mo5Var == null) {
            return;
        }
        o17Var.f.register(mo5Var, new z27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (o17Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [mo5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        mo5 mo5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        fm8 fm8Var = null;
        ko5 ko5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof mo5)) {
                    ko5 ko5Var2 = new ko5();
                    ko5Var2.a = readStrongBinder;
                    mo5Var = ko5Var2;
                } else {
                    mo5Var = (mo5) queryLocalInterface;
                }
            }
            a(mo5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof mo5)) {
                    ko5 ko5Var3 = new ko5();
                    ko5Var3.a = readStrongBinder2;
                    ko5Var = ko5Var3;
                } else {
                    ko5Var = (mo5) queryLocalInterface2;
                }
            }
            o17 o17Var = (o17) this.a.get();
            if (o17Var != null && ko5Var != null) {
                o17Var.f.unregister(ko5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (o17Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            o17 o17Var2 = (o17) this.a.get();
            if (o17Var2 != null) {
                fm8Var = o17Var2.g;
                yx6 yx6Var = o17Var2.i;
                if (fm8Var != null) {
                    float f = fm8Var.d;
                    long j = fm8Var.n;
                    int i4 = fm8Var.a;
                    long j2 = fm8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (yx6Var != null) {
                            Bundle bundle3 = yx6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = fm8Var.c;
                        long j7 = fm8Var.e;
                        int i5 = fm8Var.f;
                        CharSequence charSequence = fm8Var.h;
                        List list = fm8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        fm8Var = new fm8(fm8Var.a, j5, j6, fm8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, fm8Var.s, fm8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (fm8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            fm8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            o17 o17Var3 = (o17) this.a.get();
            i3 = o17Var3 != null ? o17Var3.j : -1;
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
            o17 o17Var4 = (o17) this.a.get();
            i3 = o17Var4 != null ? o17Var4.k : -1;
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
        o17 o17Var5 = (o17) this.a.get();
        if (o17Var5 != null && (bundle = o17Var5.e) != null) {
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
