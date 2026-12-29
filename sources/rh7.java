// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ax7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rh7(ax7 ax7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ax7Var;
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
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) ax7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                sbc sbcVar = (sbc) obj;
                if (((yj7) obj5) == null) {
                    qk.c0(mk7Var.currentAccount, tL_error, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (sbcVar instanceof xbc)) {
                    mk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                yv1 yv1Var = (yv1) ax7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                dc7 dc7Var = (dc7) obj3;
                pd2 pd2Var = (pd2) obj2;
                kw0 kw0Var = (kw0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        kw0Var.run();
                        yv1Var.getParentActivity();
                        f21.p(str);
                        break;
                    } else {
                        yv1Var.ja(dc7Var, false, false);
                        kw0Var.run();
                        yv1Var.za(characterStyle, str, false, pd2Var, dc7Var);
                        break;
                    }
                } else {
                    yv1Var.t6(characterStyle, false, dc7Var, pd2Var);
                    break;
                }
        }
    }
}
