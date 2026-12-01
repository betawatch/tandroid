// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bs6 extends Binder implements ln5 {
    public final WeakReference a;

    public bs6(cy6 cy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(cy6Var);
    }

    @Override // ln5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        cy6 cy6Var = (cy6) this.a.get();
        if (cy6Var != null) {
            cy6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // ln5
    public final void g(int i) {
        cy6 cy6Var = (cy6) this.a.get();
        if (cy6Var != null) {
            cy6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // ln5
    public final void i(int i) {
        cy6 cy6Var = (cy6) this.a.get();
        if (cy6Var != null) {
            cy6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) pue.a(parcel, Bundle.CREATOR);
                cy6 cy6Var = (cy6) this.a.get();
                if (cy6Var != null) {
                    cy6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                b95.g();
                return false;
            case 3:
                N((PlaybackStateCompat) pue.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                b95.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                b95.g();
                return false;
            case 6:
                b95.g();
                return false;
            case 7:
                b95.g();
                return false;
            case 8:
                b95.g();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                cy6 cy6Var2 = (cy6) this.a.get();
                if (cy6Var2 != null) {
                    cy6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                cy6 cy6Var3 = (cy6) this.a.get();
                if (cy6Var3 != null) {
                    cy6Var3.e(13, null, null);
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
