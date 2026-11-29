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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d extends Binder implements im5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(bz6 bz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(bz6Var);
    }

    @Override // im5
    public final void C(em5 em5Var) {
        bz6 bz6Var = (bz6) this.a.get();
        if (bz6Var == null) {
            return;
        }
        bz6Var.e.unregister(em5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (bz6Var.d) {
        }
    }

    @Override // im5
    public final void F(em5 em5Var) {
        bz6 bz6Var = (bz6) this.a.get();
        if (bz6Var == null) {
            return;
        }
        bz6Var.e.register(em5Var, new p07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (bz6Var.d) {
        }
    }

    @Override // im5
    public final PlaybackStateCompat h() {
        bz6 bz6Var = (bz6) this.a.get();
        if (bz6Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = bz6Var.f;
        MediaMetadataCompat mediaMetadataCompat = bz6Var.h;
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
        em5 em5Var = null;
        em5 em5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                no5.f();
                return false;
            case 2:
                no5.f();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof em5)) {
                        cm5 cm5Var = new cm5();
                        cm5Var.a = readStrongBinder;
                        em5Var = cm5Var;
                    } else {
                        em5Var = (em5) queryLocalInterface;
                    }
                }
                F(em5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof em5)) {
                        cm5 cm5Var2 = new cm5();
                        cm5Var2.a = readStrongBinder2;
                        em5Var2 = cm5Var2;
                    } else {
                        em5Var2 = (em5) queryLocalInterface2;
                    }
                }
                C(em5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                no5.f();
                return false;
            case 6:
                no5.f();
                return false;
            case 7:
                no5.f();
                return false;
            case 8:
                no5.f();
                return false;
            case 9:
                no5.f();
                return false;
            case 10:
                no5.f();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                no5.f();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                no5.f();
                return false;
            case 13:
                no5.f();
                return false;
            case 14:
                parcel.readString();
                no5.f();
                return false;
            case 15:
                parcel.readString();
                no5.f();
                return false;
            case 16:
                no5.f();
                return false;
            case 17:
                parcel.readLong();
                no5.f();
                return false;
            case 18:
                no5.f();
                return false;
            case 19:
                no5.f();
                return false;
            case 20:
                no5.f();
                return false;
            case 21:
                no5.f();
                return false;
            case 22:
                no5.f();
                return false;
            case 23:
                no5.f();
                return false;
            case 24:
                parcel.readLong();
                no5.f();
                return false;
            case 25:
                no5.f();
                return false;
            case 26:
                parcel.readString();
                no5.f();
                return false;
            case 27:
                no5.f();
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
            case op7.S /* 30 */:
                no5.f();
                return false;
            case 31:
                no5.f();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                no5.f();
                return false;
            case 34:
                parcel.readString();
                no5.f();
                return false;
            case 35:
                parcel.readString();
                no5.f();
                return false;
            case 36:
                no5.f();
                return false;
            case 37:
                bz6 bz6Var = (bz6) atomicReference.get();
                i3 = bz6Var != null ? bz6Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                no5.f();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                no5.f();
                return false;
            case 42:
                parcel.readInt();
                no5.f();
                return false;
            case 43:
                no5.f();
                return false;
            case 44:
                parcel.readInt();
                no5.f();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                no5.f();
                return false;
            case 47:
                bz6 bz6Var2 = (bz6) atomicReference.get();
                i3 = bz6Var2 != null ? bz6Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                no5.f();
                return false;
            case 49:
                parcel.readFloat();
                no5.f();
                return false;
            case 50:
                ((bz6) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case op7.n0 /* 51 */:
                no5.f();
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
