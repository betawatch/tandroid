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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l27 extends Binder implements zp5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public l27(m27 m27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(m27Var);
    }

    public final void a(vp5 vp5Var) {
        m27 m27Var = (m27) this.a.get();
        if (m27Var == null || vp5Var == null) {
            return;
        }
        m27Var.f.register(vp5Var, new x37("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (m27Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [vp5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        vp5 vp5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        jn8 jn8Var = null;
        tp5 tp5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof vp5)) {
                    tp5 tp5Var2 = new tp5();
                    tp5Var2.a = readStrongBinder;
                    vp5Var = tp5Var2;
                } else {
                    vp5Var = (vp5) queryLocalInterface;
                }
            }
            a(vp5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof vp5)) {
                    tp5 tp5Var3 = new tp5();
                    tp5Var3.a = readStrongBinder2;
                    tp5Var = tp5Var3;
                } else {
                    tp5Var = (vp5) queryLocalInterface2;
                }
            }
            m27 m27Var = (m27) this.a.get();
            if (m27Var != null && tp5Var != null) {
                m27Var.f.unregister(tp5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (m27Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            m27 m27Var2 = (m27) this.a.get();
            if (m27Var2 != null) {
                jn8Var = m27Var2.g;
                wy6 wy6Var = m27Var2.i;
                if (jn8Var != null) {
                    float f = jn8Var.d;
                    long j = jn8Var.n;
                    int i4 = jn8Var.a;
                    long j2 = jn8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (wy6Var != null) {
                            Bundle bundle3 = wy6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = jn8Var.c;
                        long j7 = jn8Var.e;
                        int i5 = jn8Var.f;
                        CharSequence charSequence = jn8Var.h;
                        List list = jn8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        jn8Var = new jn8(jn8Var.a, j5, j6, jn8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, jn8Var.s, jn8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (jn8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            jn8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            m27 m27Var3 = (m27) this.a.get();
            i3 = m27Var3 != null ? m27Var3.j : -1;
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
            m27 m27Var4 = (m27) this.a.get();
            i3 = m27Var4 != null ? m27Var4.k : -1;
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
        m27 m27Var5 = (m27) this.a.get();
        if (m27Var5 != null && (bundle = m27Var5.e) != null) {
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
