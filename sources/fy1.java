// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fy1 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lwf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy1(Context context, lwf lwfVar, byte b) {
        super(context);
        this.a = b;
        this.b = lwfVar;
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
