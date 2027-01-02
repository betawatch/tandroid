// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g09 {
    public static final g09[] f = new g09[4];
    public boolean a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public g09(int i, byte b) {
        switch (b) {
            case 2:
                this.e = new ArrayList();
                this.d = new ArrayList();
                this.c = i;
                break;
            default:
                this.e = new ArrayList();
                this.c = i;
                String string = rd7.w1(i).d4.getString("qrBackdrops", null);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        SerializedData serializedData = new SerializedData(Utilities.w(string));
                        pvc a = pvc.a(serializedData, serializedData.readInt32(false), false);
                        if (a instanceof qvc) {
                            this.d = (qvc) a;
                        }
                        serializedData.cleanup();
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                break;
        }
    }
}
