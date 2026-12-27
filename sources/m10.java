// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ m10(Context context, bqd bqdVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = bqdVar;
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
