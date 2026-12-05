// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t49 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    t49 EF5;
    public static final /* synthetic */ t49[] a = {new t49("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<t49> CREATOR = new kmd((byte) 1);

    public static t49 a(String str) {
        for (t49 t49Var : values()) {
            t49Var.getClass();
            if (str.equals("public-key")) {
                return t49Var;
            }
        }
        throw new s49(wx6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static t49 valueOf(String str) {
        return (t49) Enum.valueOf(t49.class, str);
    }

    public static t49[] values() {
        return (t49[]) a.clone();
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
