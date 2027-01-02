// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f1f extends e4 {
    public static final Parcelable.Creator<f1f> CREATOR = new wmg((byte) 9);
    public final d1f a;
    public final String b;

    static {
        new f1f("supported", null);
        new f1f("not-supported", null);
    }

    public f1f(String str, String str2) {
        c7i.h(str);
        try {
            this.a = d1f.a(str);
            this.b = str2;
        } catch (e1f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f1f)) {
            return false;
        }
        f1f f1fVar = (f1f) obj;
        return dji.a(this.a, f1fVar.a) && dji.a(this.b, f1fVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a.a);
        c9i.l(parcel, 3, this.b);
        c9i.s(parcel, r);
    }
}
