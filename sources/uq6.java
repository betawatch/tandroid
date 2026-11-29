// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uq6 extends Binder implements em5 {
    public final WeakReference a;

    public uq6(ww6 ww6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(ww6Var);
    }

    @Override // em5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        ww6 ww6Var = (ww6) this.a.get();
        if (ww6Var != null) {
            ww6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // em5
    public final void g(int i) {
        ww6 ww6Var = (ww6) this.a.get();
        if (ww6Var != null) {
            ww6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // em5
    public final void i(int i) {
        ww6 ww6Var = (ww6) this.a.get();
        if (ww6Var != null) {
            ww6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) ese.a(parcel, Bundle.CREATOR);
                ww6 ww6Var = (ww6) this.a.get();
                if (ww6Var != null) {
                    ww6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                no5.f();
                return false;
            case 3:
                N((PlaybackStateCompat) ese.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                no5.f();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                no5.f();
                return false;
            case 6:
                no5.f();
                return false;
            case 7:
                no5.f();
                return false;
            case 8:
                no5.f();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                ww6 ww6Var2 = (ww6) this.a.get();
                if (ww6Var2 != null) {
                    ww6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                ww6 ww6Var3 = (ww6) this.a.get();
                if (ww6Var3 != null) {
                    ww6Var3.e(13, null, null);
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
