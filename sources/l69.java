// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l69 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    l69 EF5;
    public static final /* synthetic */ l69[] a = {new l69("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<l69> CREATOR = new ind((byte) 1);

    public static l69 a(String str) {
        for (l69 l69Var : values()) {
            l69Var.getClass();
            if (str.equals("public-key")) {
                return l69Var;
            }
        }
        throw new k69(bh4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static l69 valueOf(String str) {
        return (l69) Enum.valueOf(l69.class, str);
    }

    public static l69[] values() {
        return (l69[]) a.clone();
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
