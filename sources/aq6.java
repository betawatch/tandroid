// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aq6 extends Binder implements jl5 {
    public final WeakReference a;

    public aq6(cw6 cw6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(cw6Var);
    }

    @Override // jl5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        cw6 cw6Var = (cw6) this.a.get();
        if (cw6Var != null) {
            cw6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // jl5
    public final void g(int i) {
        cw6 cw6Var = (cw6) this.a.get();
        if (cw6Var != null) {
            cw6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // jl5
    public final void i(int i) {
        cw6 cw6Var = (cw6) this.a.get();
        if (cw6Var != null) {
            cw6Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) ore.a(parcel, Bundle.CREATOR);
                cw6 cw6Var = (cw6) this.a.get();
                if (cw6Var != null) {
                    cw6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                kr5.f();
                return false;
            case 3:
                N((PlaybackStateCompat) ore.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                kr5.f();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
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
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                cw6 cw6Var2 = (cw6) this.a.get();
                if (cw6Var2 != null) {
                    cw6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                cw6 cw6Var3 = (cw6) this.a.get();
                if (cw6Var3 != null) {
                    cw6Var3.e(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
