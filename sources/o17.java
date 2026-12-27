// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o17 extends Binder implements kw5 {
    public final WeakReference a;

    public o17(n77 n77Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(n77Var);
    }

    @Override // kw5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        n77 n77Var = (n77) this.a.get();
        if (n77Var != null) {
            n77Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // kw5
    public final void g(int i) {
        n77 n77Var = (n77) this.a.get();
        if (n77Var != null) {
            n77Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // kw5
    public final void i(int i) {
        n77 n77Var = (n77) this.a.get();
        if (n77Var != null) {
            n77Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) lvg.a(parcel, Bundle.CREATOR);
                n77 n77Var = (n77) this.a.get();
                if (n77Var != null) {
                    n77Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                we5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) lvg.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                we5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                we5.i();
                return false;
            case 6:
                we5.i();
                return false;
            case 7:
                we5.i();
                return false;
            case 8:
                we5.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                n77 n77Var2 = (n77) this.a.get();
                if (n77Var2 != null) {
                    n77Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                n77 n77Var3 = (n77) this.a.get();
                if (n77Var3 != null) {
                    n77Var3.e(13, null, null);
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
