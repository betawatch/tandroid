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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class d extends Binder implements vq5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(f37 f37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(f37Var);
    }

    @Override // vq5
    public final void C(rq5 rq5Var) {
        f37 f37Var = (f37) this.a.get();
        if (f37Var == null) {
            return;
        }
        f37Var.e.unregister(rq5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (f37Var.d) {
        }
    }

    @Override // vq5
    public final void F(rq5 rq5Var) {
        f37 f37Var = (f37) this.a.get();
        if (f37Var == null) {
            return;
        }
        f37Var.e.register(rq5Var, new t47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (f37Var.d) {
        }
    }

    @Override // vq5
    public final PlaybackStateCompat h() {
        f37 f37Var = (f37) this.a.get();
        if (f37Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = f37Var.f;
        MediaMetadataCompat mediaMetadataCompat = f37Var.h;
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
        rq5 rq5Var = null;
        rq5 rq5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                e95.i();
                return false;
            case 2:
                e95.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof rq5)) {
                        pq5 pq5Var = new pq5();
                        pq5Var.a = readStrongBinder;
                        rq5Var = pq5Var;
                    } else {
                        rq5Var = (rq5) queryLocalInterface;
                    }
                }
                F(rq5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof rq5)) {
                        pq5 pq5Var2 = new pq5();
                        pq5Var2.a = readStrongBinder2;
                        rq5Var2 = pq5Var2;
                    } else {
                        rq5Var2 = (rq5) queryLocalInterface2;
                    }
                }
                C(rq5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                e95.i();
                return false;
            case 6:
                e95.i();
                return false;
            case 7:
                e95.i();
                return false;
            case 8:
                e95.i();
                return false;
            case 9:
                e95.i();
                return false;
            case 10:
                e95.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                e95.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                e95.i();
                return false;
            case 13:
                e95.i();
                return false;
            case 14:
                parcel.readString();
                e95.i();
                return false;
            case 15:
                parcel.readString();
                e95.i();
                return false;
            case 16:
                e95.i();
                return false;
            case 17:
                parcel.readLong();
                e95.i();
                return false;
            case 18:
                e95.i();
                return false;
            case 19:
                e95.i();
                return false;
            case 20:
                e95.i();
                return false;
            case 21:
                e95.i();
                return false;
            case 22:
                e95.i();
                return false;
            case 23:
                e95.i();
                return false;
            case 24:
                parcel.readLong();
                e95.i();
                return false;
            case 25:
                e95.i();
                return false;
            case 26:
                parcel.readString();
                e95.i();
                return false;
            case 27:
                e95.i();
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
            case ov7.S /* 30 */:
                e95.i();
                return false;
            case 31:
                e95.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                e95.i();
                return false;
            case 34:
                parcel.readString();
                e95.i();
                return false;
            case 35:
                parcel.readString();
                e95.i();
                return false;
            case 36:
                e95.i();
                return false;
            case 37:
                f37 f37Var = (f37) atomicReference.get();
                i3 = f37Var != null ? f37Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                e95.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                e95.i();
                return false;
            case 42:
                parcel.readInt();
                e95.i();
                return false;
            case 43:
                e95.i();
                return false;
            case 44:
                parcel.readInt();
                e95.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                e95.i();
                return false;
            case 47:
                f37 f37Var2 = (f37) atomicReference.get();
                i3 = f37Var2 != null ? f37Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                e95.i();
                return false;
            case 49:
                parcel.readFloat();
                e95.i();
                return false;
            case 50:
                ((f37) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case ov7.n0 /* 51 */:
                e95.i();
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
