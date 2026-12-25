// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ TL_stars.StarGift d;

    public /* synthetic */ o10(Context context, z6c z6cVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = z6cVar;
        this.d = starGift;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v10.X0(this.c, this.b, this.d);
                break;
            default:
                v10.X0(this.c, this.b, this.d);
                break;
        }
    }
}
