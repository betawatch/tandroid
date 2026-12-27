// default package

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oa7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oa7(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        ex5 ex5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new qa7(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new ra7(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                az7 az7Var = new az7(parcel);
                az7Var.a = parcel.readInt();
                return az7Var;
            case 5:
                return new ParcelImpl(parcel);
            case 6:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 7:
                int z2 = e6h.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        e6h.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) e6h.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                e6h.m(parcel, z2);
                return new gn8(pendingIntent);
            case 8:
                int z3 = e6h.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        e6h.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) e6h.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                e6h.m(parcel, z3);
                return new hn8(pendingIntent2);
            case 9:
                return new nw8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new mw8(parcel);
            case 12:
                return new kk9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = e6h.z(parcel);
                while (parcel.dataPosition() < z4) {
                    e6h.y(parcel, parcel.readInt());
                }
                e6h.m(parcel, z4);
                return new fq9();
            case 15:
                int z5 = e6h.z(parcel);
                while (parcel.dataPosition() < z5) {
                    e6h.y(parcel, parcel.readInt());
                }
                e6h.m(parcel, z5);
                return new gq9();
            case 16:
                int z6 = e6h.z(parcel);
                while (parcel.dataPosition() < z6) {
                    e6h.y(parcel, parcel.readInt());
                }
                e6h.m(parcel, z6);
                return new rq9();
            case 17:
                int z7 = e6h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        e6h.y(parcel, readInt3);
                    } else {
                        bundle = e6h.a(parcel, readInt3);
                    }
                }
                e6h.m(parcel, z7);
                return new gr9(bundle);
            case 18:
                uv9 uv9Var = new uv9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = tv9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(ex5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ex5)) {
                        dx5 dx5Var = new dx5();
                        dx5Var.a = readStrongBinder;
                        ex5Var = dx5Var;
                    } else {
                        ex5Var = (ex5) queryLocalInterface;
                    }
                }
                uv9Var.a = ex5Var;
                return uv9Var;
            case 19:
                int z8 = e6h.z(parcel);
                while (parcel.dataPosition() < z8) {
                    e6h.y(parcel, parcel.readInt());
                }
                e6h.m(parcel, z8);
                return new r3b();
            case 20:
                return new lwb(parcel);
            case 21:
                int z9 = e6h.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        e6h.y(parcel, readInt4);
                    } else {
                        str3 = e6h.h(parcel, readInt4);
                    }
                }
                e6h.m(parcel, z9);
                return new xbf(str3);
            case 22:
                int z10 = e6h.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = e6h.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = e6h.h(parcel, readInt5);
                    } else if (c != 3) {
                        e6h.y(parcel, readInt5);
                    } else {
                        i6 = e6h.u(parcel, readInt5);
                    }
                }
                e6h.m(parcel, z10);
                return new bcf(i, i6, str4);
            case 23:
                int z11 = e6h.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = e6h.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = e6h.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        e6h.y(parcel, readInt6);
                    } else {
                        i7 = e6h.u(parcel, readInt6);
                    }
                }
                e6h.m(parcel, z11);
                return new zie(i4, i7, str5);
            case 24:
                int z12 = e6h.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        e6h.y(parcel, readInt7);
                    } else {
                        arrayList2 = e6h.l(parcel, readInt7, bcf.CREATOR);
                    }
                }
                e6h.m(parcel, z12);
                return new fcf(arrayList2);
            case 25:
                int z13 = e6h.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        e6h.y(parcel, readInt8);
                    } else {
                        str2 = e6h.h(parcel, readInt8);
                    }
                }
                e6h.m(parcel, z13);
                return new jcf(str2);
            case 26:
                int z14 = e6h.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        e6h.y(parcel, readInt9);
                    } else {
                        arrayList = e6h.e(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z14);
                return new ocf(arrayList);
            case 27:
                int z15 = e6h.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = e6h.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = e6h.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        e6h.y(parcel, readInt10);
                    } else {
                        bundle2 = e6h.a(parcel, readInt10);
                    }
                }
                e6h.m(parcel, z15);
                return new tc5(i3, i8, bundle2);
            case 28:
                int z16 = e6h.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = e6h.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        e6h.y(parcel, readInt11);
                    } else {
                        str = e6h.h(parcel, readInt11);
                    }
                }
                e6h.m(parcel, z16);
                return new nn2(i2, str);
            default:
                int z17 = e6h.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = e6h.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        e6h.y(parcel, readInt12);
                    } else {
                        i9 = e6h.u(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z17);
                return new mu7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qa7[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new ra7[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new az7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new gn8[i];
            case 8:
                return new hn8[i];
            case 9:
                return new nw8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new mw8[i];
            case 12:
                return new kk9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new fq9[i];
            case 15:
                return new gq9[i];
            case 16:
                return new rq9[i];
            case 17:
                return new gr9[i];
            case 18:
                return new uv9[i];
            case 19:
                return new r3b[i];
            case 20:
                return new lwb[i];
            case 21:
                return new xbf[i];
            case 22:
                return new bcf[i];
            case 23:
                return new zie[i];
            case 24:
                return new fcf[i];
            case 25:
                return new jcf[i];
            case 26:
                return new ocf[i];
            case 27:
                return new tc5[i];
            case 28:
                return new nn2[i];
            default:
                return new mu7[i];
        }
    }
}
