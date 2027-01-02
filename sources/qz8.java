// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qz8 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    qz8 EF5;
    public static final /* synthetic */ qz8[] a = {new qz8("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<qz8> CREATOR = new wmg((byte) 1);

    public static qz8 a(String str) {
        for (qz8 qz8Var : values()) {
            qz8Var.getClass();
            if (str.equals("public-key")) {
                return qz8Var;
            }
        }
        throw new pz8(tm6.p("PublicKeyCredentialType ", str, " not supported"));
    }

    public static qz8 valueOf(String str) {
        return (qz8) Enum.valueOf(qz8.class, str);
    }

    public static qz8[] values() {
        return (qz8[]) a.clone();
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
