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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s27 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ s27(byte b) {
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
        oq5 oq5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new u27(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new v27(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                nq7 nq7Var = new nq7(parcel);
                nq7Var.a = parcel.readInt();
                return nq7Var;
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
                int z2 = f7f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        f7f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) f7f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                f7f.m(parcel, z2);
                return new ae8(pendingIntent);
            case 8:
                int z3 = f7f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        f7f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) f7f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                f7f.m(parcel, z3);
                return new be8(pendingIntent2);
            case 9:
                return new jn8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new in8(parcel);
            case 12:
                return new sa9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = f7f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z4);
                return new pg9();
            case 15:
                int z5 = f7f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z5);
                return new qg9();
            case 16:
                int z6 = f7f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z6);
                return new bh9();
            case 17:
                int z7 = f7f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        f7f.y(parcel, readInt3);
                    } else {
                        bundle = f7f.a(parcel, readInt3);
                    }
                }
                f7f.m(parcel, z7);
                return new qh9(bundle);
            case 18:
                am9 am9Var = new am9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = zl9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(oq5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof oq5)) {
                        nq5 nq5Var = new nq5();
                        nq5Var.a = readStrongBinder;
                        oq5Var = nq5Var;
                    } else {
                        oq5Var = (oq5) queryLocalInterface;
                    }
                }
                am9Var.a = oq5Var;
                return am9Var;
            case 19:
                int z8 = f7f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z8);
                return new cta();
            case 20:
                return new blb(parcel);
            case 21:
                int z9 = f7f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        f7f.y(parcel, readInt4);
                    } else {
                        str3 = f7f.h(parcel, readInt4);
                    }
                }
                f7f.m(parcel, z9);
                return new mdd(str3);
            case 22:
                int z10 = f7f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = f7f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = f7f.h(parcel, readInt5);
                    } else if (c != 3) {
                        f7f.y(parcel, readInt5);
                    } else {
                        i6 = f7f.u(parcel, readInt5);
                    }
                }
                f7f.m(parcel, z10);
                return new qdd(i, i6, str4);
            case 23:
                int z11 = f7f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = f7f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = f7f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        f7f.y(parcel, readInt6);
                    } else {
                        i7 = f7f.u(parcel, readInt6);
                    }
                }
                f7f.m(parcel, z11);
                return new dmc(i4, i7, str5);
            case 24:
                int z12 = f7f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        f7f.y(parcel, readInt7);
                    } else {
                        arrayList2 = f7f.l(parcel, readInt7, qdd.CREATOR);
                    }
                }
                f7f.m(parcel, z12);
                return new udd(arrayList2);
            case 25:
                int z13 = f7f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        f7f.y(parcel, readInt8);
                    } else {
                        str2 = f7f.h(parcel, readInt8);
                    }
                }
                f7f.m(parcel, z13);
                return new ydd(str2);
            case 26:
                int z14 = f7f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        f7f.y(parcel, readInt9);
                    } else {
                        arrayList = f7f.e(parcel, readInt9);
                    }
                }
                f7f.m(parcel, z14);
                return new ded(arrayList);
            case 27:
                int z15 = f7f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = f7f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = f7f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        f7f.y(parcel, readInt10);
                    } else {
                        bundle2 = f7f.a(parcel, readInt10);
                    }
                }
                f7f.m(parcel, z15);
                return new h65(i3, i8, bundle2);
            case 28:
                int z16 = f7f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = f7f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        f7f.y(parcel, readInt11);
                    } else {
                        str = f7f.h(parcel, readInt11);
                    }
                }
                f7f.m(parcel, z16);
                return new dl2(i2, str);
            default:
                int z17 = f7f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = f7f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        f7f.y(parcel, readInt12);
                    } else {
                        i9 = f7f.u(parcel, readInt12);
                    }
                }
                f7f.m(parcel, z17);
                return new km7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u27[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new v27[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new nq7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new ae8[i];
            case 8:
                return new be8[i];
            case 9:
                return new jn8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new in8[i];
            case 12:
                return new sa9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new pg9[i];
            case 15:
                return new qg9[i];
            case 16:
                return new bh9[i];
            case 17:
                return new qh9[i];
            case 18:
                return new am9[i];
            case 19:
                return new cta[i];
            case 20:
                return new blb[i];
            case 21:
                return new mdd[i];
            case 22:
                return new qdd[i];
            case 23:
                return new dmc[i];
            case 24:
                return new udd[i];
            case 25:
                return new ydd[i];
            case 26:
                return new ded[i];
            case 27:
                return new h65[i];
            case 28:
                return new dl2[i];
            default:
                return new km7[i];
        }
    }
}
