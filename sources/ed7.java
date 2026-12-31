// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ss7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ed7(ss7 ss7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ss7Var;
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
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) ss7Var;
                jxb jxbVar = (jxb) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                w7c w7cVar = (w7c) obj;
                if (((sf7) obj5) == null) {
                    sk.c0(gg7Var.currentAccount, jxbVar, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (w7cVar instanceof b8c)) {
                    gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                wu1 wu1Var = (wu1) ss7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                z77 z77Var = (z77) obj3;
                hc2 hc2Var = (hc2) obj2;
                zv0 zv0Var = (zv0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        zv0Var.run();
                        wu1Var.getParentActivity();
                        j4h.p(str);
                        break;
                    } else {
                        wu1Var.ja(z77Var, false, false);
                        zv0Var.run();
                        wu1Var.za(characterStyle, str, false, hc2Var, z77Var);
                        break;
                    }
                } else {
                    wu1Var.t6(characterStyle, false, z77Var, hc2Var);
                    break;
                }
        }
    }
}
