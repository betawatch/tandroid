// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h09 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    h09 EF5;
    public static final /* synthetic */ h09[] a = {new h09("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<h09> CREATOR = new zgd((byte) 1);

    public static h09 a(String str) {
        for (h09 h09Var : values()) {
            h09Var.getClass();
            if (str.equals("public-key")) {
                return h09Var;
            }
        }
        throw new g09(me4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static h09 valueOf(String str) {
        return (h09) Enum.valueOf(h09.class, str);
    }

    public static h09[] values() {
        return (h09[]) a.clone();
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
