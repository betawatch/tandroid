// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ sf7(nu7 nu7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = nu7Var;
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
        nu7 nu7Var = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) nu7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((wh7) obj5) == null) {
                    ck.c0(li7Var.currentAccount, tL_error, eVar, tLObject, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    li7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                hw1 hw1Var = (hw1) nu7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                ca7 ca7Var = (ca7) obj3;
                td2 td2Var = (td2) obj2;
                xw0 xw0Var = (xw0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        xw0Var.run();
                        hw1Var.getParentActivity();
                        v11.p(str);
                        break;
                    } else {
                        hw1Var.Z9(ca7Var, false, false);
                        xw0Var.run();
                        hw1Var.pa(characterStyle, str, false, td2Var, ca7Var);
                        break;
                    }
                } else {
                    hw1Var.n6(characterStyle, false, ca7Var, td2Var);
                    break;
                }
        }
    }
}
