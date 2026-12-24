// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ f38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rn7(f38 f38Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = f38Var;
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
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) f38Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((bq7) obj5) == null) {
                    el.c0(pq7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                yx1 yx1Var = (yx1) f38Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                fi7 fi7Var = (fi7) obj3;
                eg2 eg2Var = (eg2) obj2;
                ky0 ky0Var = (ky0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        ky0Var.run();
                        yx1Var.getParentActivity();
                        m31.p(str);
                        break;
                    } else {
                        yx1Var.fa(fi7Var, false, false);
                        ky0Var.run();
                        yx1Var.va(characterStyle, str, false, eg2Var, fi7Var);
                        break;
                    }
                } else {
                    yx1Var.s6(characterStyle, false, fi7Var, eg2Var);
                    break;
                }
        }
    }
}
