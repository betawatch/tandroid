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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m37 extends Binder implements zq5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public m37(n37 n37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(n37Var);
    }

    public final void a(vq5 vq5Var) {
        n37 n37Var = (n37) this.a.get();
        if (n37Var == null || vq5Var == null) {
            return;
        }
        n37Var.f.register(vq5Var, new y47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (n37Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [vq5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        vq5 vq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        po8 po8Var = null;
        tq5 tq5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof vq5)) {
                    tq5 tq5Var2 = new tq5();
                    tq5Var2.a = readStrongBinder;
                    vq5Var = tq5Var2;
                } else {
                    vq5Var = (vq5) queryLocalInterface;
                }
            }
            a(vq5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof vq5)) {
                    tq5 tq5Var3 = new tq5();
                    tq5Var3.a = readStrongBinder2;
                    tq5Var = tq5Var3;
                } else {
                    tq5Var = (vq5) queryLocalInterface2;
                }
            }
            n37 n37Var = (n37) this.a.get();
            if (n37Var != null && tq5Var != null) {
                n37Var.f.unregister(tq5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (n37Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            n37 n37Var2 = (n37) this.a.get();
            if (n37Var2 != null) {
                po8Var = n37Var2.g;
                xz6 xz6Var = n37Var2.i;
                if (po8Var != null) {
                    float f = po8Var.d;
                    long j = po8Var.n;
                    int i4 = po8Var.a;
                    long j2 = po8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (xz6Var != null) {
                            Bundle bundle3 = xz6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = po8Var.c;
                        long j7 = po8Var.e;
                        int i5 = po8Var.f;
                        CharSequence charSequence = po8Var.h;
                        List list = po8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        po8Var = new po8(po8Var.a, j5, j6, po8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, po8Var.s, po8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (po8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            po8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            n37 n37Var3 = (n37) this.a.get();
            i3 = n37Var3 != null ? n37Var3.j : -1;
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
            n37 n37Var4 = (n37) this.a.get();
            i3 = n37Var4 != null ? n37Var4.k : -1;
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
        n37 n37Var5 = (n37) this.a.get();
        if (n37Var5 != null && (bundle = n37Var5.e) != null) {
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
