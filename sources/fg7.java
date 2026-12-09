// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zu7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ fg7(zu7 zu7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = zu7Var;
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
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) zu7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((ji7) obj5) == null) {
                    dk.c0(xi7Var.currentAccount, tL_error, eVar, tLObject, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    xi7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                kw1 kw1Var = (kw1) zu7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                pa7 pa7Var = (pa7) obj3;
                vd2 vd2Var = (vd2) obj2;
                cw0 cw0Var = (cw0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        cw0Var.run();
                        kw1Var.getParentActivity();
                        v11.p(str);
                        break;
                    } else {
                        kw1Var.Y9(pa7Var, false, false);
                        cw0Var.run();
                        kw1Var.oa(characterStyle, str, false, vd2Var, pa7Var);
                        break;
                    }
                } else {
                    kw1Var.m6(characterStyle, false, pa7Var, vd2Var);
                    break;
                }
        }
    }
}
