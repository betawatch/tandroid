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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d extends Binder implements xq5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(i37 i37Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(i37Var);
    }

    @Override // xq5
    public final void C(tq5 tq5Var) {
        i37 i37Var = (i37) this.a.get();
        if (i37Var == null) {
            return;
        }
        i37Var.e.unregister(tq5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (i37Var.d) {
        }
    }

    @Override // xq5
    public final void F(tq5 tq5Var) {
        i37 i37Var = (i37) this.a.get();
        if (i37Var == null) {
            return;
        }
        i37Var.e.register(tq5Var, new w47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (i37Var.d) {
        }
    }

    @Override // xq5
    public final PlaybackStateCompat h() {
        i37 i37Var = (i37) this.a.get();
        if (i37Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = i37Var.f;
        MediaMetadataCompat mediaMetadataCompat = i37Var.h;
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
        tq5 tq5Var = null;
        tq5 tq5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                g95.i();
                return false;
            case 2:
                g95.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof tq5)) {
                        rq5 rq5Var = new rq5();
                        rq5Var.a = readStrongBinder;
                        tq5Var = rq5Var;
                    } else {
                        tq5Var = (tq5) queryLocalInterface;
                    }
                }
                F(tq5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof tq5)) {
                        rq5 rq5Var2 = new rq5();
                        rq5Var2.a = readStrongBinder2;
                        tq5Var2 = rq5Var2;
                    } else {
                        tq5Var2 = (tq5) queryLocalInterface2;
                    }
                }
                C(tq5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                g95.i();
                return false;
            case 6:
                g95.i();
                return false;
            case 7:
                g95.i();
                return false;
            case 8:
                g95.i();
                return false;
            case 9:
                g95.i();
                return false;
            case 10:
                g95.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                g95.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                g95.i();
                return false;
            case 13:
                g95.i();
                return false;
            case 14:
                parcel.readString();
                g95.i();
                return false;
            case 15:
                parcel.readString();
                g95.i();
                return false;
            case 16:
                g95.i();
                return false;
            case 17:
                parcel.readLong();
                g95.i();
                return false;
            case 18:
                g95.i();
                return false;
            case 19:
                g95.i();
                return false;
            case 20:
                g95.i();
                return false;
            case 21:
                g95.i();
                return false;
            case 22:
                g95.i();
                return false;
            case 23:
                g95.i();
                return false;
            case 24:
                parcel.readLong();
                g95.i();
                return false;
            case 25:
                g95.i();
                return false;
            case 26:
                parcel.readString();
                g95.i();
                return false;
            case 27:
                g95.i();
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
            case rv7.S /* 30 */:
                g95.i();
                return false;
            case 31:
                g95.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                g95.i();
                return false;
            case 34:
                parcel.readString();
                g95.i();
                return false;
            case 35:
                parcel.readString();
                g95.i();
                return false;
            case 36:
                g95.i();
                return false;
            case 37:
                i37 i37Var = (i37) atomicReference.get();
                i3 = i37Var != null ? i37Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                g95.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                g95.i();
                return false;
            case 42:
                parcel.readInt();
                g95.i();
                return false;
            case 43:
                g95.i();
                return false;
            case 44:
                parcel.readInt();
                g95.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                g95.i();
                return false;
            case 47:
                i37 i37Var2 = (i37) atomicReference.get();
                i3 = i37Var2 != null ? i37Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                g95.i();
                return false;
            case 49:
                parcel.readFloat();
                g95.i();
                return false;
            case 50:
                ((i37) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case rv7.n0 /* 51 */:
                g95.i();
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
