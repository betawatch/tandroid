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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m41 implements Parcelable.Creator {
    public static final m41 b = new m41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ m41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        jq2 jq2Var = null;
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
                Bundle readBundle = parcel.readBundle(m41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new n41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return wp.d;
                }
                int z = n8i.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        jq2Var = (jq2) n8i.g(parcel, readInt, jq2.CREATOR);
                    } else if (c != 2) {
                        n8i.y(parcel, readInt);
                    } else {
                        r1 = n8i.n(parcel, readInt);
                    }
                }
                n8i.m(parcel, z);
                return new wp(jq2Var, r1);
            case 2:
                return new t9(parcel);
            case 3:
                rr rrVar = new rr(parcel);
                rrVar.a = parcel.readByte() != 0;
                return rrVar;
            case 4:
                return new ef0(parcel);
            case 5:
                return new ff0(parcel);
            case 6:
                int z2 = n8i.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        n8i.y(parcel, readInt2);
                    } else {
                        r1 = n8i.n(parcel, readInt2);
                    }
                }
                n8i.m(parcel, z2);
                return new zi2(r1);
            case 7:
                int z3 = n8i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    n8i.y(parcel, parcel.readInt());
                }
                n8i.m(parcel, z3);
                return new cj2();
            case 8:
                int z4 = n8i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        n8i.y(parcel, readInt3);
                    } else {
                        r1 = n8i.n(parcel, readInt3);
                    }
                }
                n8i.m(parcel, z4);
                return new dj2(r1);
            case 9:
                int z5 = n8i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        n8i.y(parcel, readInt4);
                    } else {
                        r1 = n8i.n(parcel, readInt4);
                    }
                }
                n8i.m(parcel, z5);
                return new hj2(r1);
            case 10:
                int z6 = n8i.z(parcel);
                l13 l13Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) n8i.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        n8i.y(parcel, readInt5);
                    } else {
                        l13Var = (l13) n8i.g(parcel, readInt5, l13.CREATOR);
                    }
                }
                n8i.m(parcel, z6);
                return new f13(pendingIntent, l13Var);
            case 11:
                int z7 = n8i.z(parcel);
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
                            str2 = n8i.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = n8i.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = n8i.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = n8i.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = n8i.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) n8i.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt6);
                            break;
                    }
                }
                n8i.m(parcel, z7);
                return new j13(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = n8i.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = n8i.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        n8i.y(parcel, readInt7);
                    } else {
                        bundle8 = n8i.a(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z8);
                return new l13(str, bundle8);
            case 13:
                int z9 = n8i.z(parcel);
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
                            str5 = n8i.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = n8i.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = n8i.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = n8i.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = n8i.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = n8i.h(parcel, readInt8);
                            break;
                        default:
                            n8i.y(parcel, readInt8);
                            break;
                    }
                }
                n8i.m(parcel, z9);
                return new q23(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = n8i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        n8i.y(parcel, readInt9);
                    } else {
                        bundle5 = n8i.a(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z10);
                return new n33(bundle5);
            case 15:
                return new ht3(parcel);
            case 16:
                return new gt3(parcel);
            case 17:
                int z11 = n8i.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        n8i.y(parcel, readInt10);
                    } else {
                        bundle4 = n8i.a(parcel, readInt10);
                    }
                }
                n8i.m(parcel, z11);
                return new a94(bundle4);
            case 18:
                ks4 ks4Var = new ks4();
                ks4Var.a = parcel.readString();
                ks4Var.b = parcel.readInt();
                return ks4Var;
            case 19:
                qs4 qs4Var = new qs4();
                qs4Var.e = null;
                qs4Var.f = new ArrayList();
                qs4Var.h = new ArrayList();
                qs4Var.a = parcel.createStringArrayList();
                qs4Var.b = parcel.createStringArrayList();
                qs4Var.c = (ef0[]) parcel.createTypedArray(ef0.CREATOR);
                qs4Var.d = parcel.readInt();
                qs4Var.e = parcel.readString();
                qs4Var.f = parcel.createStringArrayList();
                qs4Var.h = parcel.createTypedArrayList(ff0.CREATOR);
                qs4Var.n = parcel.createTypedArrayList(ks4.CREATOR);
                return qs4Var;
            case 20:
                return new at4(parcel);
            case 21:
                int z12 = n8i.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = n8i.l(parcel, readInt11, q23.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = n8i.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = n8i.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        n8i.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) n8i.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                n8i.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = n8i.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        n8i.y(parcel, readInt12);
                    } else {
                        bundle3 = n8i.a(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z13);
                return new is5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new dv5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                k86 k86Var = new k86();
                k86Var.a = parcel.readInt();
                k86Var.b = parcel.readInt();
                k86Var.c = parcel.readInt() == 1;
                return k86Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new m41(25);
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
                Bundle p = pjf.p(mediaDescription.getExtras());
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
                        log.h("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = p;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                fw6 fw6Var = new fw6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                fw6Var.s = mediaDescription;
                return fw6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new hx6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n41[i];
            case 1:
                return new wp[i];
            case 2:
                return new t9[i];
            case 3:
                return new rr[i];
            case 4:
                return new ef0[i];
            case 5:
                return new ff0[i];
            case 6:
                return new zi2[i];
            case 7:
                return new cj2[i];
            case 8:
                return new dj2[i];
            case 9:
                return new hj2[i];
            case 10:
                return new f13[i];
            case 11:
                return new j13[i];
            case 12:
                return new l13[i];
            case 13:
                return new q23[i];
            case 14:
                return new n33[i];
            case 15:
                return new ht3[i];
            case 16:
                return new gt3[i];
            case 17:
                return new a94[i];
            case 18:
                return new ks4[i];
            case 19:
                return new qs4[i];
            case 20:
                return new at4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new is5[i];
            case 23:
                return new dv5[i];
            case 24:
                return new k86[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new fw6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new hx6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
