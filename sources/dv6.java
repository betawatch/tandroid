// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dv6 extends Binder implements uq5 {
    public final WeakReference a;

    public dv6(d17 d17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(d17Var);
    }

    @Override // uq5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // uq5
    public final void g(int i) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // uq5
    public final void i(int i) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) k0f.a(parcel, Bundle.CREATOR);
                d17 d17Var = (d17) this.a.get();
                if (d17Var != null) {
                    d17Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                h95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) k0f.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                h95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                h95.i();
                return false;
            case 6:
                h95.i();
                return false;
            case 7:
                h95.i();
                return false;
            case 8:
                h95.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                d17 d17Var2 = (d17) this.a.get();
                if (d17Var2 != null) {
                    d17Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                d17 d17Var3 = (d17) this.a.get();
                if (d17Var3 != null) {
                    d17Var3.e(13, null, null);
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
