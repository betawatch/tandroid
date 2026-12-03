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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class d extends Binder implements ko5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(c17 c17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(c17Var);
    }

    @Override // ko5
    public final void C(go5 go5Var) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var == null) {
            return;
        }
        c17Var.e.unregister(go5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (c17Var.d) {
        }
    }

    @Override // ko5
    public final void F(go5 go5Var) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var == null) {
            return;
        }
        c17Var.e.register(go5Var, new q27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (c17Var.d) {
        }
    }

    @Override // ko5
    public final PlaybackStateCompat h() {
        c17 c17Var = (c17) this.a.get();
        if (c17Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = c17Var.f;
        MediaMetadataCompat mediaMetadataCompat = c17Var.h;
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
        go5 go5Var = null;
        go5 go5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                w95.h();
                return false;
            case 2:
                w95.h();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof go5)) {
                        eo5 eo5Var = new eo5();
                        eo5Var.a = readStrongBinder;
                        go5Var = eo5Var;
                    } else {
                        go5Var = (go5) queryLocalInterface;
                    }
                }
                F(go5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof go5)) {
                        eo5 eo5Var2 = new eo5();
                        eo5Var2.a = readStrongBinder2;
                        go5Var2 = eo5Var2;
                    } else {
                        go5Var2 = (go5) queryLocalInterface2;
                    }
                }
                C(go5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                w95.h();
                return false;
            case 6:
                w95.h();
                return false;
            case 7:
                w95.h();
                return false;
            case 8:
                w95.h();
                return false;
            case 9:
                w95.h();
                return false;
            case 10:
                w95.h();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                w95.h();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                w95.h();
                return false;
            case 13:
                w95.h();
                return false;
            case 14:
                parcel.readString();
                w95.h();
                return false;
            case 15:
                parcel.readString();
                w95.h();
                return false;
            case 16:
                w95.h();
                return false;
            case 17:
                parcel.readLong();
                w95.h();
                return false;
            case 18:
                w95.h();
                return false;
            case 19:
                w95.h();
                return false;
            case 20:
                w95.h();
                return false;
            case 21:
                w95.h();
                return false;
            case 22:
                w95.h();
                return false;
            case 23:
                w95.h();
                return false;
            case 24:
                parcel.readLong();
                w95.h();
                return false;
            case 25:
                w95.h();
                return false;
            case 26:
                parcel.readString();
                w95.h();
                return false;
            case 27:
                w95.h();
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
                w95.h();
                return false;
            case 31:
                w95.h();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                w95.h();
                return false;
            case 34:
                parcel.readString();
                w95.h();
                return false;
            case 35:
                parcel.readString();
                w95.h();
                return false;
            case 36:
                w95.h();
                return false;
            case 37:
                c17 c17Var = (c17) atomicReference.get();
                i3 = c17Var != null ? c17Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                w95.h();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                w95.h();
                return false;
            case 42:
                parcel.readInt();
                w95.h();
                return false;
            case 43:
                w95.h();
                return false;
            case 44:
                parcel.readInt();
                w95.h();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                w95.h();
                return false;
            case 47:
                c17 c17Var2 = (c17) atomicReference.get();
                i3 = c17Var2 != null ? c17Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                w95.h();
                return false;
            case 49:
                parcel.readFloat();
                w95.h();
                return false;
            case 50:
                ((c17) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case es7.n0 /* 51 */:
                w95.h();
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
