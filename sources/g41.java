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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        ir2 ir2Var = null;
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
                    return ip.d;
                }
                int z = k1f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        ir2Var = (ir2) k1f.g(parcel, readInt, ir2.CREATOR);
                    } else if (c != 2) {
                        k1f.y(parcel, readInt);
                    } else {
                        r1 = k1f.n(parcel, readInt);
                    }
                }
                k1f.m(parcel, z);
                return new ip(ir2Var, r1);
            case 2:
                return new q9(parcel);
            case 3:
                dr drVar = new dr(parcel);
                drVar.a = parcel.readByte() != 0;
                return drVar;
            case 4:
                return new le0(parcel);
            case 5:
                return new me0(parcel);
            case 6:
                int z2 = k1f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        k1f.y(parcel, readInt2);
                    } else {
                        r1 = k1f.n(parcel, readInt2);
                    }
                }
                k1f.m(parcel, z2);
                return new xj2(r1);
            case 7:
                int z3 = k1f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z3);
                return new ak2();
            case 8:
                int z4 = k1f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        k1f.y(parcel, readInt3);
                    } else {
                        r1 = k1f.n(parcel, readInt3);
                    }
                }
                k1f.m(parcel, z4);
                return new bk2(r1);
            case 9:
                int z5 = k1f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        k1f.y(parcel, readInt4);
                    } else {
                        r1 = k1f.n(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z5);
                return new hk2(r1);
            case 10:
                int z6 = k1f.z(parcel);
                i23 i23Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) k1f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        k1f.y(parcel, readInt5);
                    } else {
                        i23Var = (i23) k1f.g(parcel, readInt5, i23.CREATOR);
                    }
                }
                k1f.m(parcel, z6);
                return new c23(pendingIntent, i23Var);
            case 11:
                int z7 = k1f.z(parcel);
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
                            str2 = k1f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = k1f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = k1f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = k1f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = k1f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) k1f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt6);
                            break;
                    }
                }
                k1f.m(parcel, z7);
                return new g23(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = k1f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = k1f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        k1f.y(parcel, readInt7);
                    } else {
                        bundle8 = k1f.a(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z8);
                return new i23(str, bundle8);
            case 13:
                int z9 = k1f.z(parcel);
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
                            str5 = k1f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = k1f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = k1f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = k1f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = k1f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = k1f.h(parcel, readInt8);
                            break;
                        default:
                            k1f.y(parcel, readInt8);
                            break;
                    }
                }
                k1f.m(parcel, z9);
                return new p33(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = k1f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        k1f.y(parcel, readInt9);
                    } else {
                        bundle5 = k1f.a(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z10);
                return new l43(bundle5);
            case 15:
                return new ps3(parcel);
            case 16:
                return new os3(parcel);
            case 17:
                int z11 = k1f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        k1f.y(parcel, readInt10);
                    } else {
                        bundle4 = k1f.a(parcel, readInt10);
                    }
                }
                k1f.m(parcel, z11);
                return new q84(bundle4);
            case 18:
                ir4 ir4Var = new ir4();
                ir4Var.a = parcel.readString();
                ir4Var.b = parcel.readInt();
                return ir4Var;
            case 19:
                or4 or4Var = new or4();
                or4Var.e = null;
                or4Var.f = new ArrayList();
                or4Var.h = new ArrayList();
                or4Var.a = parcel.createStringArrayList();
                or4Var.b = parcel.createStringArrayList();
                or4Var.c = (le0[]) parcel.createTypedArray(le0.CREATOR);
                or4Var.d = parcel.readInt();
                or4Var.e = parcel.readString();
                or4Var.f = parcel.createStringArrayList();
                or4Var.h = parcel.createTypedArrayList(me0.CREATOR);
                or4Var.n = parcel.createTypedArrayList(ir4.CREATOR);
                return or4Var;
            case 20:
                return new yr4(parcel);
            case 21:
                int z12 = k1f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = k1f.l(parcel, readInt11, p33.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = k1f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = k1f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        k1f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) k1f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                k1f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = k1f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        k1f.y(parcel, readInt12);
                    } else {
                        bundle3 = k1f.a(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z13);
                return new xq5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new ht5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                u66 u66Var = new u66();
                u66Var.a = parcel.readInt();
                u66Var.b = parcel.readInt();
                u66Var.c = parcel.readInt() == 1;
                return u66Var;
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
                Bundle o = ifc.o(mediaDescription.getExtras());
                if (o != null) {
                    try {
                        Bundle bundle12 = new Bundle(o);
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
                        rid.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                lu6 lu6Var = new lu6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                lu6Var.s = mediaDescription;
                return lu6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new nv6(parcel);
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
                return new ip[i];
            case 2:
                return new q9[i];
            case 3:
                return new dr[i];
            case 4:
                return new le0[i];
            case 5:
                return new me0[i];
            case 6:
                return new xj2[i];
            case 7:
                return new ak2[i];
            case 8:
                return new bk2[i];
            case 9:
                return new hk2[i];
            case 10:
                return new c23[i];
            case 11:
                return new g23[i];
            case 12:
                return new i23[i];
            case 13:
                return new p33[i];
            case 14:
                return new l43[i];
            case 15:
                return new ps3[i];
            case 16:
                return new os3[i];
            case 17:
                return new q84[i];
            case 18:
                return new ir4[i];
            case 19:
                return new or4[i];
            case 20:
                return new yr4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new xq5[i];
            case 23:
                return new ht5[i];
            case 24:
                return new u66[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new lu6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new nv6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
