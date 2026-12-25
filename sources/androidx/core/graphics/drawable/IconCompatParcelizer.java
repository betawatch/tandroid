package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(lyc lycVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = lycVar.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (lycVar.e(2)) {
            Parcel parcel = ((myc) lycVar).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = lycVar.g(iconCompat.d, 3);
        iconCompat.e = lycVar.f(iconCompat.e, 4);
        iconCompat.f = lycVar.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) lycVar.g(iconCompat.g, 6);
        String str = iconCompat.i;
        if (lycVar.e(7)) {
            str = ((myc) lycVar).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (lycVar.e(8)) {
            str2 = ((myc) lycVar).e.readString();
        }
        iconCompat.j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                to6.k("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str3;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, lyc lycVar) {
        lycVar.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            lycVar.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            lycVar.i(2);
            Parcel parcel = ((myc) lycVar).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            lycVar.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            lycVar.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            lycVar.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            lycVar.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            lycVar.i(7);
            ((myc) lycVar).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            lycVar.i(8);
            ((myc) lycVar).e.writeString(str2);
        }
    }
}
