// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ uv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lg7(uv7 uv7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = uv7Var;
        this.e = obj;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.b = z;
        this.c = z2;
        this.r = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        boolean z = this.c;
        boolean z2 = this.b;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) uv7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                b9c b9cVar = (b9c) obj;
                if (((ti7) obj5) == null) {
                    qk.c0(gj7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (b9cVar instanceof g9c)) {
                    gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                yv1 yv1Var = (yv1) uv7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                xa7 xa7Var = (xa7) obj3;
                od2 od2Var = (od2) obj2;
                fx0 fx0Var = (fx0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        fx0Var.run();
                        yv1Var.getParentActivity();
                        e21.p(str);
                        break;
                    } else {
                        yv1Var.ja(xa7Var, false, false);
                        fx0Var.run();
                        yv1Var.za(characterStyle, str, false, od2Var, xa7Var);
                        break;
                    }
                } else {
                    yv1Var.t6(characterStyle, false, xa7Var, od2Var);
                    break;
                }
        }
    }
}
