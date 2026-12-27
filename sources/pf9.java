// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pf9 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    pf9 EF5;
    public static final /* synthetic */ pf9[] a = {new pf9("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<pf9> CREATOR = new klf((byte) 1);

    public static pf9 a(String str) {
        for (pf9 pf9Var : values()) {
            pf9Var.getClass();
            if (str.equals("public-key")) {
                return pf9Var;
            }
        }
        throw new of9(qz6.n("PublicKeyCredentialType ", str, " not supported"));
    }

    public static pf9 valueOf(String str) {
        return (pf9) Enum.valueOf(pf9.class, str);
    }

    public static pf9[] values() {
        return (pf9[]) a.clone();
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
