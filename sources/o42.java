// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o42 extends zab {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o42(uue uueVar, Context context, kp4 kp4Var) {
        super(context, kp4Var, 0, null);
        this.O = (byte) 3;
        this.P = uueVar;
    }

    @Override // zab
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((uqa) this.P).R0();
                break;
            default:
                super.a();
                break;
        }
    }

    @Override // zab
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 3:
                super.e(z, z2);
                uue uueVar = (uue) this.P;
                xse xseVar = uueVar.n;
                if (!z2) {
                    ((TextView) xseVar.d).animate().cancel();
                    ((TextView) uueVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) xseVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((b52) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                cca ccaVar = ((yba) this.P).d;
                super.onMeasure(i, vs8.g(ccaVar.e, ccaVar.n - ccaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((b52) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o42(int i, x73 x73Var, yba ybaVar, Context context) {
        super(context, null, i, x73Var);
        this.O = (byte) 1;
        this.P = ybaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o42(FrameLayout frameLayout, Context context, kp4 kp4Var, wie wieVar, byte b) {
        super(context, kp4Var, 1, wieVar);
        this.O = b;
        this.P = frameLayout;
    }
}
