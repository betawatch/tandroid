// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q42 extends t8b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(r5c r5cVar, Context context, mn4 mn4Var) {
        super(context, mn4Var, 0, null);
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
                return super.getTranslationY() - ((d52) this.M).b0;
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
                super.setTranslationY(f + ((d52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(int i, x73 x73Var, g9a g9aVar, Context context) {
        super(context, null, i, x73Var);
        this.M = g9aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(d52 d52Var, Context context, mn4 mn4Var, stb stbVar) {
        super(context, mn4Var, 1, stbVar);
        this.M = d52Var;
    }
}
