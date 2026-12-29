// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p42 extends scb {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(xxe xxeVar, Context context, lp4 lp4Var) {
        super(context, lp4Var, 0, null);
        this.O = (byte) 3;
        this.P = xxeVar;
    }

    @Override // scb
    public final void a() {
        switch (this.O) {
            case 2:
                invalidate();
                ((nsa) this.P).R0();
                break;
            default:
                super.a();
                break;
        }
    }

    @Override // scb
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 3:
                super.e(z, z2);
                xxe xxeVar = (xxe) this.P;
                awe aweVar = xxeVar.n;
                if (!z2) {
                    ((TextView) aweVar.d).animate().cancel();
                    ((TextView) xxeVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) aweVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((c52) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                wda wdaVar = ((sda) this.P).d;
                super.onMeasure(i, nu8.g(wdaVar.e, wdaVar.n - wdaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((c52) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(int i, y73 y73Var, sda sdaVar, Context context) {
        super(context, null, i, y73Var);
        this.O = (byte) 1;
        this.P = sdaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p42(FrameLayout frameLayout, Context context, lp4 lp4Var, ule uleVar, byte b) {
        super(context, lp4Var, 1, uleVar);
        this.O = b;
        this.P = frameLayout;
    }
}
