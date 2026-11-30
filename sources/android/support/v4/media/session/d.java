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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d extends Binder implements nl5 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(iy6 iy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(iy6Var);
    }

    @Override // nl5
    public final void C(jl5 jl5Var) {
        iy6 iy6Var = (iy6) this.a.get();
        if (iy6Var == null) {
            return;
        }
        iy6Var.e.unregister(jl5Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (iy6Var.d) {
        }
    }

    @Override // nl5
    public final void F(jl5 jl5Var) {
        iy6 iy6Var = (iy6) this.a.get();
        if (iy6Var == null) {
            return;
        }
        iy6Var.e.register(jl5Var, new wz6("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (iy6Var.d) {
        }
    }

    @Override // nl5
    public final PlaybackStateCompat h() {
        iy6 iy6Var = (iy6) this.a.get();
        if (iy6Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = iy6Var.f;
        MediaMetadataCompat mediaMetadataCompat = iy6Var.h;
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
        jl5 jl5Var = null;
        jl5 jl5Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                kr5.f();
                return false;
            case 2:
                kr5.f();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof jl5)) {
                        hl5 hl5Var = new hl5();
                        hl5Var.a = readStrongBinder;
                        jl5Var = hl5Var;
                    } else {
                        jl5Var = (jl5) queryLocalInterface;
                    }
                }
                F(jl5Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof jl5)) {
                        hl5 hl5Var2 = new hl5();
                        hl5Var2.a = readStrongBinder2;
                        jl5Var2 = hl5Var2;
                    } else {
                        jl5Var2 = (jl5) queryLocalInterface2;
                    }
                }
                C(jl5Var2);
                parcel2.writeNoException();
                return true;
            case 5:
                kr5.f();
                return false;
            case 6:
                kr5.f();
                return false;
            case 7:
                kr5.f();
                return false;
            case 8:
                kr5.f();
                return false;
            case 9:
                kr5.f();
                return false;
            case 10:
                kr5.f();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                kr5.f();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                kr5.f();
                return false;
            case 13:
                kr5.f();
                return false;
            case 14:
                parcel.readString();
                kr5.f();
                return false;
            case 15:
                parcel.readString();
                kr5.f();
                return false;
            case 16:
                kr5.f();
                return false;
            case 17:
                parcel.readLong();
                kr5.f();
                return false;
            case 18:
                kr5.f();
                return false;
            case 19:
                kr5.f();
                return false;
            case 20:
                kr5.f();
                return false;
            case 21:
                kr5.f();
                return false;
            case 22:
                kr5.f();
                return false;
            case 23:
                kr5.f();
                return false;
            case 24:
                parcel.readLong();
                kr5.f();
                return false;
            case 25:
                kr5.f();
                return false;
            case 26:
                parcel.readString();
                kr5.f();
                return false;
            case 27:
                kr5.f();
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
            case ep7.S /* 30 */:
                kr5.f();
                return false;
            case 31:
                kr5.f();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 33:
                kr5.f();
                return false;
            case 34:
                parcel.readString();
                kr5.f();
                return false;
            case 35:
                parcel.readString();
                kr5.f();
                return false;
            case 36:
                kr5.f();
                return false;
            case 37:
                iy6 iy6Var = (iy6) atomicReference.get();
                i3 = iy6Var != null ? iy6Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 38:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 39:
                parcel.readInt();
                kr5.f();
                return false;
            case 40:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case 41:
                kr5.f();
                return false;
            case 42:
                parcel.readInt();
                kr5.f();
                return false;
            case 43:
                kr5.f();
                return false;
            case 44:
                parcel.readInt();
                kr5.f();
                return false;
            case 45:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 46:
                parcel.readInt();
                kr5.f();
                return false;
            case 47:
                iy6 iy6Var2 = (iy6) atomicReference.get();
                i3 = iy6Var2 != null ? iy6Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                kr5.f();
                return false;
            case 49:
                parcel.readFloat();
                kr5.f();
                return false;
            case 50:
                ((iy6) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case ep7.n0 /* 51 */:
                kr5.f();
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
