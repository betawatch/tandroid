// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gw6 extends Binder implements hr5 {
    public final WeakReference a;

    public gw6(i27 i27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(i27Var);
    }

    @Override // hr5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // hr5
    public final void g(int i) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // hr5
    public final void i(int i) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) i3f.a(parcel, Bundle.CREATOR);
                i27 i27Var = (i27) this.a.get();
                if (i27Var != null) {
                    i27Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                ad5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) i3f.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                ad5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ad5.h();
                return false;
            case 6:
                ad5.h();
                return false;
            case 7:
                ad5.h();
                return false;
            case 8:
                ad5.h();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                i27 i27Var2 = (i27) this.a.get();
                if (i27Var2 != null) {
                    i27Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                i27 i27Var3 = (i27) this.a.get();
                if (i27Var3 != null) {
                    i27Var3.e(13, null, null);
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
