// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e79 {
    public static final e79[] f = new e79[4];
    public final int a;
    public soc b;
    public boolean c;
    public boolean d;
    public final ArrayList e = new ArrayList();

    public e79(int i) {
        this.a = i;
        String string = gj7.w1(i).d4.getString("qrBackdrops", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            roc a = roc.a(serializedData, serializedData.readInt32(false), false);
            if (a instanceof soc) {
                this.b = (soc) a;
            }
            serializedData.cleanup();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
