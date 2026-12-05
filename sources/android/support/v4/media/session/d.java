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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d extends Binder implements ro5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(m17 m17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(m17Var);
    }

    @Override // ro5
    public final void C(no5 no5Var) {
        m17 m17Var = (m17) this.a.get();
        if (m17Var == null) {
            return;
        }
        m17Var.e.unregister(no5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (m17Var.d) {
        }
    }

    @Override // ro5
    public final void F(no5 no5Var) {
        m17 m17Var = (m17) this.a.get();
        if (m17Var == null) {
            return;
        }
        m17Var.e.register(no5Var, new a37("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (m17Var.d) {
        }
    }

    @Override // ro5
    public final PlaybackStateCompat h() {
        m17 m17Var = (m17) this.a.get();
        if (m17Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = m17Var.f;
        MediaMetadataCompat mediaMetadataCompat = m17Var.h;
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
        no5 no5Var = null;
        no5 no5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                ea5.h();
                return false;
            case 2:
                ea5.h();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof no5)) {
                        lo5 lo5Var = new lo5();
                        lo5Var.a = readStrongBinder;
                        no5Var = lo5Var;
                    } else {
                        no5Var = (no5) queryLocalInterface;
                    }
                }
                F(no5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof no5)) {
                        lo5 lo5Var2 = new lo5();
                        lo5Var2.a = readStrongBinder2;
                        no5Var2 = lo5Var2;
                    } else {
                        no5Var2 = (no5) queryLocalInterface2;
                    }
                }
                C(no5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                ea5.h();
                return false;
            case 6:
                ea5.h();
                return false;
            case 7:
                ea5.h();
                return false;
            case 8:
                ea5.h();
                return false;
            case 9:
                ea5.h();
                return false;
            case 10:
                ea5.h();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ea5.h();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                ea5.h();
                return false;
            case 13:
                ea5.h();
                return false;
            case 14:
                parcel.readString();
                ea5.h();
                return false;
            case 15:
                parcel.readString();
                ea5.h();
                return false;
            case 16:
                ea5.h();
                return false;
            case 17:
                parcel.readLong();
                ea5.h();
                return false;
            case 18:
                ea5.h();
                return false;
            case 19:
                ea5.h();
                return false;
            case 20:
                ea5.h();
                return false;
            case 21:
                ea5.h();
                return false;
            case 22:
                ea5.h();
                return false;
            case 23:
                ea5.h();
                return false;
            case 24:
                parcel.readLong();
                ea5.h();
                return false;
            case 25:
                ea5.h();
                return false;
            case 26:
                parcel.readString();
                ea5.h();
                return false;
            case 27:
                ea5.h();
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
            case rt7.S /* 30 */:
                ea5.h();
                return false;
            case 31:
                ea5.h();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                ea5.h();
                return false;
            case 34:
                parcel.readString();
                ea5.h();
                return false;
            case 35:
                parcel.readString();
                ea5.h();
                return false;
            case 36:
                ea5.h();
                return false;
            case 37:
                m17 m17Var = (m17) atomicReference.get();
                i3 = m17Var != null ? m17Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                ea5.h();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                ea5.h();
                return false;
            case 42:
                parcel.readInt();
                ea5.h();
                return false;
            case 43:
                ea5.h();
                return false;
            case 44:
                parcel.readInt();
                ea5.h();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                ea5.h();
                return false;
            case 47:
                m17 m17Var2 = (m17) atomicReference.get();
                i3 = m17Var2 != null ? m17Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                ea5.h();
                return false;
            case 49:
                parcel.readFloat();
                ea5.h();
                return false;
            case 50:
                ((m17) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case rt7.n0 /* 51 */:
                ea5.h();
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
