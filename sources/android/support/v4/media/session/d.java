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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d extends Binder implements bq5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(w27 w27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(w27Var);
    }

    @Override // bq5
    public final void C(xp5 xp5Var) {
        w27 w27Var = (w27) this.a.get();
        if (w27Var == null) {
            return;
        }
        w27Var.e.unregister(xp5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (w27Var.d) {
        }
    }

    @Override // bq5
    public final void F(xp5 xp5Var) {
        w27 w27Var = (w27) this.a.get();
        if (w27Var == null) {
            return;
        }
        w27Var.e.register(xp5Var, new k47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (w27Var.d) {
        }
    }

    @Override // bq5
    public final PlaybackStateCompat h() {
        w27 w27Var = (w27) this.a.get();
        if (w27Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = w27Var.f;
        MediaMetadataCompat mediaMetadataCompat = w27Var.h;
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
        xp5 xp5Var = null;
        xp5 xp5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                pb5.i();
                return false;
            case 2:
                pb5.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof xp5)) {
                        vp5 vp5Var = new vp5();
                        vp5Var.a = readStrongBinder;
                        xp5Var = vp5Var;
                    } else {
                        xp5Var = (xp5) queryLocalInterface;
                    }
                }
                F(xp5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof xp5)) {
                        vp5 vp5Var2 = new vp5();
                        vp5Var2.a = readStrongBinder2;
                        xp5Var2 = vp5Var2;
                    } else {
                        xp5Var2 = (xp5) queryLocalInterface2;
                    }
                }
                C(xp5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                pb5.i();
                return false;
            case 6:
                pb5.i();
                return false;
            case 7:
                pb5.i();
                return false;
            case 8:
                pb5.i();
                return false;
            case 9:
                pb5.i();
                return false;
            case 10:
                pb5.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                pb5.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                pb5.i();
                return false;
            case 13:
                pb5.i();
                return false;
            case 14:
                parcel.readString();
                pb5.i();
                return false;
            case 15:
                parcel.readString();
                pb5.i();
                return false;
            case 16:
                pb5.i();
                return false;
            case 17:
                parcel.readLong();
                pb5.i();
                return false;
            case 18:
                pb5.i();
                return false;
            case 19:
                pb5.i();
                return false;
            case 20:
                pb5.i();
                return false;
            case 21:
                pb5.i();
                return false;
            case 22:
                pb5.i();
                return false;
            case 23:
                pb5.i();
                return false;
            case 24:
                parcel.readLong();
                pb5.i();
                return false;
            case 25:
                pb5.i();
                return false;
            case 26:
                parcel.readString();
                pb5.i();
                return false;
            case 27:
                pb5.i();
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
            case dv7.S /* 30 */:
                pb5.i();
                return false;
            case 31:
                pb5.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                pb5.i();
                return false;
            case 34:
                parcel.readString();
                pb5.i();
                return false;
            case 35:
                parcel.readString();
                pb5.i();
                return false;
            case 36:
                pb5.i();
                return false;
            case 37:
                w27 w27Var = (w27) atomicReference.get();
                i3 = w27Var != null ? w27Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                pb5.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                pb5.i();
                return false;
            case 42:
                parcel.readInt();
                pb5.i();
                return false;
            case 43:
                pb5.i();
                return false;
            case 44:
                parcel.readInt();
                pb5.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                pb5.i();
                return false;
            case 47:
                w27 w27Var2 = (w27) atomicReference.get();
                i3 = w27Var2 != null ? w27Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                pb5.i();
                return false;
            case 49:
                parcel.readFloat();
                pb5.i();
                return false;
            case 50:
                ((w27) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case dv7.n0 /* 51 */:
                pb5.i();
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
