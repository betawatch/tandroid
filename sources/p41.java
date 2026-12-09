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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p41 implements Parcelable.Creator {
    public static final p41 b = new p41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ p41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        cs2 cs2Var = null;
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
                Bundle readBundle = parcel.readBundle(p41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new q41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return hp.d;
                }
                int z = o7f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        cs2Var = (cs2) o7f.g(parcel, readInt, cs2.CREATOR);
                    } else if (c != 2) {
                        o7f.y(parcel, readInt);
                    } else {
                        r1 = o7f.n(parcel, readInt);
                    }
                }
                o7f.m(parcel, z);
                return new hp(cs2Var, r1);
            case 2:
                return new s9(parcel);
            case 3:
                cr crVar = new cr(parcel);
                crVar.a = parcel.readByte() != 0;
                return crVar;
            case 4:
                return new te0(parcel);
            case 5:
                return new ue0(parcel);
            case 6:
                int z2 = o7f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        o7f.y(parcel, readInt2);
                    } else {
                        r1 = o7f.n(parcel, readInt2);
                    }
                }
                o7f.m(parcel, z2);
                return new ok2(r1);
            case 7:
                int z3 = o7f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    o7f.y(parcel, parcel.readInt());
                }
                o7f.m(parcel, z3);
                return new rk2();
            case 8:
                int z4 = o7f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        o7f.y(parcel, readInt3);
                    } else {
                        r1 = o7f.n(parcel, readInt3);
                    }
                }
                o7f.m(parcel, z4);
                return new sk2(r1);
            case 9:
                int z5 = o7f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        o7f.y(parcel, readInt4);
                    } else {
                        r1 = o7f.n(parcel, readInt4);
                    }
                }
                o7f.m(parcel, z5);
                return new yk2(r1);
            case 10:
                int z6 = o7f.z(parcel);
                k33 k33Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) o7f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        o7f.y(parcel, readInt5);
                    } else {
                        k33Var = (k33) o7f.g(parcel, readInt5, k33.CREATOR);
                    }
                }
                o7f.m(parcel, z6);
                return new e33(pendingIntent, k33Var);
            case 11:
                int z7 = o7f.z(parcel);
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
                            str2 = o7f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = o7f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = o7f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = o7f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = o7f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) o7f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt6);
                            break;
                    }
                }
                o7f.m(parcel, z7);
                return new i33(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = o7f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = o7f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        o7f.y(parcel, readInt7);
                    } else {
                        bundle8 = o7f.a(parcel, readInt7);
                    }
                }
                o7f.m(parcel, z8);
                return new k33(str, bundle8);
            case 13:
                int z9 = o7f.z(parcel);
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
                            str5 = o7f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = o7f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = o7f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = o7f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = o7f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = o7f.h(parcel, readInt8);
                            break;
                        default:
                            o7f.y(parcel, readInt8);
                            break;
                    }
                }
                o7f.m(parcel, z9);
                return new q43(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = o7f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        o7f.y(parcel, readInt9);
                    } else {
                        bundle5 = o7f.a(parcel, readInt9);
                    }
                }
                o7f.m(parcel, z10);
                return new n53(bundle5);
            case 15:
                return new st3(parcel);
            case 16:
                return new rt3(parcel);
            case 17:
                int z11 = o7f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        o7f.y(parcel, readInt10);
                    } else {
                        bundle4 = o7f.a(parcel, readInt10);
                    }
                }
                o7f.m(parcel, z11);
                return new w94(bundle4);
            case 18:
                qt4 qt4Var = new qt4();
                qt4Var.a = parcel.readString();
                qt4Var.b = parcel.readInt();
                return qt4Var;
            case 19:
                wt4 wt4Var = new wt4();
                wt4Var.e = null;
                wt4Var.f = new ArrayList();
                wt4Var.h = new ArrayList();
                wt4Var.a = parcel.createStringArrayList();
                wt4Var.b = parcel.createStringArrayList();
                wt4Var.c = (te0[]) parcel.createTypedArray(te0.CREATOR);
                wt4Var.d = parcel.readInt();
                wt4Var.e = parcel.readString();
                wt4Var.f = parcel.createStringArrayList();
                wt4Var.h = parcel.createTypedArrayList(ue0.CREATOR);
                wt4Var.n = parcel.createTypedArrayList(qt4.CREATOR);
                return wt4Var;
            case 20:
                return new gu4(parcel);
            case 21:
                int z12 = o7f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = o7f.l(parcel, readInt11, q43.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = o7f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = o7f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        o7f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) o7f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                o7f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = o7f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        o7f.y(parcel, readInt12);
                    } else {
                        bundle3 = o7f.a(parcel, readInt12);
                    }
                }
                o7f.m(parcel, z13);
                return new pu5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new zw5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                qa6 qa6Var = new qa6();
                qa6Var.a = parcel.readInt();
                qa6Var.b = parcel.readInt();
                qa6Var.c = parcel.readInt() == 1;
                return qa6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new p41(25);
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
                Bundle o = wkc.o(mediaDescription.getExtras());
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
                        ood.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                gy6 gy6Var = new gy6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                gy6Var.s = mediaDescription;
                return gy6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new iz6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new q41[i];
            case 1:
                return new hp[i];
            case 2:
                return new s9[i];
            case 3:
                return new cr[i];
            case 4:
                return new te0[i];
            case 5:
                return new ue0[i];
            case 6:
                return new ok2[i];
            case 7:
                return new rk2[i];
            case 8:
                return new sk2[i];
            case 9:
                return new yk2[i];
            case 10:
                return new e33[i];
            case 11:
                return new i33[i];
            case 12:
                return new k33[i];
            case 13:
                return new q43[i];
            case 14:
                return new n53[i];
            case 15:
                return new st3[i];
            case 16:
                return new rt3[i];
            case 17:
                return new w94[i];
            case 18:
                return new qt4[i];
            case 19:
                return new wt4[i];
            case 20:
                return new gu4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new pu5[i];
            case 23:
                return new zw5[i];
            case 24:
                return new qa6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new gy6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new iz6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
