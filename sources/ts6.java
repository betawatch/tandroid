// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ts6 extends Binder implements eo5 {
    public final WeakReference a;

    public ts6(uy6 uy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(uy6Var);
    }

    @Override // eo5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // eo5
    public final void g(int i) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // eo5
    public final void i(int i) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) nve.a(parcel, Bundle.CREATOR);
                uy6 uy6Var = (uy6) this.a.get();
                if (uy6Var != null) {
                    uy6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                u95.g();
                return false;
            case 3:
                N((PlaybackStateCompat) nve.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                u95.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                u95.g();
                return false;
            case 6:
                u95.g();
                return false;
            case 7:
                u95.g();
                return false;
            case 8:
                u95.g();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                uy6 uy6Var2 = (uy6) this.a.get();
                if (uy6Var2 != null) {
                    uy6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                uy6 uy6Var3 = (uy6) this.a.get();
                if (uy6Var3 != null) {
                    uy6Var3.e(13, null, null);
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
