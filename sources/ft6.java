// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ft6 extends Binder implements no5 {
    public final WeakReference a;

    public ft6(gz6 gz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(gz6Var);
    }

    @Override // no5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // no5
    public final void g(int i) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // no5
    public final void i(int i) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) exe.a(parcel, Bundle.CREATOR);
                gz6 gz6Var = (gz6) this.a.get();
                if (gz6Var != null) {
                    gz6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                ea5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) exe.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                ea5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ea5.h();
                return false;
            case 6:
                ea5.h();
                return false;
            case 7:
                ea5.h();
                return false;
            case 8:
                ea5.h();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                gz6 gz6Var2 = (gz6) this.a.get();
                if (gz6Var2 != null) {
                    gz6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                gz6 gz6Var3 = (gz6) this.a.get();
                if (gz6Var3 != null) {
                    gz6Var3.e(13, null, null);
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
