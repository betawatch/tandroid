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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ty6 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ty6(byte b) {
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
        nm5 nm5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new vy6(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new wy6(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                fm7 fm7Var = new fm7(parcel);
                fm7Var.a = parcel.readInt();
                return fm7Var;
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
                int z2 = z8i.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        z8i.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) z8i.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                z8i.m(parcel, z2);
                return new g98(pendingIntent);
            case 8:
                int z3 = z8i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        z8i.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) z8i.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                z8i.m(parcel, z3);
                return new h98(pendingIntent2);
            case 9:
                return new hi8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new gi8(parcel);
            case 12:
                return new g49(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = z8i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    z8i.y(parcel, parcel.readInt());
                }
                z8i.m(parcel, z4);
                return new p99();
            case 15:
                int z5 = z8i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    z8i.y(parcel, parcel.readInt());
                }
                z8i.m(parcel, z5);
                return new q99();
            case 16:
                int z6 = z8i.z(parcel);
                while (parcel.dataPosition() < z6) {
                    z8i.y(parcel, parcel.readInt());
                }
                z8i.m(parcel, z6);
                return new ba9();
            case 17:
                int z7 = z8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        z8i.y(parcel, readInt3);
                    } else {
                        bundle = z8i.a(parcel, readInt3);
                    }
                }
                z8i.m(parcel, z7);
                return new qa9(bundle);
            case 18:
                ze9 ze9Var = new ze9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = ye9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(nm5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof nm5)) {
                        mm5 mm5Var = new mm5();
                        mm5Var.a = readStrongBinder;
                        nm5Var = mm5Var;
                    } else {
                        nm5Var = (nm5) queryLocalInterface;
                    }
                }
                ze9Var.a = nm5Var;
                return ze9Var;
            case 19:
                int z8 = z8i.z(parcel);
                while (parcel.dataPosition() < z8) {
                    z8i.y(parcel, parcel.readInt());
                }
                z8i.m(parcel, z8);
                return new yia();
            case 20:
                return new aab(parcel);
            case 21:
                int z9 = z8i.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        z8i.y(parcel, readInt4);
                    } else {
                        str3 = z8i.h(parcel, readInt4);
                    }
                }
                z8i.m(parcel, z9);
                return new ndg(str3);
            case 22:
                int z10 = z8i.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = z8i.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = z8i.h(parcel, readInt5);
                    } else if (c != 3) {
                        z8i.y(parcel, readInt5);
                    } else {
                        i6 = z8i.u(parcel, readInt5);
                    }
                }
                z8i.m(parcel, z10);
                return new rdg(i, i6, str4);
            case 23:
                int z11 = z8i.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = z8i.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = z8i.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        z8i.y(parcel, readInt6);
                    } else {
                        i7 = z8i.u(parcel, readInt6);
                    }
                }
                z8i.m(parcel, z11);
                return new flf(i4, i7, str5);
            case 24:
                int z12 = z8i.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        z8i.y(parcel, readInt7);
                    } else {
                        arrayList2 = z8i.l(parcel, readInt7, rdg.CREATOR);
                    }
                }
                z8i.m(parcel, z12);
                return new vdg(arrayList2);
            case 25:
                int z13 = z8i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        z8i.y(parcel, readInt8);
                    } else {
                        str2 = z8i.h(parcel, readInt8);
                    }
                }
                z8i.m(parcel, z13);
                return new zdg(str2);
            case 26:
                int z14 = z8i.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        z8i.y(parcel, readInt9);
                    } else {
                        arrayList = z8i.e(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z14);
                return new eeg(arrayList);
            case 27:
                int z15 = z8i.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = z8i.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = z8i.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        z8i.y(parcel, readInt10);
                    } else {
                        bundle2 = z8i.a(parcel, readInt10);
                    }
                }
                z8i.m(parcel, z15);
                return new a45(i3, i8, bundle2);
            case 28:
                int z16 = z8i.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = z8i.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        z8i.y(parcel, readInt11);
                    } else {
                        str = z8i.h(parcel, readInt11);
                    }
                }
                z8i.m(parcel, z16);
                return new qi2(i2, str);
            default:
                int z17 = z8i.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = z8i.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        z8i.y(parcel, readInt12);
                    } else {
                        i9 = z8i.u(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z17);
                return new th7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vy6[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new wy6[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new fm7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new g98[i];
            case 8:
                return new h98[i];
            case 9:
                return new hi8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new gi8[i];
            case 12:
                return new g49[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new p99[i];
            case 15:
                return new q99[i];
            case 16:
                return new ba9[i];
            case 17:
                return new qa9[i];
            case 18:
                return new ze9[i];
            case 19:
                return new yia[i];
            case 20:
                return new aab[i];
            case 21:
                return new ndg[i];
            case 22:
                return new rdg[i];
            case 23:
                return new flf[i];
            case 24:
                return new vdg[i];
            case 25:
                return new zdg[i];
            case 26:
                return new eeg[i];
            case 27:
                return new a45[i];
            case 28:
                return new qi2[i];
            default:
                return new th7[i];
        }
    }
}
