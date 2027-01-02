// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g41 implements Parcelable.Creator {
    public static final g41 b = new g41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ g41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        np2 np2Var = null;
        r2 = null;
        Bundle bundle2 = null;
        Uri uri = null;
        Bundle bundle3 = null;
        ArrayList arrayList = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        String str = null;
        PendingIntent pendingIntent = null;
        switch (this.a) {
            case 0:
                Bundle readBundle = parcel.readBundle(g41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new h41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return wp.d;
                }
                int z = z8i.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        np2Var = (np2) z8i.g(parcel, readInt, np2.CREATOR);
                    } else if (c != 2) {
                        z8i.y(parcel, readInt);
                    } else {
                        r1 = z8i.n(parcel, readInt);
                    }
                }
                z8i.m(parcel, z);
                return new wp(np2Var, r1);
            case 2:
                return new t9(parcel);
            case 3:
                rr rrVar = new rr(parcel);
                rrVar.a = parcel.readByte() != 0;
                return rrVar;
            case 4:
                return new df0(parcel);
            case 5:
                return new ef0(parcel);
            case 6:
                int z2 = z8i.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        z8i.y(parcel, readInt2);
                    } else {
                        r1 = z8i.n(parcel, readInt2);
                    }
                }
                z8i.m(parcel, z2);
                return new di2(r1);
            case 7:
                int z3 = z8i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    z8i.y(parcel, parcel.readInt());
                }
                z8i.m(parcel, z3);
                return new gi2();
            case 8:
                int z4 = z8i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        z8i.y(parcel, readInt3);
                    } else {
                        r1 = z8i.n(parcel, readInt3);
                    }
                }
                z8i.m(parcel, z4);
                return new hi2(r1);
            case 9:
                int z5 = z8i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        z8i.y(parcel, readInt4);
                    } else {
                        r1 = z8i.n(parcel, readInt4);
                    }
                }
                z8i.m(parcel, z5);
                return new li2(r1);
            case 10:
                int z6 = z8i.z(parcel);
                i03 i03Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) z8i.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        z8i.y(parcel, readInt5);
                    } else {
                        i03Var = (i03) z8i.g(parcel, readInt5, i03.CREATOR);
                    }
                }
                z8i.m(parcel, z6);
                return new d03(pendingIntent, i03Var);
            case 11:
                int z7 = z8i.z(parcel);
                String str2 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                String str3 = null;
                String str4 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z7) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str2 = z8i.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = z8i.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = z8i.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = z8i.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = z8i.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) z8i.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt6);
                            break;
                    }
                }
                z8i.m(parcel, z7);
                return new g03(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = z8i.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = z8i.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        z8i.y(parcel, readInt7);
                    } else {
                        bundle8 = z8i.a(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z8);
                return new i03(str, bundle8);
            case 13:
                int z9 = z8i.z(parcel);
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                String str8 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str5 = z8i.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = z8i.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = z8i.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = z8i.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = z8i.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = z8i.h(parcel, readInt8);
                            break;
                        default:
                            z8i.y(parcel, readInt8);
                            break;
                    }
                }
                z8i.m(parcel, z9);
                return new n13(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = z8i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        z8i.y(parcel, readInt9);
                    } else {
                        bundle5 = z8i.a(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z10);
                return new k23(bundle5);
            case 15:
                return new xr3(parcel);
            case 16:
                return new wr3(parcel);
            case 17:
                int z11 = z8i.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        z8i.y(parcel, readInt10);
                    } else {
                        bundle4 = z8i.a(parcel, readInt10);
                    }
                }
                z8i.m(parcel, z11);
                return new i74(bundle4);
            case 18:
                qq4 qq4Var = new qq4();
                qq4Var.a = parcel.readString();
                qq4Var.b = parcel.readInt();
                return qq4Var;
            case 19:
                wq4 wq4Var = new wq4();
                wq4Var.e = null;
                wq4Var.f = new ArrayList();
                wq4Var.h = new ArrayList();
                wq4Var.a = parcel.createStringArrayList();
                wq4Var.b = parcel.createStringArrayList();
                wq4Var.c = (df0[]) parcel.createTypedArray(df0.CREATOR);
                wq4Var.d = parcel.readInt();
                wq4Var.e = parcel.readString();
                wq4Var.f = parcel.createStringArrayList();
                wq4Var.h = parcel.createTypedArrayList(ef0.CREATOR);
                wq4Var.n = parcel.createTypedArrayList(qq4.CREATOR);
                return wq4Var;
            case 20:
                return new gr4(parcel);
            case 21:
                int z12 = z8i.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = z8i.l(parcel, readInt11, n13.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = z8i.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = z8i.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        z8i.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) z8i.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                z8i.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = z8i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        z8i.y(parcel, readInt12);
                    } else {
                        bundle3 = z8i.a(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z13);
                return new kq5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new et5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                g66 g66Var = new g66();
                g66Var.a = parcel.readInt();
                g66Var.b = parcel.readInt();
                g66Var.c = parcel.readInt() == 1;
                return g66Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new g41(25);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 26:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle p = ojf.p(mediaDescription.getExtras());
                if (p != null) {
                    try {
                        Bundle bundle12 = new Bundle(p);
                        Uri uri2 = (Uri) bundle12.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri2 != null) {
                            if (!bundle12.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle12.size() != 2) {
                                bundle12.remove("android.support.v4.media.description.MEDIA_URI");
                                bundle12.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            bundle = bundle2;
                            uri = uri2;
                        }
                        bundle2 = bundle12;
                        bundle = bundle2;
                        uri = uri2;
                    } catch (RuntimeException e) {
                        dog.h("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = p;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                xt6 xt6Var = new xt6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                xt6Var.s = mediaDescription;
                return xt6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new zu6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h41[i];
            case 1:
                return new wp[i];
            case 2:
                return new t9[i];
            case 3:
                return new rr[i];
            case 4:
                return new df0[i];
            case 5:
                return new ef0[i];
            case 6:
                return new di2[i];
            case 7:
                return new gi2[i];
            case 8:
                return new hi2[i];
            case 9:
                return new li2[i];
            case 10:
                return new d03[i];
            case 11:
                return new g03[i];
            case 12:
                return new i03[i];
            case 13:
                return new n13[i];
            case 14:
                return new k23[i];
            case 15:
                return new xr3[i];
            case 16:
                return new wr3[i];
            case 17:
                return new i74[i];
            case 18:
                return new qq4[i];
            case 19:
                return new wq4[i];
            case 20:
                return new gr4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new kq5[i];
            case 23:
                return new et5[i];
            case 24:
                return new g66[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new xt6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new zu6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
