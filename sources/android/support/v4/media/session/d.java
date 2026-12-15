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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d extends Binder implements ar5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(l37 l37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(l37Var);
    }

    @Override // ar5
    public final void C(wq5 wq5Var) {
        l37 l37Var = (l37) this.a.get();
        if (l37Var == null) {
            return;
        }
        l37Var.e.unregister(wq5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (l37Var.d) {
        }
    }

    @Override // ar5
    public final void F(wq5 wq5Var) {
        l37 l37Var = (l37) this.a.get();
        if (l37Var == null) {
            return;
        }
        l37Var.e.register(wq5Var, new z47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (l37Var.d) {
        }
    }

    @Override // ar5
    public final PlaybackStateCompat h() {
        l37 l37Var = (l37) this.a.get();
        if (l37Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = l37Var.f;
        MediaMetadataCompat mediaMetadataCompat = l37Var.h;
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
        wq5 wq5Var = null;
        wq5 wq5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                j95.i();
                return false;
            case 2:
                j95.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof wq5)) {
                        uq5 uq5Var = new uq5();
                        uq5Var.a = readStrongBinder;
                        wq5Var = uq5Var;
                    } else {
                        wq5Var = (wq5) queryLocalInterface;
                    }
                }
                F(wq5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof wq5)) {
                        uq5 uq5Var2 = new uq5();
                        uq5Var2.a = readStrongBinder2;
                        wq5Var2 = uq5Var2;
                    } else {
                        wq5Var2 = (wq5) queryLocalInterface2;
                    }
                }
                C(wq5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                j95.i();
                return false;
            case 6:
                j95.i();
                return false;
            case 7:
                j95.i();
                return false;
            case 8:
                j95.i();
                return false;
            case 9:
                j95.i();
                return false;
            case 10:
                j95.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                j95.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                j95.i();
                return false;
            case 13:
                j95.i();
                return false;
            case 14:
                parcel.readString();
                j95.i();
                return false;
            case 15:
                parcel.readString();
                j95.i();
                return false;
            case 16:
                j95.i();
                return false;
            case 17:
                parcel.readLong();
                j95.i();
                return false;
            case 18:
                j95.i();
                return false;
            case 19:
                j95.i();
                return false;
            case 20:
                j95.i();
                return false;
            case 21:
                j95.i();
                return false;
            case 22:
                j95.i();
                return false;
            case 23:
                j95.i();
                return false;
            case 24:
                parcel.readLong();
                j95.i();
                return false;
            case 25:
                j95.i();
                return false;
            case 26:
                parcel.readString();
                j95.i();
                return false;
            case 27:
                j95.i();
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
            case uv7.S /* 30 */:
                j95.i();
                return false;
            case 31:
                j95.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                j95.i();
                return false;
            case 34:
                parcel.readString();
                j95.i();
                return false;
            case 35:
                parcel.readString();
                j95.i();
                return false;
            case 36:
                j95.i();
                return false;
            case 37:
                l37 l37Var = (l37) atomicReference.get();
                i3 = l37Var != null ? l37Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                j95.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                j95.i();
                return false;
            case 42:
                parcel.readInt();
                j95.i();
                return false;
            case 43:
                j95.i();
                return false;
            case 44:
                parcel.readInt();
                j95.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                j95.i();
                return false;
            case 47:
                l37 l37Var2 = (l37) atomicReference.get();
                i3 = l37Var2 != null ? l37Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                j95.i();
                return false;
            case 49:
                parcel.readFloat();
                j95.i();
                return false;
            case 50:
                ((l37) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case uv7.n0 /* 51 */:
                j95.i();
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
