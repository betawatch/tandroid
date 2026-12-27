// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ m10(Context context, krd krdVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = krdVar;
        this.d = starGift;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t10.X0(this.c, this.b, this.d);
                break;
            default:
                t10.X0(this.c, this.b, this.d);
                break;
        }
    }
}
