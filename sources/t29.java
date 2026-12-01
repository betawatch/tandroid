// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class t29 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    t29 EF5;
    public static final /* synthetic */ t29[] a = {new t29("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<t29> CREATOR = new ujd((byte) 1);

    public static t29 a(String str) {
        for (t29 t29Var : values()) {
            t29Var.getClass();
            if (str.equals("public-key")) {
                return t29Var;
            }
        }
        throw new s29(sw6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static t29 valueOf(String str) {
        return (t29) Enum.valueOf(t29.class, str);
    }

    public static t29[] values() {
        return (t29[]) a.clone();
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
