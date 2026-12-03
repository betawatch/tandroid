// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k39 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    k39 EF5;
    public static final /* synthetic */ k39[] a = {new k39("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<k39> CREATOR = new ukd((byte) 1);

    public static k39 a(String str) {
        for (k39 k39Var : values()) {
            k39Var.getClass();
            if (str.equals("public-key")) {
                return k39Var;
            }
        }
        throw new j39(ig4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static k39 valueOf(String str) {
        return (k39) Enum.valueOf(k39.class, str);
    }

    public static k39[] values() {
        return (k39[]) a.clone();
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
