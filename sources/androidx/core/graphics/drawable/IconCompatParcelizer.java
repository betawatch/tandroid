package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(goc gocVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = gocVar.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (gocVar.e(2)) {
            Parcel parcel = ((hoc) gocVar).e;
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
        iconCompat.d = gocVar.g(iconCompat.d, 3);
        iconCompat.e = gocVar.f(iconCompat.e, 4);
        iconCompat.f = gocVar.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) gocVar.g(iconCompat.g, 6);
        String str = iconCompat.i;
        if (gocVar.e(7)) {
            str = ((hoc) gocVar).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (gocVar.e(8)) {
            str2 = ((hoc) gocVar).e.readString();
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
                gi6.j("Invalid icon");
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

    public static void write(IconCompat iconCompat, goc gocVar) {
        gocVar.getClass();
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
            gocVar.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            gocVar.i(2);
            Parcel parcel = ((hoc) gocVar).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            gocVar.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            gocVar.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            gocVar.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            gocVar.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            gocVar.i(7);
            ((hoc) gocVar).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            gocVar.i(8);
            ((hoc) gocVar).e.writeString(str2);
        }
    }
}
