// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c7c extends c4 {
    public static final Parcelable.Creator<c7c> CREATOR = new psd((byte) 9);
    public final a7c a;
    public final String b;

    static {
        new c7c("supported", null);
        new c7c("not-supported", null);
    }

    public c7c(String str, String str2) {
        raf.h(str);
        try {
            this.a = a7c.a(str);
            this.b = str2;
        } catch (b7c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c7c)) {
            return false;
        }
        c7c c7cVar = (c7c) obj;
        return qjf.a(this.a, c7cVar.a) && qjf.a(this.b, c7cVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a.a);
        ucf.l(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
