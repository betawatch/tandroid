// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2d b;

    public /* synthetic */ b09(k2d k2dVar, byte b) {
        this.a = b;
        this.b = k2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                nm.g("@" + faf.p(k2dVar));
                break;
            case 1:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                break;
            case 2:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                break;
            default:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                break;
        }
    }
}
