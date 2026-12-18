// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ae9 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    ae9 EF5;
    public static final /* synthetic */ ae9[] a = {new ae9("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<ae9> CREATOR = new pzd((byte) 1);

    public static ae9 a(String str) {
        for (ae9 ae9Var : values()) {
            ae9Var.getClass();
            if (str.equals("public-key")) {
                return ae9Var;
            }
        }
        throw new zd9(ny6.m("PublicKeyCredentialType ", str, " not supported"));
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) a.clone();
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
