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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d extends Binder implements yq5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(j37 j37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(j37Var);
    }

    @Override // yq5
    public final void C(uq5 uq5Var) {
        j37 j37Var = (j37) this.a.get();
        if (j37Var == null) {
            return;
        }
        j37Var.e.unregister(uq5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (j37Var.d) {
        }
    }

    @Override // yq5
    public final void F(uq5 uq5Var) {
        j37 j37Var = (j37) this.a.get();
        if (j37Var == null) {
            return;
        }
        j37Var.e.register(uq5Var, new x47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (j37Var.d) {
        }
    }

    @Override // yq5
    public final PlaybackStateCompat h() {
        j37 j37Var = (j37) this.a.get();
        if (j37Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = j37Var.f;
        MediaMetadataCompat mediaMetadataCompat = j37Var.h;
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
        uq5 uq5Var = null;
        uq5 uq5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                h95.i();
                return false;
            case 2:
                h95.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof uq5)) {
                        sq5 sq5Var = new sq5();
                        sq5Var.a = readStrongBinder;
                        uq5Var = sq5Var;
                    } else {
                        uq5Var = (uq5) queryLocalInterface;
                    }
                }
                F(uq5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof uq5)) {
                        sq5 sq5Var2 = new sq5();
                        sq5Var2.a = readStrongBinder2;
                        uq5Var2 = sq5Var2;
                    } else {
                        uq5Var2 = (uq5) queryLocalInterface2;
                    }
                }
                C(uq5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                h95.i();
                return false;
            case 6:
                h95.i();
                return false;
            case 7:
                h95.i();
                return false;
            case 8:
                h95.i();
                return false;
            case 9:
                h95.i();
                return false;
            case 10:
                h95.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                h95.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                h95.i();
                return false;
            case 13:
                h95.i();
                return false;
            case 14:
                parcel.readString();
                h95.i();
                return false;
            case 15:
                parcel.readString();
                h95.i();
                return false;
            case 16:
                h95.i();
                return false;
            case 17:
                parcel.readLong();
                h95.i();
                return false;
            case 18:
                h95.i();
                return false;
            case 19:
                h95.i();
                return false;
            case 20:
                h95.i();
                return false;
            case 21:
                h95.i();
                return false;
            case 22:
                h95.i();
                return false;
            case 23:
                h95.i();
                return false;
            case 24:
                parcel.readLong();
                h95.i();
                return false;
            case 25:
                h95.i();
                return false;
            case 26:
                parcel.readString();
                h95.i();
                return false;
            case 27:
                h95.i();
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
            case sv7.S /* 30 */:
                h95.i();
                return false;
            case 31:
                h95.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                h95.i();
                return false;
            case 34:
                parcel.readString();
                h95.i();
                return false;
            case 35:
                parcel.readString();
                h95.i();
                return false;
            case 36:
                h95.i();
                return false;
            case 37:
                j37 j37Var = (j37) atomicReference.get();
                i3 = j37Var != null ? j37Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                h95.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                h95.i();
                return false;
            case 42:
                parcel.readInt();
                h95.i();
                return false;
            case 43:
                h95.i();
                return false;
            case 44:
                parcel.readInt();
                h95.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                h95.i();
                return false;
            case 47:
                j37 j37Var2 = (j37) atomicReference.get();
                i3 = j37Var2 != null ? j37Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                h95.i();
                return false;
            case 49:
                parcel.readFloat();
                h95.i();
                return false;
            case 50:
                ((j37) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case sv7.n0 /* 51 */:
                h95.i();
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
