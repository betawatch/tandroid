// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p42 extends t8b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(r5c r5cVar, Context context, ln4 ln4Var) {
        super(context, ln4Var, 0, null);
        this.M = r5cVar;
    }

    @Override // t8b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                r5c r5cVar = (r5c) this.M;
                u3c u3cVar = r5cVar.n;
                if (!z2) {
                    ((TextView) u3cVar.d).animate().cancel();
                    ((TextView) r5cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) u3cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((c52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                k9a k9aVar = ((g9a) this.M).d;
                super.onMeasure(i, op8.f(k9aVar.e, k9aVar.n - k9aVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((c52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(int i, w73 w73Var, g9a g9aVar, Context context) {
        super(context, null, i, w73Var);
        this.M = g9aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(c52 c52Var, Context context, ln4 ln4Var, stb stbVar) {
        super(context, ln4Var, 1, stbVar);
        this.M = c52Var;
    }
}
