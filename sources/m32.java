// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m32 extends u6b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(r3c r3cVar, Context context, ul4 ul4Var) {
        super(context, ul4Var, 0, null);
        this.M = r3cVar;
    }

    @Override // u6b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                r3c r3cVar = (r3c) this.M;
                s1c s1cVar = r3cVar.n;
                if (!z2) {
                    ((TextView) s1cVar.d).animate().cancel();
                    ((TextView) r3cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) s1cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                r7a r7aVar = ((n7a) this.M).d;
                super.onMeasure(i, tn8.f(r7aVar.e, r7aVar.n - r7aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public m32(int i, j63 j63Var, n7a n7aVar, Context context) {
        super(context, null, i, j63Var);
        this.M = n7aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(z32 z32Var, Context context, ul4 ul4Var, trb trbVar) {
        super(context, ul4Var, 1, trbVar);
        this.M = z32Var;
    }
}
