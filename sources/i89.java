// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i89 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    i89 EF5;
    public static final /* synthetic */ i89[] a = {new i89("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<i89> CREATOR = new mfg((byte) 1);

    public static i89 a(String str) {
        for (i89 i89Var : values()) {
            i89Var.getClass();
            if (str.equals("public-key")) {
                return i89Var;
            }
        }
        throw new h89(zt6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static i89 valueOf(String str) {
        return (i89) Enum.valueOf(i89.class, str);
    }

    public static i89[] values() {
        return (i89[]) a.clone();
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
