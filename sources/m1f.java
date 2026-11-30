// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m1f extends c4 {
    public static final Parcelable.Creator<m1f> CREATOR = new xqe(26);
    public final String a;
    public final wlf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m1f(String str, wlf wlfVar, int i, byte[] bArr) {
        String str2;
        String str3;
        String str4;
        boolean z = true;
        if (i != -1) {
            if (i >= 0) {
                String[] strArr = tif.a;
                if (i < 10) {
                    str4 = strArr[i];
                    if (str4 == null) {
                        z = false;
                    }
                }
            } else {
                String[] strArr2 = tif.a;
            }
            str4 = null;
            if (str4 == null) {
            }
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Invalid section type ");
        sb.append(i);
        r0f.a(sb.toString(), z);
        this.a = str;
        this.b = wlfVar;
        this.c = i;
        this.d = bArr;
        if (i != -1) {
            if (i >= 0) {
                String[] strArr3 = tif.a;
                if (i < 10) {
                    str3 = strArr3[i];
                    if (str3 == null) {
                        StringBuilder sb2 = new StringBuilder(32);
                        sb2.append("Invalid section type ");
                        sb2.append(i);
                        str2 = sb2.toString();
                        if (str2 != null) {
                            return;
                        }
                        wd6.i(str2);
                        throw null;
                    }
                }
            } else {
                String[] strArr4 = tif.a;
            }
            str3 = null;
            if (str3 == null) {
            }
        }
        str2 = (str == null || bArr == null) ? null : "Both content and blobContent set";
        if (str2 != null) {
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.c(parcel, 5, this.d);
        u2f.s(parcel, r);
    }
}
