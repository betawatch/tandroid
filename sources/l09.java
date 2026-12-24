// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l09 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;

    public /* synthetic */ l09(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                b39 b39Var = ((ProfileActivity) tw7Var).d1;
                if (b39Var == null || !b39Var.c) {
                    return 0;
                }
                return b39Var.f;
            default:
                return fp2.f(((y1a) tw7Var).U, -1290001879, 1375731712);
        }
    }
}
