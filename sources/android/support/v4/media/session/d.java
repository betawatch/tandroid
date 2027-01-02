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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d extends Binder implements zl5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(ly6 ly6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(ly6Var);
    }

    @Override // zl5
    public final void C(vl5 vl5Var) {
        ly6 ly6Var = (ly6) this.a.get();
        if (ly6Var == null) {
            return;
        }
        ly6Var.e.unregister(vl5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (ly6Var.d) {
        }
    }

    @Override // zl5
    public final void F(vl5 vl5Var) {
        ly6 ly6Var = (ly6) this.a.get();
        if (ly6Var == null) {
            return;
        }
        ly6Var.e.register(vl5Var, new a07("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (ly6Var.d) {
        }
    }

    @Override // zl5
    public final PlaybackStateCompat h() {
        ly6 ly6Var = (ly6) this.a.get();
        if (ly6Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = ly6Var.f;
        MediaMetadataCompat mediaMetadataCompat = ly6Var.h;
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
        vl5 vl5Var = null;
        vl5 vl5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                g65.i();
                return false;
            case 2:
                g65.i();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof vl5)) {
                        tl5 tl5Var = new tl5();
                        tl5Var.a = readStrongBinder;
                        vl5Var = tl5Var;
                    } else {
                        vl5Var = (vl5) queryLocalInterface;
                    }
                }
                F(vl5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof vl5)) {
                        tl5 tl5Var2 = new tl5();
                        tl5Var2.a = readStrongBinder2;
                        vl5Var2 = tl5Var2;
                    } else {
                        vl5Var2 = (vl5) queryLocalInterface2;
                    }
                }
                C(vl5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                g65.i();
                return false;
            case 6:
                g65.i();
                return false;
            case 7:
                g65.i();
                return false;
            case 8:
                g65.i();
                return false;
            case 9:
                g65.i();
                return false;
            case 10:
                g65.i();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                g65.i();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                g65.i();
                return false;
            case 13:
                g65.i();
                return false;
            case 14:
                parcel.readString();
                g65.i();
                return false;
            case 15:
                parcel.readString();
                g65.i();
                return false;
            case 16:
                g65.i();
                return false;
            case 17:
                parcel.readLong();
                g65.i();
                return false;
            case 18:
                g65.i();
                return false;
            case 19:
                g65.i();
                return false;
            case 20:
                g65.i();
                return false;
            case 21:
                g65.i();
                return false;
            case 22:
                g65.i();
                return false;
            case 23:
                g65.i();
                return false;
            case 24:
                parcel.readLong();
                g65.i();
                return false;
            case 25:
                g65.i();
                return false;
            case 26:
                parcel.readString();
                g65.i();
                return false;
            case 27:
                g65.i();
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
            case jq7.S /* 30 */:
                g65.i();
                return false;
            case 31:
                g65.i();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                g65.i();
                return false;
            case 34:
                parcel.readString();
                g65.i();
                return false;
            case 35:
                parcel.readString();
                g65.i();
                return false;
            case 36:
                g65.i();
                return false;
            case 37:
                ly6 ly6Var = (ly6) atomicReference.get();
                i3 = ly6Var != null ? ly6Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                g65.i();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                g65.i();
                return false;
            case 42:
                parcel.readInt();
                g65.i();
                return false;
            case 43:
                g65.i();
                return false;
            case 44:
                parcel.readInt();
                g65.i();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                g65.i();
                return false;
            case 47:
                ly6 ly6Var2 = (ly6) atomicReference.get();
                i3 = ly6Var2 != null ? ly6Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                g65.i();
                return false;
            case 49:
                parcel.readFloat();
                g65.i();
                return false;
            case 50:
                ((ly6) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case jq7.n0 /* 51 */:
                g65.i();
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
