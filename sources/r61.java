// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class r61 implements Parcelable {
    public static final Parcelable.Creator<r61> CREATOR = new lbf(15);
    public final rj a;

    public r61(rj rjVar) {
        this.a = rjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r61 a(int i) {
        p79 p79Var;
        if (i == -262) {
            p79Var = p79.b;
        } else {
            p79[] values = p79.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (yu3 yu3Var : yu3.values()) {
                        if (yu3Var.a == i) {
                            p79Var = yu3Var;
                        }
                    }
                    throw new q61(jg4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                p79 p79Var2 = values[i2];
                if (p79Var2.a == i) {
                    p79Var = p79Var2;
                    break;
                }
                i2++;
            }
        }
        return new r61(p79Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r61) && this.a.a() == ((r61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jg4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
