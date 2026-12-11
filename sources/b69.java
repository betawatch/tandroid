// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b69 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    b69 EF5;
    public static final /* synthetic */ b69[] a = {new b69("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<b69> CREATOR = new bnd((byte) 1);

    public static b69 a(String str) {
        for (b69 b69Var : values()) {
            b69Var.getClass();
            if (str.equals("public-key")) {
                return b69Var;
            }
        }
        throw new a69(ah4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static b69 valueOf(String str) {
        return (b69) Enum.valueOf(b69.class, str);
    }

    public static b69[] values() {
        return (b69[]) a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
