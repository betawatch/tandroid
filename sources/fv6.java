// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fv6 extends Binder implements wq5 {
    public final WeakReference a;

    public fv6(f17 f17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(f17Var);
    }

    @Override // wq5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        f17 f17Var = (f17) this.a.get();
        if (f17Var != null) {
            f17Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // wq5
    public final void g(int i) {
        f17 f17Var = (f17) this.a.get();
        if (f17Var != null) {
            f17Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // wq5
    public final void i(int i) {
        f17 f17Var = (f17) this.a.get();
        if (f17Var != null) {
            f17Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) m0f.a(parcel, Bundle.CREATOR);
                f17 f17Var = (f17) this.a.get();
                if (f17Var != null) {
                    f17Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                j95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) m0f.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                j95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                j95.i();
                return false;
            case 6:
                j95.i();
                return false;
            case 7:
                j95.i();
                return false;
            case 8:
                j95.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                f17 f17Var2 = (f17) this.a.get();
                if (f17Var2 != null) {
                    f17Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                f17 f17Var3 = (f17) this.a.get();
                if (f17Var3 != null) {
                    f17Var3.e(13, null, null);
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
