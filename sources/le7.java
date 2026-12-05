// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nt7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ le7(nt7 nt7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = nt7Var;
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
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) nt7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((wg7) obj5) == null) {
                    rj.c0(kh7Var.currentAccount, tL_error, eVar, tLObject, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                bw1 bw1Var = (bw1) nt7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                e97 e97Var = (e97) obj3;
                ld2 ld2Var = (ld2) obj2;
                sv0 sv0Var = (sv0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        sv0Var.run();
                        bw1Var.getParentActivity();
                        l11.p(str);
                        break;
                    } else {
                        bw1Var.Y9(e97Var, false, false);
                        sv0Var.run();
                        bw1Var.oa(characterStyle, str, false, ld2Var, e97Var);
                        break;
                    }
                } else {
                    bw1Var.m6(characterStyle, false, e97Var, ld2Var);
                    break;
                }
        }
    }
}
