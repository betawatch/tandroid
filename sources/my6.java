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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class my6 extends Binder implements yl5 {
    public static final /* synthetic */ int b = 0;
    public final WeakReference a;

    public my6(ny6 ny6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(ny6Var);
    }

    public final void a(ul5 ul5Var) {
        ny6 ny6Var = (ny6) this.a.get();
        if (ny6Var == null || ul5Var == null) {
            return;
        }
        ny6Var.f.register(ul5Var, new zz6("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ny6Var.d) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [ul5] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        Bundle bundle;
        ul5 ul5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        hi8 hi8Var = null;
        sl5 sl5Var = null;
        if (i == 3) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof ul5)) {
                    sl5 sl5Var2 = new sl5();
                    sl5Var2.a = readStrongBinder;
                    ul5Var = sl5Var2;
                } else {
                    ul5Var = (ul5) queryLocalInterface;
                }
            }
            a(ul5Var);
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof ul5)) {
                    sl5 sl5Var3 = new sl5();
                    sl5Var3.a = readStrongBinder2;
                    sl5Var = sl5Var3;
                } else {
                    sl5Var = (ul5) queryLocalInterface2;
                }
            }
            ny6 ny6Var = (ny6) this.a.get();
            if (ny6Var != null && sl5Var != null) {
                ny6Var.f.unregister(sl5Var);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (ny6Var.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        if (i == 28) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ny6 ny6Var2 = (ny6) this.a.get();
            if (ny6Var2 != null) {
                hi8Var = ny6Var2.g;
                zu6 zu6Var = ny6Var2.i;
                if (hi8Var != null) {
                    float f = hi8Var.d;
                    long j = hi8Var.n;
                    int i4 = hi8Var.a;
                    long j2 = hi8Var.b;
                    long j3 = -1;
                    if (j2 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j > 0)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                        if (zu6Var != null) {
                            Bundle bundle3 = zu6Var.a;
                            if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                j3 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                            }
                        }
                        long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                        ArrayList arrayList = new ArrayList();
                        long j6 = hi8Var.c;
                        long j7 = hi8Var.e;
                        int i5 = hi8Var.f;
                        CharSequence charSequence = hi8Var.h;
                        List list = hi8Var.r;
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        hi8Var = new hi8(hi8Var.a, j5, j6, hi8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, hi8Var.s, hi8Var.w);
                    }
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (hi8Var == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            hi8Var.writeToParcel(parcel2, 1);
            return true;
        }
        if (i == 37) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            ny6 ny6Var3 = (ny6) this.a.get();
            i3 = ny6Var3 != null ? ny6Var3.j : -1;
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
            ny6 ny6Var4 = (ny6) this.a.get();
            i3 = ny6Var4 != null ? ny6Var4.k : -1;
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
        ny6 ny6Var5 = (ny6) this.a.get();
        if (ny6Var5 != null && (bundle = ny6Var5.e) != null) {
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
