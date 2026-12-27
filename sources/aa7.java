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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aa7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ aa7(byte b) {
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
        cx5 cx5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new ca7(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new da7(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                my7 my7Var = new my7(parcel);
                my7Var.a = parcel.readInt();
                return my7Var;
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
                int z2 = r4h.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        r4h.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                r4h.m(parcel, z2);
                return new gm8(pendingIntent);
            case 8:
                int z3 = r4h.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        r4h.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) r4h.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                r4h.m(parcel, z3);
                return new hm8(pendingIntent2);
            case 9:
                return new nv8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new mv8(parcel);
            case 12:
                return new kj9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = r4h.z(parcel);
                while (parcel.dataPosition() < z4) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z4);
                return new gp9();
            case 15:
                int z5 = r4h.z(parcel);
                while (parcel.dataPosition() < z5) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z5);
                return new hp9();
            case 16:
                int z6 = r4h.z(parcel);
                while (parcel.dataPosition() < z6) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z6);
                return new sp9();
            case 17:
                int z7 = r4h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        r4h.y(parcel, readInt3);
                    } else {
                        bundle = r4h.a(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z7);
                return new hq9(bundle);
            case 18:
                vu9 vu9Var = new vu9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = uu9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(cx5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof cx5)) {
                        bx5 bx5Var = new bx5();
                        bx5Var.a = readStrongBinder;
                        cx5Var = bx5Var;
                    } else {
                        cx5Var = (cx5) queryLocalInterface;
                    }
                }
                vu9Var.a = cx5Var;
                return vu9Var;
            case 19:
                int z8 = r4h.z(parcel);
                while (parcel.dataPosition() < z8) {
                    r4h.y(parcel, parcel.readInt());
                }
                r4h.m(parcel, z8);
                return new s2b();
            case 20:
                return new nvb(parcel);
            case 21:
                int z9 = r4h.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        r4h.y(parcel, readInt4);
                    } else {
                        str3 = r4h.h(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z9);
                return new iaf(str3);
            case 22:
                int z10 = r4h.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = r4h.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = r4h.h(parcel, readInt5);
                    } else if (c != 3) {
                        r4h.y(parcel, readInt5);
                    } else {
                        i6 = r4h.u(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z10);
                return new maf(i, i6, str4);
            case 23:
                int z11 = r4h.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = r4h.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = r4h.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        r4h.y(parcel, readInt6);
                    } else {
                        i7 = r4h.u(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z11);
                return new khe(i4, i7, str5);
            case 24:
                int z12 = r4h.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        r4h.y(parcel, readInt7);
                    } else {
                        arrayList2 = r4h.l(parcel, readInt7, maf.CREATOR);
                    }
                }
                r4h.m(parcel, z12);
                return new qaf(arrayList2);
            case 25:
                int z13 = r4h.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        r4h.y(parcel, readInt8);
                    } else {
                        str2 = r4h.h(parcel, readInt8);
                    }
                }
                r4h.m(parcel, z13);
                return new uaf(str2);
            case 26:
                int z14 = r4h.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        r4h.y(parcel, readInt9);
                    } else {
                        arrayList = r4h.e(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z14);
                return new zaf(arrayList);
            case 27:
                int z15 = r4h.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = r4h.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = r4h.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        r4h.y(parcel, readInt10);
                    } else {
                        bundle2 = r4h.a(parcel, readInt10);
                    }
                }
                r4h.m(parcel, z15);
                return new sc5(i3, i8, bundle2);
            case 28:
                int z16 = r4h.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = r4h.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        r4h.y(parcel, readInt11);
                    } else {
                        str = r4h.h(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z16);
                return new mn2(i2, str);
            default:
                int z17 = r4h.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = r4h.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        r4h.y(parcel, readInt12);
                    } else {
                        i9 = r4h.u(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z17);
                return new yt7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ca7[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new da7[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new my7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new gm8[i];
            case 8:
                return new hm8[i];
            case 9:
                return new nv8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new mv8[i];
            case 12:
                return new kj9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new gp9[i];
            case 15:
                return new hp9[i];
            case 16:
                return new sp9[i];
            case 17:
                return new hq9[i];
            case 18:
                return new vu9[i];
            case 19:
                return new s2b[i];
            case 20:
                return new nvb[i];
            case 21:
                return new iaf[i];
            case 22:
                return new maf[i];
            case 23:
                return new khe[i];
            case 24:
                return new qaf[i];
            case 25:
                return new uaf[i];
            case 26:
                return new zaf[i];
            case 27:
                return new sc5[i];
            case 28:
                return new mn2[i];
            default:
                return new yt7[i];
        }
    }
}
