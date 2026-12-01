// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ty1 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ty1(Context context, tsc tscVar, byte b) {
        super(context);
        this.a = b;
        this.b = tscVar;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                this.b.setLanguagePillAlpha(f);
                break;
            default:
                super.setAlpha(f);
                this.b.setPillAlpha(f);
                break;
        }
    }
}
