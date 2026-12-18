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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k97 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ k97(byte b) {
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
        gw5 gw5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new m97(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new n97(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                sx7 sx7Var = new sx7(parcel);
                sx7Var.a = parcel.readInt();
                return sx7Var;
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
                int z2 = gkf.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        gkf.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) gkf.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                gkf.m(parcel, z2);
                return new yl8(pendingIntent);
            case 8:
                int z3 = gkf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        gkf.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) gkf.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                gkf.m(parcel, z3);
                return new zl8(pendingIntent2);
            case 9:
                return new fv8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new ev8(parcel);
            case 12:
                return new vi9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = gkf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z4);
                return new so9();
            case 15:
                int z5 = gkf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z5);
                return new to9();
            case 16:
                int z6 = gkf.z(parcel);
                while (parcel.dataPosition() < z6) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z6);
                return new fp9();
            case 17:
                int z7 = gkf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        gkf.y(parcel, readInt3);
                    } else {
                        bundle = gkf.a(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z7);
                return new up9(bundle);
            case 18:
                iu9 iu9Var = new iu9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = hu9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(gw5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof gw5)) {
                        fw5 fw5Var = new fw5();
                        fw5Var.a = readStrongBinder;
                        gw5Var = fw5Var;
                    } else {
                        gw5Var = (gw5) queryLocalInterface;
                    }
                }
                iu9Var.a = gw5Var;
                return iu9Var;
            case 19:
                int z8 = gkf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z8);
                return new l2b();
            case 20:
                return new rub(parcel);
            case 21:
                int z9 = gkf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        gkf.y(parcel, readInt4);
                    } else {
                        str3 = gkf.h(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z9);
                return new dqd(str3);
            case 22:
                int z10 = gkf.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = gkf.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = gkf.h(parcel, readInt5);
                    } else if (c != 3) {
                        gkf.y(parcel, readInt5);
                    } else {
                        i6 = gkf.u(parcel, readInt5);
                    }
                }
                gkf.m(parcel, z10);
                return new hqd(i, i6, str4);
            case 23:
                int z11 = gkf.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = gkf.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = gkf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        gkf.y(parcel, readInt6);
                    } else {
                        i7 = gkf.u(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z11);
                return new hxc(i4, i7, str5);
            case 24:
                int z12 = gkf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        gkf.y(parcel, readInt7);
                    } else {
                        arrayList2 = gkf.l(parcel, readInt7, hqd.CREATOR);
                    }
                }
                gkf.m(parcel, z12);
                return new lqd(arrayList2);
            case 25:
                int z13 = gkf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        gkf.y(parcel, readInt8);
                    } else {
                        str2 = gkf.h(parcel, readInt8);
                    }
                }
                gkf.m(parcel, z13);
                return new pqd(str2);
            case 26:
                int z14 = gkf.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        gkf.y(parcel, readInt9);
                    } else {
                        arrayList = gkf.e(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z14);
                return new uqd(arrayList);
            case 27:
                int z15 = gkf.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = gkf.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = gkf.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        gkf.y(parcel, readInt10);
                    } else {
                        bundle2 = gkf.a(parcel, readInt10);
                    }
                }
                gkf.m(parcel, z15);
                return new qb5(i3, i8, bundle2);
            case 28:
                int z16 = gkf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = gkf.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        gkf.y(parcel, readInt11);
                    } else {
                        str = gkf.h(parcel, readInt11);
                    }
                }
                gkf.m(parcel, z16);
                return new sm2(i2, str);
            default:
                int z17 = gkf.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = gkf.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        gkf.y(parcel, readInt12);
                    } else {
                        i9 = gkf.u(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z17);
                return new et7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m97[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new n97[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new sx7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new yl8[i];
            case 8:
                return new zl8[i];
            case 9:
                return new fv8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new ev8[i];
            case 12:
                return new vi9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new so9[i];
            case 15:
                return new to9[i];
            case 16:
                return new fp9[i];
            case 17:
                return new up9[i];
            case 18:
                return new iu9[i];
            case 19:
                return new l2b[i];
            case 20:
                return new rub[i];
            case 21:
                return new dqd[i];
            case 22:
                return new hqd[i];
            case 23:
                return new hxc[i];
            case 24:
                return new lqd[i];
            case 25:
                return new pqd[i];
            case 26:
                return new uqd[i];
            case 27:
                return new qb5[i];
            case 28:
                return new sm2[i];
            default:
                return new et7[i];
        }
    }
}
