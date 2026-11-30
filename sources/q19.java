// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q19 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    q19 EF5;
    public static final /* synthetic */ q19[] a = {new q19("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<q19> CREATOR = new rid((byte) 1);

    public static q19 a(String str) {
        for (q19 q19Var : values()) {
            q19Var.getClass();
            if (str.equals("public-key")) {
                return q19Var;
            }
        }
        throw new p19(uv6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static q19 valueOf(String str) {
        return (q19) Enum.valueOf(q19.class, str);
    }

    public static q19[] values() {
        return (q19[]) a.clone();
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
