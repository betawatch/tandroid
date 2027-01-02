// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k59 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k59(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof n39) {
                    ((n39) drawable).J(0, false, true);
                }
                return super.f0(drawable, str, i, z, i2);
            default:
                boolean f0 = super.f0(drawable, str, i, z, i2);
                if (f0 && (drawable instanceof n39)) {
                    n39 n39Var = (n39) drawable;
                    n39Var.J(0, false, true);
                    n39Var.stop();
                }
                return f0;
        }
    }
}
