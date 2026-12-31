// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b1f extends e4 {
    public static final Parcelable.Creator<b1f> CREATOR = new bng(9);
    public final z0f a;
    public final String b;

    static {
        new b1f("supported", null);
        new b1f("not-supported", null);
    }

    public b1f(String str, String str2) {
        z6i.h(str);
        try {
            this.a = z0f.a(str);
            this.b = str2;
        } catch (a1f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b1f)) {
            return false;
        }
        b1f b1fVar = (b1f) obj;
        return kgi.a(this.a, b1fVar.a) && kgi.a(this.b, b1fVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a.a);
        o8i.l(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
