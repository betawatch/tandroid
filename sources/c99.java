// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c99 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    c99 EF5;
    public static final /* synthetic */ c99[] a = {new c99("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c99> CREATOR = new psd(1);

    public static c99 a(String str) {
        for (c99 c99Var : values()) {
            c99Var.getClass();
            if (str.equals("public-key")) {
                return c99Var;
            }
        }
        throw new b99(ho4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c99 valueOf(String str) {
        return (c99) Enum.valueOf(c99.class, str);
    }

    public static c99[] values() {
        return (c99[]) a.clone();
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
