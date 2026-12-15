// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i79 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    i79 EF5;
    public static final /* synthetic */ i79[] a = {new i79("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<i79> CREATOR = new hpd(1);

    public static i79 a(String str) {
        for (i79 i79Var : values()) {
            i79Var.getClass();
            if (str.equals("public-key")) {
                return i79Var;
            }
        }
        throw new h79(jo4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static i79 valueOf(String str) {
        return (i79) Enum.valueOf(i79.class, str);
    }

    public static i79[] values() {
        return (i79[]) a.clone();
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
