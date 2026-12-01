// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ nd7(kr7 kr7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = kr7Var;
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
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) kr7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((rf7) obj5) == null) {
                    ij.c0(fg7Var.currentAccount, tL_error, eVar, tLObject, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    fg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                ov1 ov1Var = (ov1) kr7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                z77 z77Var = (z77) obj3;
                yc2 yc2Var = (yc2) obj2;
                fv0 fv0Var = (fv0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        fv0Var.run();
                        ov1Var.getParentActivity();
                        y01.p(str);
                        break;
                    } else {
                        ov1Var.Y9(z77Var, false, false);
                        fv0Var.run();
                        ov1Var.oa(characterStyle, str, false, yc2Var, z77Var);
                        break;
                    }
                } else {
                    ov1Var.m6(characterStyle, false, z77Var, yc2Var);
                    break;
                }
        }
    }
}
