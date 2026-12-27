// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m62 extends hmb {
    public final /* synthetic */ byte O = 1;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(u3e u3eVar, Context context, it4 it4Var) {
        super(context, it4Var, 0, null);
        this.P = u3eVar;
    }

    @Override // hmb
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                u3e u3eVar = (u3e) this.P;
                y1e y1eVar = u3eVar.n;
                if (!z2) {
                    ((TextView) y1eVar.d).animate().cancel();
                    ((TextView) u3eVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) y1eVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.O) {
            case 0:
                return super.getTranslationY() - ((z62) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                ema emaVar = ((ama) this.P).d;
                super.onMeasure(i, g19.g(emaVar.e, emaVar.n - emaVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.O) {
            case 0:
                super.setTranslationY(f + ((z62) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(int i, ua3 ua3Var, ama amaVar, Context context) {
        super(context, null, i, ua3Var);
        this.P = amaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(z62 z62Var, Context context, it4 it4Var, krd krdVar) {
        super(context, it4Var, 1, krdVar);
        this.P = z62Var;
    }
}
