// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qs4 extends jp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs4(Runnable runnable) {
        super(false, true, true, true, false);
        this.e0 = (byte) 1;
        this.f0 = runnable;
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
                ((f8b) obj).invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs4(View view, byte b) {
        super(false, false, false, true, true);
        this.e0 = b;
        this.f0 = view;
    }
}
