// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dr6 extends Binder implements nm5 {
    public final WeakReference a;

    public dr6(ex6 ex6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(ex6Var);
    }

    @Override // nm5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // nm5
    public final void g(int i) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // nm5
    public final void i(int i) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) mte.a(parcel, Bundle.CREATOR);
                ex6 ex6Var = (ex6) this.a.get();
                if (ex6Var != null) {
                    ex6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                d85.g();
                return false;
            case 3:
                N((PlaybackStateCompat) mte.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                d85.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                d85.g();
                return false;
            case 6:
                d85.g();
                return false;
            case 7:
                d85.g();
                return false;
            case 8:
                d85.g();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                ex6 ex6Var2 = (ex6) this.a.get();
                if (ex6Var2 != null) {
                    ex6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                ex6 ex6Var3 = (ex6) this.a.get();
                if (ex6Var3 != null) {
                    ex6Var3.e(13, null, null);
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
