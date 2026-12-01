// default package

import android.graphics.Bitmap;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class jj8 {
    public static bq3 a;
    public static final uv4 b = new uv4(25165824, (byte) 2);
    public static final qt4 c = new qt4(16, 0.75f, true, (byte) 2);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
