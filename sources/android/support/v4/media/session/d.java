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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d extends Binder implements jo5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(b17 b17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(b17Var);
    }

    @Override // jo5
    public final void C(fo5 fo5Var) {
        b17 b17Var = (b17) this.a.get();
        if (b17Var == null) {
            return;
        }
        b17Var.e.unregister(fo5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (b17Var.d) {
        }
    }

    @Override // jo5
    public final void F(fo5 fo5Var) {
        b17 b17Var = (b17) this.a.get();
        if (b17Var == null) {
            return;
        }
        b17Var.e.register(fo5Var, new p27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (b17Var.d) {
        }
    }

    @Override // jo5
    public final PlaybackStateCompat h() {
        b17 b17Var = (b17) this.a.get();
        if (b17Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = b17Var.f;
        MediaMetadataCompat mediaMetadataCompat = b17Var.h;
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
        fo5 fo5Var = null;
        fo5 fo5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                v95.g();
                return false;
            case 2:
                v95.g();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof fo5)) {
                        do5 do5Var = new do5();
                        do5Var.a = readStrongBinder;
                        fo5Var = do5Var;
                    } else {
                        fo5Var = (fo5) queryLocalInterface;
                    }
                }
                F(fo5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof fo5)) {
                        do5 do5Var2 = new do5();
                        do5Var2.a = readStrongBinder2;
                        fo5Var2 = do5Var2;
                    } else {
                        fo5Var2 = (fo5) queryLocalInterface2;
                    }
                }
                C(fo5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                v95.g();
                return false;
            case 6:
                v95.g();
                return false;
            case 7:
                v95.g();
                return false;
            case 8:
                v95.g();
                return false;
            case 9:
                v95.g();
                return false;
            case 10:
                v95.g();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                v95.g();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                v95.g();
                return false;
            case 13:
                v95.g();
                return false;
            case 14:
                parcel.readString();
                v95.g();
                return false;
            case 15:
                parcel.readString();
                v95.g();
                return false;
            case 16:
                v95.g();
                return false;
            case 17:
                parcel.readLong();
                v95.g();
                return false;
            case 18:
                v95.g();
                return false;
            case 19:
                v95.g();
                return false;
            case 20:
                v95.g();
                return false;
            case 21:
                v95.g();
                return false;
            case 22:
                v95.g();
                return false;
            case 23:
                v95.g();
                return false;
            case 24:
                parcel.readLong();
                v95.g();
                return false;
            case 25:
                v95.g();
                return false;
            case 26:
                parcel.readString();
                v95.g();
                return false;
            case 27:
                v95.g();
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
            case es7.S /* 30 */:
                v95.g();
                return false;
            case 31:
                v95.g();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                v95.g();
                return false;
            case 34:
                parcel.readString();
                v95.g();
                return false;
            case 35:
                parcel.readString();
                v95.g();
                return false;
            case 36:
                v95.g();
                return false;
            case 37:
                b17 b17Var = (b17) atomicReference.get();
                i3 = b17Var != null ? b17Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                v95.g();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                v95.g();
                return false;
            case 42:
                parcel.readInt();
                v95.g();
                return false;
            case 43:
                v95.g();
                return false;
            case 44:
                parcel.readInt();
                v95.g();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                v95.g();
                return false;
            case 47:
                b17 b17Var2 = (b17) atomicReference.get();
                i3 = b17Var2 != null ? b17Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                v95.g();
                return false;
            case 49:
                parcel.readFloat();
                v95.g();
                return false;
            case 50:
                ((b17) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case es7.n0 /* 51 */:
                v95.g();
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
