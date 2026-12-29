// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class s33 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u33 b;
    public final /* synthetic */ w61 c;

    public /* synthetic */ s33(u33 u33Var, w61 w61Var, byte b) {
        this.a = b;
        this.b = u33Var;
        this.c = w61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w61 w61Var = this.c;
        final u33 u33Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: r33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        w61 w61Var2 = w61Var;
                        u33 u33Var2 = u33Var;
                        switch (b3) {
                            case 0:
                                w61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ljd)) {
                                    ljd ljdVar = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar.url;
                                    u33Var2.W1 = ljdVar.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                w61Var2.setLoading(false);
                                if (tLObject2 instanceof ljd) {
                                    ljd ljdVar2 = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar2.url;
                                    u33Var2.W1 = ljdVar2.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: r33
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        w61 w61Var2 = w61Var;
                        u33 u33Var2 = u33Var;
                        switch (b32) {
                            case 0:
                                w61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof ljd)) {
                                    ljd ljdVar = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar.url;
                                    u33Var2.W1 = ljdVar.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                w61Var2.setLoading(false);
                                if (tLObject2 instanceof ljd) {
                                    ljd ljdVar2 = (ljd) tLObject2;
                                    u33Var2.V1 = ljdVar2.url;
                                    u33Var2.W1 = ljdVar2.key;
                                    u33Var2.X1 = new SpannableStringBuilder(u33Var2.W1);
                                    u33Var2.Y1.O(true);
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
