// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p09 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    p09 EF5;
    public static final /* synthetic */ p09[] a = {new p09("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<p09> CREATOR = new lhd((byte) 1);

    public static p09 a(String str) {
        for (p09 p09Var : values()) {
            p09Var.getClass();
            if (str.equals("public-key")) {
                return p09Var;
            }
        }
        throw new o09(te4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static p09 valueOf(String str) {
        return (p09) Enum.valueOf(p09.class, str);
    }

    public static p09[] values() {
        return (p09[]) a.clone();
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
