package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(nhe nheVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = nheVar.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (nheVar.e(2)) {
            Parcel parcel = ((ohe) nheVar).e;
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
        iconCompat.d = nheVar.g(iconCompat.d, 3);
        iconCompat.e = nheVar.f(iconCompat.e, 4);
        iconCompat.f = nheVar.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) nheVar.g(iconCompat.g, 6);
        String str = iconCompat.i;
        if (nheVar.e(7)) {
            str = ((ohe) nheVar).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (nheVar.e(8)) {
            str2 = ((ohe) nheVar).e.readString();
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
                no6.j("Invalid icon");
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

    public static void write(IconCompat iconCompat, nhe nheVar) {
        nheVar.getClass();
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
            nheVar.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            nheVar.i(2);
            Parcel parcel = ((ohe) nheVar).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            nheVar.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            nheVar.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            nheVar.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            nheVar.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            nheVar.i(7);
            ((ohe) nheVar).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            nheVar.i(8);
            ((ohe) nheVar).e.writeString(str2);
        }
    }
}
