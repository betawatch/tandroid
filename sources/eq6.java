// default package

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eq6 extends Binder implements vl5 {
    public final WeakReference a;

    public eq6(fw6 fw6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(fw6Var);
    }

    @Override // vl5
    public final void N(PlaybackStateCompat playbackStateCompat) {
        fw6 fw6Var = (fw6) this.a.get();
        if (fw6Var != null) {
            fw6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // vl5
    public final void g(int i) {
        fw6 fw6Var = (fw6) this.a.get();
        if (fw6Var != null) {
            fw6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // vl5
    public final void i(int i) {
        fw6 fw6Var = (fw6) this.a.get();
        if (fw6Var != null) {
            fw6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) e0i.a(parcel, Bundle.CREATOR);
                fw6 fw6Var = (fw6) this.a.get();
                if (fw6Var != null) {
                    fw6Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                g65.i();
                return false;
            case 3:
                N((PlaybackStateCompat) e0i.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                g65.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                g65.i();
                return false;
            case 6:
                g65.i();
                return false;
            case 7:
                g65.i();
                return false;
            case 8:
                g65.i();
                return false;
            case 9:
                g(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                fw6 fw6Var2 = (fw6) this.a.get();
                if (fw6Var2 != null) {
                    fw6Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                i(parcel.readInt());
                return true;
            case 13:
                fw6 fw6Var3 = (fw6) this.a.get();
                if (fw6Var3 != null) {
                    fw6Var3.e(13, null, null);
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
