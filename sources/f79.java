// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f79 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    f79 EF5;
    public static final /* synthetic */ f79[] a = {new f79("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<f79> CREATOR = new dpd(1);

    public static f79 a(String str) {
        for (f79 f79Var : values()) {
            f79Var.getClass();
            if (str.equals("public-key")) {
                return f79Var;
            }
        }
        throw new e79(io4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static f79 valueOf(String str) {
        return (f79) Enum.valueOf(f79.class, str);
    }

    public static f79[] values() {
        return (f79[]) a.clone();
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
