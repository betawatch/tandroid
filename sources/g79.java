// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class g79 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    g79 EF5;
    public static final /* synthetic */ g79[] a = {new g79("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<g79> CREATOR = new fpd(1);

    public static g79 a(String str) {
        for (g79 g79Var : values()) {
            g79Var.getClass();
            if (str.equals("public-key")) {
                return g79Var;
            }
        }
        throw new f79(jo4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static g79 valueOf(String str) {
        return (g79) Enum.valueOf(g79.class, str);
    }

    public static g79[] values() {
        return (g79[]) a.clone();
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
