// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tf4 extends m15 {
    public final /* synthetic */ byte m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf4(i19 i19Var, Context context, int i, int i2, Context context2) {
        super(context, i, i2);
        this.m0 = (byte) 4;
    }

    @Override // m15
    public final void g() {
        switch (this.m0) {
            case 4:
                boolean z = g31.a;
                break;
        }
    }

    @Override // m15
    public final void n() {
        switch (this.m0) {
            case 5:
                break;
            default:
                super.n();
                break;
        }
    }

    @Override // m15, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        switch (this.m0) {
            case 0:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 1:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 2:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 3:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // m15, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.m0) {
            case 0:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 1:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 2:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 3:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tf4(Context context, int i, int i2, byte b) {
        super(context, i, i2);
        this.m0 = b;
    }

    private final void p() {
    }
}
