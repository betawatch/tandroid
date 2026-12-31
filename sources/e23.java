// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e23 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g23 b;
    public final /* synthetic */ k61 c;

    public /* synthetic */ e23(g23 g23Var, k61 k61Var, byte b) {
        this.a = b;
        this.b = g23Var;
        this.c = k61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final k61 k61Var = this.c;
        final g23 g23Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: d23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        k61 k61Var2 = k61Var;
                        g23 g23Var2 = g23Var;
                        switch (b3) {
                            case 0:
                                k61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof fsd)) {
                                    fsd fsdVar = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar.url;
                                    g23Var2.W1 = fsdVar.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                k61Var2.setLoading(false);
                                if (tLObject2 instanceof fsd) {
                                    fsd fsdVar2 = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar2.url;
                                    g23Var2.W1 = fsdVar2.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: d23
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        k61 k61Var2 = k61Var;
                        g23 g23Var2 = g23Var;
                        switch (b32) {
                            case 0:
                                k61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof fsd)) {
                                    fsd fsdVar = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar.url;
                                    g23Var2.W1 = fsdVar.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                k61Var2.setLoading(false);
                                if (tLObject2 instanceof fsd) {
                                    fsd fsdVar2 = (fsd) tLObject2;
                                    g23Var2.V1 = fsdVar2.url;
                                    g23Var2.W1 = fsdVar2.key;
                                    g23Var2.X1 = new SpannableStringBuilder(g23Var2.W1);
                                    g23Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
