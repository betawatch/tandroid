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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class d extends Binder implements on5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(h07 h07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(h07Var);
    }

    @Override // on5
    public final void C(kn5 kn5Var) {
        h07 h07Var = (h07) this.a.get();
        if (h07Var == null) {
            return;
        }
        h07Var.e.unregister(kn5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (h07Var.d) {
        }
    }

    @Override // on5
    public final void F(kn5 kn5Var) {
        h07 h07Var = (h07) this.a.get();
        if (h07Var == null) {
            return;
        }
        h07Var.e.register(kn5Var, new v17("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (h07Var.d) {
        }
    }

    @Override // on5
    public final PlaybackStateCompat h() {
        h07 h07Var = (h07) this.a.get();
        if (h07Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = h07Var.f;
        MediaMetadataCompat mediaMetadataCompat = h07Var.h;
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
        kn5 kn5Var = null;
        kn5 kn5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                a95.g();
                return false;
            case 2:
                a95.g();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof kn5)) {
                        in5 in5Var = new in5();
                        in5Var.a = readStrongBinder;
                        kn5Var = in5Var;
                    } else {
                        kn5Var = (kn5) queryLocalInterface;
                    }
                }
                F(kn5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof kn5)) {
                        in5 in5Var2 = new in5();
                        in5Var2.a = readStrongBinder2;
                        kn5Var2 = in5Var2;
                    } else {
                        kn5Var2 = (kn5) queryLocalInterface2;
                    }
                }
                C(kn5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                a95.g();
                return false;
            case 6:
                a95.g();
                return false;
            case 7:
                a95.g();
                return false;
            case 8:
                a95.g();
                return false;
            case 9:
                a95.g();
                return false;
            case 10:
                a95.g();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                a95.g();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                a95.g();
                return false;
            case 13:
                a95.g();
                return false;
            case 14:
                parcel.readString();
                a95.g();
                return false;
            case 15:
                parcel.readString();
                a95.g();
                return false;
            case 16:
                a95.g();
                return false;
            case 17:
                parcel.readLong();
                a95.g();
                return false;
            case 18:
                a95.g();
                return false;
            case 19:
                a95.g();
                return false;
            case 20:
                a95.g();
                return false;
            case 21:
                a95.g();
                return false;
            case 22:
                a95.g();
                return false;
            case 23:
                a95.g();
                return false;
            case 24:
                parcel.readLong();
                a95.g();
                return false;
            case 25:
                a95.g();
                return false;
            case 26:
                parcel.readString();
                a95.g();
                return false;
            case 27:
                a95.g();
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
            case or7.S /* 30 */:
                a95.g();
                return false;
            case 31:
                a95.g();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                a95.g();
                return false;
            case 34:
                parcel.readString();
                a95.g();
                return false;
            case 35:
                parcel.readString();
                a95.g();
                return false;
            case 36:
                a95.g();
                return false;
            case 37:
                h07 h07Var = (h07) atomicReference.get();
                i3 = h07Var != null ? h07Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                a95.g();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                a95.g();
                return false;
            case 42:
                parcel.readInt();
                a95.g();
                return false;
            case 43:
                a95.g();
                return false;
            case 44:
                parcel.readInt();
                a95.g();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                a95.g();
                return false;
            case 47:
                h07 h07Var2 = (h07) atomicReference.get();
                i3 = h07Var2 != null ? h07Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                a95.g();
                return false;
            case 49:
                parcel.readFloat();
                a95.g();
                return false;
            case 50:
                ((h07) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case or7.n0 /* 51 */:
                a95.g();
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
