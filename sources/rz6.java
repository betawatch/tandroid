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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rz6 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rz6(byte b) {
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
        fn5 fn5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new tz6(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new uz6(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                ln7 ln7Var = new ln7(parcel);
                ln7Var.a = parcel.readInt();
                return ln7Var;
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
                int z2 = t2f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        t2f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) t2f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                t2f.m(parcel, z2);
                return new u98(pendingIntent);
            case 8:
                int z3 = t2f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        t2f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) t2f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                t2f.m(parcel, z3);
                return new v98(pendingIntent2);
            case 9:
                return new cj8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new bj8(parcel);
            case 12:
                return new i69(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = t2f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z4);
                return new kc9();
            case 15:
                int z5 = t2f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z5);
                return new lc9();
            case 16:
                int z6 = t2f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z6);
                return new wc9();
            case 17:
                int z7 = t2f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        t2f.y(parcel, readInt3);
                    } else {
                        bundle = t2f.a(parcel, readInt3);
                    }
                }
                t2f.m(parcel, z7);
                return new ld9(bundle);
            case 18:
                di9 di9Var = new di9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = ci9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(fn5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof fn5)) {
                        en5 en5Var = new en5();
                        en5Var.a = readStrongBinder;
                        fn5Var = en5Var;
                    } else {
                        fn5Var = (fn5) queryLocalInterface;
                    }
                }
                di9Var.a = fn5Var;
                return di9Var;
            case 19:
                int z8 = t2f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z8);
                return new woa();
            case 20:
                return new qgb(parcel);
            case 21:
                int z9 = t2f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        t2f.y(parcel, readInt4);
                    } else {
                        str3 = t2f.h(parcel, readInt4);
                    }
                }
                t2f.m(parcel, z9);
                return new d9d(str3);
            case 22:
                int z10 = t2f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = t2f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = t2f.h(parcel, readInt5);
                    } else if (c != 3) {
                        t2f.y(parcel, readInt5);
                    } else {
                        i6 = t2f.u(parcel, readInt5);
                    }
                }
                t2f.m(parcel, z10);
                return new h9d(i, i6, str4);
            case 23:
                int z11 = t2f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = t2f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = t2f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        t2f.y(parcel, readInt6);
                    } else {
                        i7 = t2f.u(parcel, readInt6);
                    }
                }
                t2f.m(parcel, z11);
                return new uhc(i4, i7, str5);
            case 24:
                int z12 = t2f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        t2f.y(parcel, readInt7);
                    } else {
                        arrayList2 = t2f.l(parcel, readInt7, h9d.CREATOR);
                    }
                }
                t2f.m(parcel, z12);
                return new l9d(arrayList2);
            case 25:
                int z13 = t2f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        t2f.y(parcel, readInt8);
                    } else {
                        str2 = t2f.h(parcel, readInt8);
                    }
                }
                t2f.m(parcel, z13);
                return new p9d(str2);
            case 26:
                int z14 = t2f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        t2f.y(parcel, readInt9);
                    } else {
                        arrayList = t2f.e(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z14);
                return new u9d(arrayList);
            case 27:
                int z15 = t2f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = t2f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = t2f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        t2f.y(parcel, readInt10);
                    } else {
                        bundle2 = t2f.a(parcel, readInt10);
                    }
                }
                t2f.m(parcel, z15);
                return new w25(i3, i8, bundle2);
            case 28:
                int z16 = t2f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = t2f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        t2f.y(parcel, readInt11);
                    } else {
                        str = t2f.h(parcel, readInt11);
                    }
                }
                t2f.m(parcel, z16);
                return new oj2(i2, str);
            default:
                int z17 = t2f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = t2f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        t2f.y(parcel, readInt12);
                    } else {
                        i9 = t2f.u(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z17);
                return new gj7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tz6[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new uz6[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new ln7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new u98[i];
            case 8:
                return new v98[i];
            case 9:
                return new cj8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new bj8[i];
            case 12:
                return new i69[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new kc9[i];
            case 15:
                return new lc9[i];
            case 16:
                return new wc9[i];
            case 17:
                return new ld9[i];
            case 18:
                return new di9[i];
            case 19:
                return new woa[i];
            case 20:
                return new qgb[i];
            case 21:
                return new d9d[i];
            case 22:
                return new h9d[i];
            case 23:
                return new uhc[i];
            case 24:
                return new l9d[i];
            case 25:
                return new p9d[i];
            case 26:
                return new u9d[i];
            case 27:
                return new w25[i];
            case 28:
                return new oj2[i];
            default:
                return new gj7[i];
        }
    }
}
