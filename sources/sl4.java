// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sl4 extends gn {
    public final /* synthetic */ byte e0 = 0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl4(View view) {
        super(false, false, false, false, true);
        this.f0 = view;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                ((View) obj).invalidate();
                break;
            case 1:
                ((Runnable) obj).run();
                break;
            default:
                ((uta) obj).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl4(Runnable runnable) {
        super(false, true, true, true, false);
        this.f0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl4(uta utaVar) {
        super(false, false, false, true, true);
        this.f0 = utaVar;
    }
}
