// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class as6 extends Binder implements kn5 {
    public final WeakReference a;

    public as6(by6 by6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(by6Var);
    }

    @Override // kn5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        by6 by6Var = (by6) this.a.get();
        if (by6Var != null) {
            by6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // kn5
    public final void g(int i) {
        by6 by6Var = (by6) this.a.get();
        if (by6Var != null) {
            by6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // kn5
    public final void i(int i) {
        by6 by6Var = (by6) this.a.get();
        if (by6Var != null) {
            by6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) que.a(parcel, Bundle.CREATOR);
                by6 by6Var = (by6) this.a.get();
                if (by6Var != null) {
                    by6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                a95.g();
                return false;
            case 3:
                N((PlaybackStateCompat) que.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                a95.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                a95.g();
                return false;
            case 6:
                a95.g();
                return false;
            case 7:
                a95.g();
                return false;
            case 8:
                a95.g();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                by6 by6Var2 = (by6) this.a.get();
                if (by6Var2 != null) {
                    by6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                by6 by6Var3 = (by6) this.a.get();
                if (by6Var3 != null) {
                    by6Var3.e(13, null, null);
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
