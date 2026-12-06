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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d extends Binder implements xo5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(s17 s17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(s17Var);
    }

    @Override // xo5
    public final void C(to5 to5Var) {
        s17 s17Var = (s17) this.a.get();
        if (s17Var == null) {
            return;
        }
        s17Var.e.unregister(to5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (s17Var.d) {
        }
    }

    @Override // xo5
    public final void F(to5 to5Var) {
        s17 s17Var = (s17) this.a.get();
        if (s17Var == null) {
            return;
        }
        s17Var.e.register(to5Var, new g37("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (s17Var.d) {
        }
    }

    @Override // xo5
    public final PlaybackStateCompat h() {
        s17 s17Var = (s17) this.a.get();
        if (s17Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = s17Var.f;
        MediaMetadataCompat mediaMetadataCompat = s17Var.h;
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
        to5 to5Var = null;
        to5 to5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                ka5.h();
                return false;
            case 2:
                ka5.h();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof to5)) {
                        ro5 ro5Var = new ro5();
                        ro5Var.a = readStrongBinder;
                        to5Var = ro5Var;
                    } else {
                        to5Var = (to5) queryLocalInterface;
                    }
                }
                F(to5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof to5)) {
                        ro5 ro5Var2 = new ro5();
                        ro5Var2.a = readStrongBinder2;
                        to5Var2 = ro5Var2;
                    } else {
                        to5Var2 = (to5) queryLocalInterface2;
                    }
                }
                C(to5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                ka5.h();
                return false;
            case 6:
                ka5.h();
                return false;
            case 7:
                ka5.h();
                return false;
            case 8:
                ka5.h();
                return false;
            case 9:
                ka5.h();
                return false;
            case 10:
                ka5.h();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ka5.h();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ka5.h();
                return false;
            case 13:
                ka5.h();
                return false;
            case 14:
                parcel.readString();
                ka5.h();
                return false;
            case 15:
                parcel.readString();
                ka5.h();
                return false;
            case 16:
                ka5.h();
                return false;
            case 17:
                parcel.readLong();
                ka5.h();
                return false;
            case 18:
                ka5.h();
                return false;
            case 19:
                ka5.h();
                return false;
            case 20:
                ka5.h();
                return false;
            case 21:
                ka5.h();
                return false;
            case 22:
                ka5.h();
                return false;
            case 23:
                ka5.h();
                return false;
            case 24:
                parcel.readLong();
                ka5.h();
                return false;
            case 25:
                ka5.h();
                return false;
            case 26:
                parcel.readString();
                ka5.h();
                return false;
            case 27:
                ka5.h();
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
            case yt7.S /* 30 */:
                ka5.h();
                return false;
            case 31:
                ka5.h();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                ka5.h();
                return false;
            case 34:
                parcel.readString();
                ka5.h();
                return false;
            case 35:
                parcel.readString();
                ka5.h();
                return false;
            case 36:
                ka5.h();
                return false;
            case 37:
                s17 s17Var = (s17) atomicReference.get();
                i3 = s17Var != null ? s17Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                ka5.h();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                ka5.h();
                return false;
            case 42:
                parcel.readInt();
                ka5.h();
                return false;
            case 43:
                ka5.h();
                return false;
            case 44:
                parcel.readInt();
                ka5.h();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                ka5.h();
                return false;
            case 47:
                s17 s17Var2 = (s17) atomicReference.get();
                i3 = s17Var2 != null ? s17Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                ka5.h();
                return false;
            case 49:
                parcel.readFloat();
                ka5.h();
                return false;
            case 50:
                ((s17) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case yt7.n0 /* 51 */:
                ka5.h();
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
