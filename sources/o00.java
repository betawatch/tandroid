// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ f6c c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ o00(Context context, f6c f6cVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = f6cVar;
        this.d = starGift;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v00.W0(this.c, this.b, this.d);
                break;
            default:
                v00.W0(this.c, this.b, this.d);
                break;
        }
    }
}
