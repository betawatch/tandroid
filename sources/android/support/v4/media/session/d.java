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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d extends Binder implements xn5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(s07 s07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(s07Var);
    }

    @Override // xn5
    public final void C(tn5 tn5Var) {
        s07 s07Var = (s07) this.a.get();
        if (s07Var == null) {
            return;
        }
        s07Var.e.unregister(tn5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (s07Var.d) {
        }
    }

    @Override // xn5
    public final void F(tn5 tn5Var) {
        s07 s07Var = (s07) this.a.get();
        if (s07Var == null) {
            return;
        }
        s07Var.e.register(tn5Var, new i27("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (s07Var.d) {
        }
    }

    @Override // xn5
    public final PlaybackStateCompat h() {
        s07 s07Var = (s07) this.a.get();
        if (s07Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = s07Var.f;
        MediaMetadataCompat mediaMetadataCompat = s07Var.h;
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
        tn5 tn5Var = null;
        tn5 tn5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                c85.i();
                return false;
            case 2:
                c85.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof tn5)) {
                        rn5 rn5Var = new rn5();
                        rn5Var.a = readStrongBinder;
                        tn5Var = rn5Var;
                    } else {
                        tn5Var = (tn5) queryLocalInterface;
                    }
                }
                F(tn5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof tn5)) {
                        rn5 rn5Var2 = new rn5();
                        rn5Var2.a = readStrongBinder2;
                        tn5Var2 = rn5Var2;
                    } else {
                        tn5Var2 = (tn5) queryLocalInterface2;
                    }
                }
                C(tn5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                c85.i();
                return false;
            case 6:
                c85.i();
                return false;
            case 7:
                c85.i();
                return false;
            case 8:
                c85.i();
                return false;
            case 9:
                c85.i();
                return false;
            case 10:
                c85.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                c85.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                c85.i();
                return false;
            case 13:
                c85.i();
                return false;
            case 14:
                parcel.readString();
                c85.i();
                return false;
            case 15:
                parcel.readString();
                c85.i();
                return false;
            case 16:
                c85.i();
                return false;
            case 17:
                parcel.readLong();
                c85.i();
                return false;
            case 18:
                c85.i();
                return false;
            case 19:
                c85.i();
                return false;
            case 20:
                c85.i();
                return false;
            case 21:
                c85.i();
                return false;
            case 22:
                c85.i();
                return false;
            case 23:
                c85.i();
                return false;
            case 24:
                parcel.readLong();
                c85.i();
                return false;
            case 25:
                c85.i();
                return false;
            case 26:
                parcel.readString();
                c85.i();
                return false;
            case 27:
                c85.i();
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
            case ws7.S /* 30 */:
                c85.i();
                return false;
            case 31:
                c85.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                c85.i();
                return false;
            case 34:
                parcel.readString();
                c85.i();
                return false;
            case 35:
                parcel.readString();
                c85.i();
                return false;
            case 36:
                c85.i();
                return false;
            case 37:
                s07 s07Var = (s07) atomicReference.get();
                i3 = s07Var != null ? s07Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                c85.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                c85.i();
                return false;
            case 42:
                parcel.readInt();
                c85.i();
                return false;
            case 43:
                c85.i();
                return false;
            case 44:
                parcel.readInt();
                c85.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                c85.i();
                return false;
            case 47:
                s07 s07Var2 = (s07) atomicReference.get();
                i3 = s07Var2 != null ? s07Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                c85.i();
                return false;
            case 49:
                parcel.readFloat();
                c85.i();
                return false;
            case 50:
                ((s07) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case ws7.n0 /* 51 */:
                c85.i();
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
