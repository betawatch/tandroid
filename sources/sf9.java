// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sf9 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    sf9 EF5;
    public static final /* synthetic */ sf9[] a = {new sf9("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<sf9> CREATOR = new d2e((byte) 1);

    public static sf9 a(String str) {
        for (sf9 sf9Var : values()) {
            sf9Var.getClass();
            if (str.equals("public-key")) {
                return sf9Var;
            }
        }
        throw new rf9(yz6.m("PublicKeyCredentialType ", str, " not supported"));
    }

    public static sf9 valueOf(String str) {
        return (sf9) Enum.valueOf(sf9.class, str);
    }

    public static sf9[] values() {
        return (sf9[]) a.clone();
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
