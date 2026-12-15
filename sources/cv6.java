// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cv6 extends Binder implements tq5 {
    public final WeakReference a;

    public cv6(c17 c17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(c17Var);
    }

    @Override // tq5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // tq5
    public final void g(int i) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // tq5
    public final void i(int i) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) i0f.a(parcel, Bundle.CREATOR);
                c17 c17Var = (c17) this.a.get();
                if (c17Var != null) {
                    c17Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                g95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) i0f.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                g95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                g95.i();
                return false;
            case 6:
                g95.i();
                return false;
            case 7:
                g95.i();
                return false;
            case 8:
                g95.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                c17 c17Var2 = (c17) this.a.get();
                if (c17Var2 != null) {
                    c17Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                c17 c17Var3 = (c17) this.a.get();
                if (c17Var3 != null) {
                    c17Var3.e(13, null, null);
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
