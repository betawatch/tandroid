// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lt6 extends Binder implements to5 {
    public final WeakReference a;

    public lt6(mz6 mz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(mz6Var);
    }

    @Override // to5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        mz6 mz6Var = (mz6) this.a.get();
        if (mz6Var != null) {
            mz6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // to5
    public final void g(int i) {
        mz6 mz6Var = (mz6) this.a.get();
        if (mz6Var != null) {
            mz6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // to5
    public final void i(int i) {
        mz6 mz6Var = (mz6) this.a.get();
        if (mz6Var != null) {
            mz6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) ixe.a(parcel, Bundle.CREATOR);
                mz6 mz6Var = (mz6) this.a.get();
                if (mz6Var != null) {
                    mz6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                ka5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) ixe.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                ka5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ka5.h();
                return false;
            case 6:
                ka5.h();
                return false;
            case 7:
                ka5.h();
                return false;
            case 8:
                ka5.h();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                mz6 mz6Var2 = (mz6) this.a.get();
                if (mz6Var2 != null) {
                    mz6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                mz6 mz6Var3 = (mz6) this.a.get();
                if (mz6Var3 != null) {
                    mz6Var3.e(13, null, null);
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
