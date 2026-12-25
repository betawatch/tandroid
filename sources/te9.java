// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class te9 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    te9 EF5;
    public static final /* synthetic */ te9[] a = {new te9("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<te9> CREATOR = new u0e((byte) 1);

    public static te9 a(String str) {
        for (te9 te9Var : values()) {
            te9Var.getClass();
            if (str.equals("public-key")) {
                return te9Var;
            }
        }
        throw new se9(jz6.n("PublicKeyCredentialType ", str, " not supported"));
    }

    public static te9 valueOf(String str) {
        return (te9) Enum.valueOf(te9.class, str);
    }

    public static te9[] values() {
        return (te9[]) a.clone();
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
