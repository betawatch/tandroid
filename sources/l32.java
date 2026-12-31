// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l32 extends r5b {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l32(l6f l6fVar, Context context, zm4 zm4Var) {
        super(context, zm4Var, 0, null);
        this.O = (byte) 3;
        this.P = l6fVar;
    }

    @Override // r5b
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((tla) this.P).R0();
                break;
            default:
                super.a();
                break;
        }
    }

    @Override // r5b
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 3:
                super.e(z, z2);
                l6f l6fVar = (l6f) this.P;
                w4f w4fVar = l6fVar.n;
                if (!z2) {
                    ((TextView) w4fVar.d).animate().cancel();
                    ((TextView) l6fVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) w4fVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((y32) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                u7a u7aVar = (u7a) ((st) this.P).e;
                super.onMeasure(i, qp8.g(u7aVar.e, u7aVar.n - u7aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((y32) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l32(int i, st stVar, j63 j63Var, Context context) {
        super(context, null, i, j63Var);
        this.O = (byte) 1;
        this.P = stVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l32(FrameLayout frameLayout, Context context, zm4 zm4Var, wue wueVar, byte b) {
        super(context, zm4Var, 1, wueVar);
        this.O = b;
        this.P = frameLayout;
    }
}
