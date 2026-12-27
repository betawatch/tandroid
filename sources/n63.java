// default package

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n63 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p63 b;
    public final /* synthetic */ y71 c;

    public /* synthetic */ n63(p63 p63Var, y71 y71Var, byte b) {
        this.a = b;
        this.b = p63Var;
        this.c = y71Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final y71 y71Var = this.c;
        final p63 p63Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: m63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        y71 y71Var2 = y71Var;
                        p63 p63Var2 = p63Var;
                        switch (b3) {
                            case 0:
                                y71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof aoc)) {
                                    aoc aocVar = (aoc) tLObject2;
                                    p63Var2.V1 = aocVar.url;
                                    p63Var2.W1 = aocVar.key;
                                    p63Var2.X1 = new SpannableStringBuilder(p63Var2.W1);
                                    p63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                y71Var2.setLoading(false);
                                if (tLObject2 instanceof aoc) {
                                    aoc aocVar2 = (aoc) tLObject2;
                                    p63Var2.V1 = aocVar2.url;
                                    p63Var2.W1 = aocVar2.key;
                                    p63Var2.X1 = new SpannableStringBuilder(p63Var2.W1);
                                    p63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: m63
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        y71 y71Var2 = y71Var;
                        p63 p63Var2 = p63Var;
                        switch (b32) {
                            case 0:
                                y71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof aoc)) {
                                    aoc aocVar = (aoc) tLObject2;
                                    p63Var2.V1 = aocVar.url;
                                    p63Var2.W1 = aocVar.key;
                                    p63Var2.X1 = new SpannableStringBuilder(p63Var2.W1);
                                    p63Var2.Y1.O(true);
                                    break;
                                }
                                break;
                            default:
                                y71Var2.setLoading(false);
                                if (tLObject2 instanceof aoc) {
                                    aoc aocVar2 = (aoc) tLObject2;
                                    p63Var2.V1 = aocVar2.url;
                                    p63Var2.W1 = aocVar2.key;
                                    p63Var2.X1 = new SpannableStringBuilder(p63Var2.W1);
                                    p63Var2.Y1.O(true);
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
