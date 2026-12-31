// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ bv8(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                pm.g("@" + iif.p(s8dVar));
                break;
            case 1:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                break;
            case 2:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                break;
            default:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                break;
        }
    }
}
