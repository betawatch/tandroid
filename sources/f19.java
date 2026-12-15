// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f19 {
    public final String a;
    public final Runnable b;
    public final String c;
    public final String[] d;
    public final int e;
    public final short f;
    public int g;
    public String h;

    /* JADX WARN: Multi-variable type inference failed */
    public f19(int i, String str, String str2, String str3, String str4, int i2, Runnable runnable) {
        this.f = i;
        this.a = str;
        this.c = str2;
        this.b = runnable;
        this.e = i2;
        if (str3 != null) {
            if (str4 != null) {
                this.d = new String[]{str3, str4};
            } else {
                this.d = new String[]{str3};
            }
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f19) && this.f == ((f19) obj).f;
    }

    public final String toString() {
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(this.g);
        serializedData.writeInt32(1);
        serializedData.writeInt32(this.f);
        return Utilities.f(serializedData.toByteArray());
    }

    public f19(int i, String str, String str2, int i2, Runnable runnable) {
        this(i, str, null, str2, null, i2, runnable);
    }

    public f19(int i, String str, String str2, String str3, int i2, Runnable runnable) {
        this(i, str, str2, str3, null, i2, runnable);
    }

    public f19(int i, String str, int i2, Runnable runnable) {
        this(i, str, null, null, null, i2, runnable);
    }
}
