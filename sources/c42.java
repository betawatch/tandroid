// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c42 extends a8b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(y4c y4cVar, Context context, rm4 rm4Var) {
        super(context, rm4Var, 0, null);
        this.M = y4cVar;
    }

    @Override // a8b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                y4c y4cVar = (y4c) this.M;
                b3c b3cVar = y4cVar.n;
                if (!z2) {
                    ((TextView) b3cVar.d).animate().cancel();
                    ((TextView) y4cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) b3cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((p42) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                v8a v8aVar = ((r8a) this.M).d;
                super.onMeasure(i, zo8.f(v8aVar.e, v8aVar.n - v8aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((p42) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(int i, d73 d73Var, r8a r8aVar, Context context) {
        super(context, null, i, d73Var);
        this.M = r8aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(p42 p42Var, Context context, rm4 rm4Var, atb atbVar) {
        super(context, rm4Var, 1, atbVar);
        this.M = p42Var;
    }
}
