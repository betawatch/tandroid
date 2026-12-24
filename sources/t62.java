// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t62 extends omb {
    public final /* synthetic */ byte O = 1;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(qkc qkcVar, Context context, pt4 pt4Var) {
        super(context, pt4Var, 0, null);
        this.P = qkcVar;
    }

    @Override // omb
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                qkc qkcVar = (qkc) this.P;
                uic uicVar = qkcVar.n;
                if (!z2) {
                    ((TextView) uicVar.d).animate().cancel();
                    ((TextView) qkcVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) uicVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((g72) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                mma mmaVar = ((ima) this.P).d;
                super.onMeasure(i, j19.g(mmaVar.e, mmaVar.n - mmaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((g72) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(int i, cb3 cb3Var, ima imaVar, Context context) {
        super(context, null, i, cb3Var);
        this.P = imaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(g72 g72Var, Context context, pt4 pt4Var, h8c h8cVar) {
        super(context, pt4Var, 1, h8cVar);
        this.P = g72Var;
    }
}
