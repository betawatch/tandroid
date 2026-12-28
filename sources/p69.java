// default package

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p69 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    p69 EF5;
    public static final /* synthetic */ p69[] a = {new p69("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<p69> CREATOR = new sbg((byte) 1);

    public static p69 a(String str) {
        for (p69 p69Var : values()) {
            p69Var.getClass();
            if (str.equals("public-key")) {
                return p69Var;
            }
        }
        throw new o69(ss6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static p69 valueOf(String str) {
        return (p69) Enum.valueOf(p69.class, str);
    }

    public static p69[] values() {
        return (p69[]) a.clone();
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
