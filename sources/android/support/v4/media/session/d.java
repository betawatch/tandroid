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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d extends Binder implements sv5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(c97 c97Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(c97Var);
    }

    @Override // sv5
    public final void C(ov5 ov5Var) {
        c97 c97Var = (c97) this.a.get();
        if (c97Var == null) {
            return;
        }
        c97Var.e.unregister(ov5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (c97Var.d) {
        }
    }

    @Override // sv5
    public final void F(ov5 ov5Var) {
        c97 c97Var = (c97) this.a.get();
        if (c97Var == null) {
            return;
        }
        c97Var.e.register(ov5Var, new pa7("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (c97Var.d) {
        }
    }

    @Override // sv5
    public final PlaybackStateCompat h() {
        c97 c97Var = (c97) this.a.get();
        if (c97Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = c97Var.f;
        MediaMetadataCompat mediaMetadataCompat = c97Var.h;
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
        ov5 ov5Var = null;
        ov5 ov5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                wd5.i();
                return false;
            case 2:
                wd5.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ov5)) {
                        mv5 mv5Var = new mv5();
                        mv5Var.a = readStrongBinder;
                        ov5Var = mv5Var;
                    } else {
                        ov5Var = (ov5) queryLocalInterface;
                    }
                }
                F(ov5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof ov5)) {
                        mv5 mv5Var2 = new mv5();
                        mv5Var2.a = readStrongBinder2;
                        ov5Var2 = mv5Var2;
                    } else {
                        ov5Var2 = (ov5) queryLocalInterface2;
                    }
                }
                C(ov5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                wd5.i();
                return false;
            case 6:
                wd5.i();
                return false;
            case 7:
                wd5.i();
                return false;
            case 8:
                wd5.i();
                return false;
            case 9:
                wd5.i();
                return false;
            case 10:
                wd5.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                wd5.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                wd5.i();
                return false;
            case 13:
                wd5.i();
                return false;
            case 14:
                parcel.readString();
                wd5.i();
                return false;
            case 15:
                parcel.readString();
                wd5.i();
                return false;
            case 16:
                wd5.i();
                return false;
            case 17:
                parcel.readLong();
                wd5.i();
                return false;
            case 18:
                wd5.i();
                return false;
            case 19:
                wd5.i();
                return false;
            case 20:
                wd5.i();
                return false;
            case 21:
                wd5.i();
                return false;
            case 22:
                wd5.i();
                return false;
            case 23:
                wd5.i();
                return false;
            case 24:
                parcel.readLong();
                wd5.i();
                return false;
            case 25:
                wd5.i();
                return false;
            case 26:
                parcel.readString();
                wd5.i();
                return false;
            case 27:
                wd5.i();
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
            case v18.S /* 30 */:
                wd5.i();
                return false;
            case 31:
                wd5.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                wd5.i();
                return false;
            case 34:
                parcel.readString();
                wd5.i();
                return false;
            case 35:
                parcel.readString();
                wd5.i();
                return false;
            case 36:
                wd5.i();
                return false;
            case 37:
                c97 c97Var = (c97) atomicReference.get();
                i3 = c97Var != null ? c97Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                wd5.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                wd5.i();
                return false;
            case 42:
                parcel.readInt();
                wd5.i();
                return false;
            case 43:
                wd5.i();
                return false;
            case 44:
                parcel.readInt();
                wd5.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                wd5.i();
                return false;
            case 47:
                c97 c97Var2 = (c97) atomicReference.get();
                i3 = c97Var2 != null ? c97Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                wd5.i();
                return false;
            case 49:
                parcel.readFloat();
                wd5.i();
                return false;
            case 50:
                ((c97) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case v18.n0 /* 51 */:
                wd5.i();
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
