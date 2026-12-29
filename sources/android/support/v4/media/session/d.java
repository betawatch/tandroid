package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d extends Binder implements dr5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(q47 q47Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(q47Var);
    }

    @Override // dr5
    public final void C(zq5 zq5Var) {
        q47 q47Var = (q47) this.a.get();
        if (q47Var == null) {
            return;
        }
        q47Var.e.unregister(zq5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (q47Var.d) {
        }
    }

    @Override // dr5
    public final void F(zq5 zq5Var) {
        q47 q47Var = (q47) this.a.get();
        if (q47Var == null) {
            return;
        }
        q47Var.e.register(zq5Var, new f67("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (q47Var.d) {
        }
    }

    @Override // dr5
    public final PlaybackStateCompat h() {
        q47 q47Var = (q47) this.a.get();
        if (q47Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = q47Var.f;
        MediaMetadataCompat mediaMetadataCompat = q47Var.h;
        if (playbackStateCompat != null) {
            float f = playbackStateCompat.d;
            long j = playbackStateCompat.n;
            int i = playbackStateCompat.a;
            long j2 = playbackStateCompat.b;
            long j3 = -1;
            if (j2 != -1 && ((i == 3 || i == 4 || i == 5) && j > 0)) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                if (mediaMetadataCompat != null) {
                    Bundle bundle = mediaMetadataCompat.a;
                    if (bundle.containsKey("android.media.metadata.DURATION")) {
                        j3 = bundle.getLong("android.media.metadata.DURATION", 0L);
                    }
                }
                long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                ArrayList arrayList = new ArrayList();
                long j6 = playbackStateCompat.c;
                long j7 = playbackStateCompat.e;
                int i2 = playbackStateCompat.f;
                CharSequence charSequence = playbackStateCompat.h;
                ArrayList arrayList2 = playbackStateCompat.r;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                return new PlaybackStateCompat(playbackStateCompat.a, j5, j6, playbackStateCompat.d, j7, i2, charSequence, elapsedRealtime, arrayList, playbackStateCompat.s, playbackStateCompat.w);
            }
        }
        return playbackStateCompat;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        zq5 zq5Var = null;
        zq5 zq5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                wa5.i();
                return false;
            case 2:
                wa5.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof zq5)) {
                        xq5 xq5Var = new xq5();
                        xq5Var.a = readStrongBinder;
                        zq5Var = xq5Var;
                    } else {
                        zq5Var = (zq5) queryLocalInterface;
                    }
                }
                F(zq5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof zq5)) {
                        xq5 xq5Var2 = new xq5();
                        xq5Var2.a = readStrongBinder2;
                        zq5Var2 = xq5Var2;
                    } else {
                        zq5Var2 = (zq5) queryLocalInterface2;
                    }
                }
                C(zq5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                wa5.i();
                return false;
            case 6:
                wa5.i();
                return false;
            case 7:
                wa5.i();
                return false;
            case 8:
                wa5.i();
                return false;
            case 9:
                wa5.i();
                return false;
            case 10:
                wa5.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                wa5.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                wa5.i();
                return false;
            case 13:
                wa5.i();
                return false;
            case 14:
                parcel.readString();
                wa5.i();
                return false;
            case 15:
                parcel.readString();
                wa5.i();
                return false;
            case 16:
                wa5.i();
                return false;
            case 17:
                parcel.readLong();
                wa5.i();
                return false;
            case 18:
                wa5.i();
                return false;
            case 19:
                wa5.i();
                return false;
            case 20:
                wa5.i();
                return false;
            case 21:
                wa5.i();
                return false;
            case 22:
                wa5.i();
                return false;
            case 23:
                wa5.i();
                return false;
            case 24:
                parcel.readLong();
                wa5.i();
                return false;
            case 25:
                wa5.i();
                return false;
            case 26:
                parcel.readString();
                wa5.i();
                return false;
            case 27:
                wa5.i();
                return false;
            case 28:
                PlaybackStateCompat h = h();
                parcel2.writeNoException();
                if (h == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                h.writeToParcel(parcel2, 1);
                return true;
            case 29:
                parcel2.writeNoException();
                parcel2.writeInt(-1);
                return true;
            case ex7.S /* 30 */:
                wa5.i();
                return false;
            case 31:
                wa5.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                wa5.i();
                return false;
            case 34:
                parcel.readString();
                wa5.i();
                return false;
            case 35:
                parcel.readString();
                wa5.i();
                return false;
            case 36:
                wa5.i();
                return false;
            case 37:
                q47 q47Var = (q47) atomicReference.get();
                i3 = q47Var != null ? q47Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                wa5.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                wa5.i();
                return false;
            case 42:
                parcel.readInt();
                wa5.i();
                return false;
            case 43:
                wa5.i();
                return false;
            case 44:
                parcel.readInt();
                wa5.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                wa5.i();
                return false;
            case 47:
                q47 q47Var2 = (q47) atomicReference.get();
                i3 = q47Var2 != null ? q47Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                wa5.i();
                return false;
            case 49:
                parcel.readFloat();
                wa5.i();
                return false;
            case 50:
                ((q47) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case ex7.n0 /* 51 */:
                wa5.i();
                return false;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
