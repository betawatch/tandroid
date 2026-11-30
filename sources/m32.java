// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m32 extends o5b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(k2c k2cVar, Context context, pl4 pl4Var) {
        super(context, pl4Var, 0, null);
        this.M = k2cVar;
    }

    @Override // o5b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                k2c k2cVar = (k2c) this.M;
                l0c l0cVar = k2cVar.n;
                if (!z2) {
                    ((TextView) l0cVar.d).animate().cancel();
                    ((TextView) k2cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) l0cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((z32) this.M).N;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                k6a k6aVar = ((g6a) this.M).d;
                super.onMeasure(i, km8.f(k6aVar.e, k6aVar.n - k6aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((z32) this.M).N);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(int i, g63 g63Var, g6a g6aVar, Context context) {
        super(context, null, i, g63Var);
        this.M = g6aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(z32 z32Var, Context context, pl4 pl4Var, kqb kqbVar) {
        super(context, pl4Var, 1, kqbVar);
        this.M = z32Var;
    }
}
