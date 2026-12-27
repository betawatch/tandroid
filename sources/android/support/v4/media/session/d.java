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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d extends Binder implements qw5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(ga7 ga7Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(ga7Var);
    }

    @Override // qw5
    public final void C(mw5 mw5Var) {
        ga7 ga7Var = (ga7) this.a.get();
        if (ga7Var == null) {
            return;
        }
        ga7Var.e.unregister(mw5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (ga7Var.d) {
        }
    }

    @Override // qw5
    public final void F(mw5 mw5Var) {
        ga7 ga7Var = (ga7) this.a.get();
        if (ga7Var == null) {
            return;
        }
        ga7Var.e.register(mw5Var, new ub7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ga7Var.d) {
        }
    }

    @Override // qw5
    public final PlaybackStateCompat h() {
        ga7 ga7Var = (ga7) this.a.get();
        if (ga7Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = ga7Var.f;
        MediaMetadataCompat mediaMetadataCompat = ga7Var.h;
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
        mw5 mw5Var = null;
        mw5 mw5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                ye5.i();
                return false;
            case 2:
                ye5.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof mw5)) {
                        kw5 kw5Var = new kw5();
                        kw5Var.a = readStrongBinder;
                        mw5Var = kw5Var;
                    } else {
                        mw5Var = (mw5) queryLocalInterface;
                    }
                }
                F(mw5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof mw5)) {
                        kw5 kw5Var2 = new kw5();
                        kw5Var2.a = readStrongBinder2;
                        mw5Var2 = kw5Var2;
                    } else {
                        mw5Var2 = (mw5) queryLocalInterface2;
                    }
                }
                C(mw5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                ye5.i();
                return false;
            case 6:
                ye5.i();
                return false;
            case 7:
                ye5.i();
                return false;
            case 8:
                ye5.i();
                return false;
            case 9:
                ye5.i();
                return false;
            case 10:
                ye5.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ye5.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ye5.i();
                return false;
            case 13:
                ye5.i();
                return false;
            case 14:
                parcel.readString();
                ye5.i();
                return false;
            case 15:
                parcel.readString();
                ye5.i();
                return false;
            case 16:
                ye5.i();
                return false;
            case 17:
                parcel.readLong();
                ye5.i();
                return false;
            case 18:
                ye5.i();
                return false;
            case 19:
                ye5.i();
                return false;
            case 20:
                ye5.i();
                return false;
            case 21:
                ye5.i();
                return false;
            case 22:
                ye5.i();
                return false;
            case 23:
                ye5.i();
                return false;
            case 24:
                parcel.readLong();
                ye5.i();
                return false;
            case 25:
                ye5.i();
                return false;
            case 26:
                parcel.readString();
                ye5.i();
                return false;
            case 27:
                ye5.i();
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
            case e38.S /* 30 */:
                ye5.i();
                return false;
            case 31:
                ye5.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                ye5.i();
                return false;
            case 34:
                parcel.readString();
                ye5.i();
                return false;
            case 35:
                parcel.readString();
                ye5.i();
                return false;
            case 36:
                ye5.i();
                return false;
            case 37:
                ga7 ga7Var = (ga7) atomicReference.get();
                i3 = ga7Var != null ? ga7Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                ye5.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                ye5.i();
                return false;
            case 42:
                parcel.readInt();
                ye5.i();
                return false;
            case 43:
                ye5.i();
                return false;
            case 44:
                parcel.readInt();
                ye5.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                ye5.i();
                return false;
            case 47:
                ga7 ga7Var2 = (ga7) atomicReference.get();
                i3 = ga7Var2 != null ? ga7Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                ye5.i();
                return false;
            case 49:
                parcel.readFloat();
                ye5.i();
                return false;
            case 50:
                ((ga7) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case e38.n0 /* 51 */:
                ye5.i();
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
