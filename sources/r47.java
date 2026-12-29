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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r47 extends Binder implements cr5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public r47(s47 s47Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(s47Var);
    }

    public final void a(yq5 yq5Var) {
        s47 s47Var = (s47) this.a.get();
        if (s47Var == null || yq5Var == null) {
            return;
        }
        s47Var.f.register(yq5Var, new e67("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (s47Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [yq5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        yq5 yq5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        vp8 vp8Var = null;
        wq5 wq5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof yq5)) {
                    wq5 wq5Var2 = new wq5();
                    wq5Var2.a = readStrongBinder;
                    yq5Var = wq5Var2;
                } else {
                    yq5Var = (yq5) queryLocalInterface;
                }
            }
            a(yq5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof yq5)) {
                    wq5 wq5Var3 = new wq5();
                    wq5Var3.a = readStrongBinder2;
                    wq5Var = wq5Var3;
                } else {
                    wq5Var = (yq5) queryLocalInterface2;
                }
            }
            s47 s47Var = (s47) this.a.get();
            if (s47Var != null && wq5Var != null) {
                s47Var.f.unregister(wq5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (s47Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            s47 s47Var2 = (s47) this.a.get();
            if (s47Var2 != null) {
                vp8Var = s47Var2.g;
                e17 e17Var = s47Var2.i;
                if (vp8Var != null) {
                    float f = vp8Var.d;
                    long j = vp8Var.n;
                    int i4 = vp8Var.a;
                    long j2 = vp8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (e17Var != null) {
                            Bundle bundle3 = e17Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = vp8Var.c;
                        long j7 = vp8Var.e;
                        int i5 = vp8Var.f;
                        CharSequence charSequence = vp8Var.h;
                        List list = vp8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        vp8Var = new vp8(vp8Var.a, j5, j6, vp8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, vp8Var.s, vp8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (vp8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            vp8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            s47 s47Var3 = (s47) this.a.get();
            i3 = s47Var3 != null ? s47Var3.j : -1;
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
            s47 s47Var4 = (s47) this.a.get();
            i3 = s47Var4 != null ? s47Var4.k : -1;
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
        s47 s47Var5 = (s47) this.a.get();
        if (s47Var5 != null && (bundle = s47Var5.e) != null) {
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
