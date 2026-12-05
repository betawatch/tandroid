// default package

import android.graphics.Bitmap;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class il8 {
    public static wq3 a;
    public static final xw4 b = new xw4(25165824, (byte) 2);
    public static final su4 c = new su4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
