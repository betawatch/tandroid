// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ cn7(r28 r28Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = r28Var;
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
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) r28Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((op7) obj5) == null) {
                    el.c0(cq7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                wx1 wx1Var = (wx1) r28Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                qh7 qh7Var = (qh7) obj3;
                dg2 dg2Var = (dg2) obj2;
                jy0 jy0Var = (jy0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        jy0Var.run();
                        wx1Var.getParentActivity();
                        k31.p(str);
                        break;
                    } else {
                        wx1Var.ga(qh7Var, false, false);
                        jy0Var.run();
                        wx1Var.wa(characterStyle, str, false, dg2Var, qh7Var);
                        break;
                    }
                } else {
                    wx1Var.s6(characterStyle, false, qh7Var, dg2Var);
                    break;
                }
        }
    }
}
