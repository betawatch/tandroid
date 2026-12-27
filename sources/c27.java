// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c27 extends Binder implements mw5 {
    public final WeakReference a;

    public c27(b87 b87Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(b87Var);
    }

    @Override // mw5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // mw5
    public final void g(int i) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // mw5
    public final void i(int i) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) xwg.a(parcel, Bundle.CREATOR);
                b87 b87Var = (b87) this.a.get();
                if (b87Var != null) {
                    b87Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                ye5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) xwg.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                ye5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ye5.i();
                return false;
            case 6:
                ye5.i();
                return false;
            case 7:
                ye5.i();
                return false;
            case 8:
                ye5.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                b87 b87Var2 = (b87) this.a.get();
                if (b87Var2 != null) {
                    b87Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                b87 b87Var3 = (b87) this.a.get();
                if (b87Var3 != null) {
                    b87Var3.e(13, null, null);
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
