// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.BufferedInputStream;
import java.io.IOException;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ri6 {
    public static SparseIntArray b;
    public static final ri6 c = new ri6();
    public final SparseArray a;

    public ri6(qi6 qi6Var) {
        SparseArray sparseArray = qi6Var.a;
        this.a = sparseArray == null ? new SparseArray() : sparseArray;
    }

    public static SparseArray c(Context context, String str, SparseArray sparseArray) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(context.getAssets().open(str));
        try {
            SerializedData serializedData = new SerializedData(bufferedInputStream);
            int readInt32 = serializedData.readInt32(true);
            int i = 0;
            if (sparseArray == null) {
                sparseArray = new SparseArray(readInt32);
                while (i < readInt32) {
                    sparseArray.append(serializedData.readInt32(true), serializedData.readString(true));
                    i++;
                }
            } else {
                while (i < readInt32) {
                    sparseArray.put(serializedData.readInt32(true), serializedData.readString(true));
                    i++;
                }
            }
            bufferedInputStream.close();
            return sparseArray;
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        return (String) this.a.get(str.hashCode());
    }

    public final String b(int i, Context context, String str) {
        String a = str != null ? a(str) : null;
        if (a != null || i == 0) {
            return a;
        }
        if (context != null && i != 0) {
            SparseIntArray sparseIntArray = b;
            if (sparseIntArray == null) {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(context.getResources().getAssets().open("string_resource_ids.bin"));
                    try {
                        SerializedData serializedData = new SerializedData(bufferedInputStream);
                        int readInt32 = serializedData.readInt32(true);
                        SparseIntArray sparseIntArray2 = new SparseIntArray(readInt32);
                        for (int i2 = 0; i2 < readInt32; i2++) {
                            sparseIntArray2.append(serializedData.readInt32(true), serializedData.readInt32(true));
                        }
                        bufferedInputStream.close();
                        b = sparseIntArray2;
                        sparseIntArray = sparseIntArray2;
                    } finally {
                    }
                } catch (IOException e) {
                    vrb.c(e);
                    return null;
                }
            }
            int i3 = sparseIntArray.get(i);
            if (i3 != 0) {
                return (String) this.a.get(i3);
            }
        }
        return null;
    }

    public ri6() {
        this.a = new SparseArray();
    }
}
