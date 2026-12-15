// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class c79 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    c79 EF5;
    public static final /* synthetic */ c79[] a = {new c79("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c79> CREATOR = new tod(1);

    public static c79 a(String str) {
        for (c79 c79Var : values()) {
            c79Var.getClass();
            if (str.equals("public-key")) {
                return c79Var;
            }
        }
        throw new b79(go4.x("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c79 valueOf(String str) {
        return (c79) Enum.valueOf(c79.class, str);
    }

    public static c79[] values() {
        return (c79[]) a.clone();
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
