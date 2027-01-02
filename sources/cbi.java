// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cbi {
    public final mb4 a;
    public final AtomicLong b;

    public cbi(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new mb4(context, mb4.o, new lre("mlkit:vision"), c35.c);
                break;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new mb4(context, mb4.o, new lre("mlkit:natural_language"), c35.c);
                break;
        }
    }
}
