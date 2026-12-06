// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c59 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    c59 EF5;
    public static final /* synthetic */ c59[] a = {new c59("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<c59> CREATOR = new pmd((byte) 1);

    public static c59 a(String str) {
        for (c59 c59Var : values()) {
            c59Var.getClass();
            if (str.equals("public-key")) {
                return c59Var;
            }
        }
        throw new b59(xg4.y("PublicKeyCredentialType ", str, " not supported"));
    }

    public static c59 valueOf(String str) {
        return (c59) Enum.valueOf(c59.class, str);
    }

    public static c59[] values() {
        return (c59[]) a.clone();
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
