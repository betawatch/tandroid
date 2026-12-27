// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pe9 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    pe9 EF5;
    public static final /* synthetic */ pe9[] a = {new pe9("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<pe9> CREATOR = new vjf((byte) 1);

    public static pe9 a(String str) {
        for (pe9 pe9Var : values()) {
            pe9Var.getClass();
            if (str.equals("public-key")) {
                return pe9Var;
            }
        }
        throw new oe9(cz6.n("PublicKeyCredentialType ", str, " not supported"));
    }

    public static pe9 valueOf(String str) {
        return (pe9) Enum.valueOf(pe9.class, str);
    }

    public static pe9[] values() {
        return (pe9[]) a.clone();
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
