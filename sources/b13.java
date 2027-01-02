// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d13 b;
    public final /* synthetic */ e61 c;

    public /* synthetic */ b13(d13 d13Var, e61 e61Var, byte b) {
        this.a = b;
        this.b = d13Var;
        this.c = e61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final e61 e61Var = this.c;
        final d13 d13Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: a13
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        e61 e61Var2 = e61Var;
                        d13 d13Var2 = d13Var;
                        switch (b3) {
                            case 0:
                                e61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof lsd)) {
                                    lsd lsdVar = (lsd) tLObject2;
                                    d13Var2.V1 = lsdVar.url;
                                    d13Var2.W1 = lsdVar.key;
                                    d13Var2.X1 = new SpannableStringBuilder(d13Var2.W1);
                                    d13Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                e61Var2.setLoading(false);
                                if (tLObject2 instanceof lsd) {
                                    lsd lsdVar2 = (lsd) tLObject2;
                                    d13Var2.V1 = lsdVar2.url;
                                    d13Var2.W1 = lsdVar2.key;
                                    d13Var2.X1 = new SpannableStringBuilder(d13Var2.W1);
                                    d13Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: a13
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        e61 e61Var2 = e61Var;
                        d13 d13Var2 = d13Var;
                        switch (b32) {
                            case 0:
                                e61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof lsd)) {
                                    lsd lsdVar = (lsd) tLObject2;
                                    d13Var2.V1 = lsdVar.url;
                                    d13Var2.W1 = lsdVar.key;
                                    d13Var2.X1 = new SpannableStringBuilder(d13Var2.W1);
                                    d13Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                e61Var2.setLoading(false);
                                if (tLObject2 instanceof lsd) {
                                    lsd lsdVar2 = (lsd) tLObject2;
                                    d13Var2.V1 = lsdVar2.url;
                                    d13Var2.W1 = lsdVar2.key;
                                    d13Var2.X1 = new SpannableStringBuilder(d13Var2.W1);
                                    d13Var2.Y1.O(true);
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
