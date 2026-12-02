// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class u29 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    u29 EF5;
    public static final /* synthetic */ u29[] a = {new u29("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<u29> CREATOR = new vjd((byte) 1);

    public static u29 a(String str) {
        for (u29 u29Var : values()) {
            u29Var.getClass();
            if (str.equals("public-key")) {
                return u29Var;
            }
        }
        throw new t29(rw6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static u29 valueOf(String str) {
        return (u29) Enum.valueOf(u29.class, str);
    }

    public static u29[] values() {
        return (u29[]) a.clone();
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
