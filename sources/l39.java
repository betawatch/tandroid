// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class l39 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    l39 EF5;
    public static final /* synthetic */ l39[] a = {new l39("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<l39> CREATOR = new vkd((byte) 1);

    public static l39 a(String str) {
        for (l39 l39Var : values()) {
            l39Var.getClass();
            if (str.equals("public-key")) {
                return l39Var;
            }
        }
        throw new k39(jg4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static l39 valueOf(String str) {
        return (l39) Enum.valueOf(l39.class, str);
    }

    public static l39[] values() {
        return (l39[]) a.clone();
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
