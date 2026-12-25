// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v17 extends Binder implements rw5 {
    public final WeakReference a;

    public v17(t77 t77Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(t77Var);
    }

    @Override // rw5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // rw5
    public final void g(int i) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // rw5
    public final void i(int i) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) icf.a(parcel, Bundle.CREATOR);
                t77 t77Var = (t77) this.a.get();
                if (t77Var != null) {
                    t77Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                bf5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) icf.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                bf5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                bf5.i();
                return false;
            case 6:
                bf5.i();
                return false;
            case 7:
                bf5.i();
                return false;
            case 8:
                bf5.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                t77 t77Var2 = (t77) this.a.get();
                if (t77Var2 != null) {
                    t77Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                t77 t77Var3 = (t77) this.a.get();
                if (t77Var3 != null) {
                    t77Var3.e(13, null, null);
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
