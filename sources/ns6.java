// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ns6 extends Binder implements tn5 {
    public final WeakReference a;

    public ns6(ny6 ny6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(ny6Var);
    }

    @Override // tn5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        ny6 ny6Var = (ny6) this.a.get();
        if (ny6Var != null) {
            ny6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // tn5
    public final void g(int i) {
        ny6 ny6Var = (ny6) this.a.get();
        if (ny6Var != null) {
            ny6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // tn5
    public final void i(int i) {
        ny6 ny6Var = (ny6) this.a.get();
        if (ny6Var != null) {
            ny6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) lzh.a(parcel, Bundle.CREATOR);
                ny6 ny6Var = (ny6) this.a.get();
                if (ny6Var != null) {
                    ny6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                c85.i();
                return false;
            case 3:
                N((PlaybackStateCompat) lzh.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                c85.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                c85.i();
                return false;
            case 6:
                c85.i();
                return false;
            case 7:
                c85.i();
                return false;
            case 8:
                c85.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                ny6 ny6Var2 = (ny6) this.a.get();
                if (ny6Var2 != null) {
                    ny6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                ny6 ny6Var3 = (ny6) this.a.get();
                if (ny6Var3 != null) {
                    ny6Var3.e(13, null, null);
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
