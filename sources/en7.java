// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ en7(m28 m28Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = m28Var;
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
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) m28Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((ip7) obj5) == null) {
                    dl.c0(wp7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                qx1 qx1Var = (qx1) m28Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                hh7 hh7Var = (hh7) obj3;
                vf2 vf2Var = (vf2) obj2;
                fy0 fy0Var = (fy0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        fy0Var.run();
                        qx1Var.getParentActivity();
                        f31.p(str);
                        break;
                    } else {
                        qx1Var.ja(hh7Var, false, false);
                        fy0Var.run();
                        qx1Var.za(characterStyle, str, false, vf2Var, hh7Var);
                        break;
                    }
                } else {
                    qx1Var.t6(characterStyle, false, hh7Var, vf2Var);
                    break;
                }
        }
    }
}
