// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p81 implements Parcelable {
    public static final Parcelable.Creator<p81> CREATOR = new gah((byte) 15);
    public final el a;

    public p81(el elVar) {
        this.a = elVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p81 a(int i) {
        ui9 ui9Var;
        if (i == -262) {
            ui9Var = ui9.b;
        } else {
            ui9[] values = ui9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (lz3 lz3Var : lz3.values()) {
                        if (lz3Var.a == i) {
                            ui9Var = lz3Var;
                        }
                    }
                    throw new o81(jl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                ui9 ui9Var2 = values[i2];
                if (ui9Var2.a == i) {
                    ui9Var = ui9Var2;
                    break;
                }
                i2++;
            }
        }
        return new p81(ui9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p81) && this.a.a() == ((p81) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return cz6.n("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
