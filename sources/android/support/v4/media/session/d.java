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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d extends Binder implements vw5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(z97 z97Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(z97Var);
    }

    @Override // vw5
    public final void C(rw5 rw5Var) {
        z97 z97Var = (z97) this.a.get();
        if (z97Var == null) {
            return;
        }
        z97Var.e.unregister(rw5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (z97Var.d) {
        }
    }

    @Override // vw5
    public final void F(rw5 rw5Var) {
        z97 z97Var = (z97) this.a.get();
        if (z97Var == null) {
            return;
        }
        z97Var.e.register(rw5Var, new nb7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (z97Var.d) {
        }
    }

    @Override // vw5
    public final PlaybackStateCompat h() {
        z97 z97Var = (z97) this.a.get();
        if (z97Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = z97Var.f;
        MediaMetadataCompat mediaMetadataCompat = z97Var.h;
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
        rw5 rw5Var = null;
        rw5 rw5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                bf5.i();
                return false;
            case 2:
                bf5.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof rw5)) {
                        pw5 pw5Var = new pw5();
                        pw5Var.a = readStrongBinder;
                        rw5Var = pw5Var;
                    } else {
                        rw5Var = (rw5) queryLocalInterface;
                    }
                }
                F(rw5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof rw5)) {
                        pw5 pw5Var2 = new pw5();
                        pw5Var2.a = readStrongBinder2;
                        rw5Var2 = pw5Var2;
                    } else {
                        rw5Var2 = (rw5) queryLocalInterface2;
                    }
                }
                C(rw5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                bf5.i();
                return false;
            case 6:
                bf5.i();
                return false;
            case 7:
                bf5.i();
                return false;
            case 8:
                bf5.i();
                return false;
            case 9:
                bf5.i();
                return false;
            case 10:
                bf5.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                bf5.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                bf5.i();
                return false;
            case 13:
                bf5.i();
                return false;
            case 14:
                parcel.readString();
                bf5.i();
                return false;
            case 15:
                parcel.readString();
                bf5.i();
                return false;
            case 16:
                bf5.i();
                return false;
            case 17:
                parcel.readLong();
                bf5.i();
                return false;
            case 18:
                bf5.i();
                return false;
            case 19:
                bf5.i();
                return false;
            case 20:
                bf5.i();
                return false;
            case 21:
                bf5.i();
                return false;
            case 22:
                bf5.i();
                return false;
            case 23:
                bf5.i();
                return false;
            case 24:
                parcel.readLong();
                bf5.i();
                return false;
            case 25:
                bf5.i();
                return false;
            case 26:
                parcel.readString();
                bf5.i();
                return false;
            case 27:
                bf5.i();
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
            case v28.S /* 30 */:
                bf5.i();
                return false;
            case 31:
                bf5.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                bf5.i();
                return false;
            case 34:
                parcel.readString();
                bf5.i();
                return false;
            case 35:
                parcel.readString();
                bf5.i();
                return false;
            case 36:
                bf5.i();
                return false;
            case 37:
                z97 z97Var = (z97) atomicReference.get();
                i3 = z97Var != null ? z97Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                bf5.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                bf5.i();
                return false;
            case 42:
                parcel.readInt();
                bf5.i();
                return false;
            case 43:
                bf5.i();
                return false;
            case 44:
                parcel.readInt();
                bf5.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                bf5.i();
                return false;
            case 47:
                z97 z97Var2 = (z97) atomicReference.get();
                i3 = z97Var2 != null ? z97Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                bf5.i();
                return false;
            case 49:
                parcel.readFloat();
                bf5.i();
                return false;
            case 50:
                ((z97) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case v28.n0 /* 51 */:
                bf5.i();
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
