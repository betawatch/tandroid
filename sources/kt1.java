// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kt1 extends ViewOutlineProvider {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;

    public kt1(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        outline.setOval((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
        outline.setAlpha(0.28f);
    }
}
