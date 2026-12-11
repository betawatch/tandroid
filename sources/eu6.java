// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eu6 extends Binder implements wp5 {
    public final WeakReference a;

    public eu6(f07 f07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(f07Var);
    }

    @Override // wp5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // wp5
    public final void g(int i) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // wp5
    public final void i(int i) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) aye.a(parcel, Bundle.CREATOR);
                f07 f07Var = (f07) this.a.get();
                if (f07Var != null) {
                    f07Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                pb5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) aye.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                pb5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                pb5.h();
                return false;
            case 6:
                pb5.h();
                return false;
            case 7:
                pb5.h();
                return false;
            case 8:
                pb5.h();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                f07 f07Var2 = (f07) this.a.get();
                if (f07Var2 != null) {
                    f07Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                f07 f07Var3 = (f07) this.a.get();
                if (f07Var3 != null) {
                    f07Var3.e(13, null, null);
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
