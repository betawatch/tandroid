// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzc b;

    public /* synthetic */ jy8(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                nm.g("@" + n6f.p(qzcVar));
                break;
            case 1:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                break;
            case 2:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                break;
            default:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                break;
        }
    }
}
