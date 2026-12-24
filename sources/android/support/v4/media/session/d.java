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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class d extends Binder implements lr5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(o47 o47Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(o47Var);
    }

    @Override // lr5
    public final void C(hr5 hr5Var) {
        o47 o47Var = (o47) this.a.get();
        if (o47Var == null) {
            return;
        }
        o47Var.e.unregister(hr5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (o47Var.d) {
        }
    }

    @Override // lr5
    public final void F(hr5 hr5Var) {
        o47 o47Var = (o47) this.a.get();
        if (o47Var == null) {
            return;
        }
        o47Var.e.register(hr5Var, new b67("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (o47Var.d) {
        }
    }

    @Override // lr5
    public final PlaybackStateCompat h() {
        o47 o47Var = (o47) this.a.get();
        if (o47Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = o47Var.f;
        MediaMetadataCompat mediaMetadataCompat = o47Var.h;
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
        hr5 hr5Var = null;
        hr5 hr5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                ad5.h();
                return false;
            case 2:
                ad5.h();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof hr5)) {
                        fr5 fr5Var = new fr5();
                        fr5Var.a = readStrongBinder;
                        hr5Var = fr5Var;
                    } else {
                        hr5Var = (hr5) queryLocalInterface;
                    }
                }
                F(hr5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof hr5)) {
                        fr5 fr5Var2 = new fr5();
                        fr5Var2.a = readStrongBinder2;
                        hr5Var2 = fr5Var2;
                    } else {
                        hr5Var2 = (hr5) queryLocalInterface2;
                    }
                }
                C(hr5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                ad5.h();
                return false;
            case 6:
                ad5.h();
                return false;
            case 7:
                ad5.h();
                return false;
            case 8:
                ad5.h();
                return false;
            case 9:
                ad5.h();
                return false;
            case 10:
                ad5.h();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ad5.h();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ad5.h();
                return false;
            case 13:
                ad5.h();
                return false;
            case 14:
                parcel.readString();
                ad5.h();
                return false;
            case 15:
                parcel.readString();
                ad5.h();
                return false;
            case 16:
                ad5.h();
                return false;
            case 17:
                parcel.readLong();
                ad5.h();
                return false;
            case 18:
                ad5.h();
                return false;
            case 19:
                ad5.h();
                return false;
            case 20:
                ad5.h();
                return false;
            case 21:
                ad5.h();
                return false;
            case 22:
                ad5.h();
                return false;
            case 23:
                ad5.h();
                return false;
            case 24:
                parcel.readLong();
                ad5.h();
                return false;
            case 25:
                ad5.h();
                return false;
            case 26:
                parcel.readString();
                ad5.h();
                return false;
            case 27:
                ad5.h();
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
            case xw7.S /* 30 */:
                ad5.h();
                return false;
            case 31:
                ad5.h();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                ad5.h();
                return false;
            case 34:
                parcel.readString();
                ad5.h();
                return false;
            case 35:
                parcel.readString();
                ad5.h();
                return false;
            case 36:
                ad5.h();
                return false;
            case 37:
                o47 o47Var = (o47) atomicReference.get();
                i3 = o47Var != null ? o47Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                ad5.h();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                ad5.h();
                return false;
            case 42:
                parcel.readInt();
                ad5.h();
                return false;
            case 43:
                ad5.h();
                return false;
            case 44:
                parcel.readInt();
                ad5.h();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                ad5.h();
                return false;
            case 47:
                o47 o47Var2 = (o47) atomicReference.get();
                i3 = o47Var2 != null ? o47Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                ad5.h();
                return false;
            case 49:
                parcel.readFloat();
                ad5.h();
                return false;
            case 50:
                ((o47) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case xw7.n0 /* 51 */:
                ad5.h();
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
