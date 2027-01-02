// default package

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ra7(fq7 fq7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = fq7Var;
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
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) fq7Var;
                bvb bvbVar = (bvb) obj4;
                e eVar = (e) obj3;
                TLMethod tLMethod = (TLMethod) obj2;
                g6c g6cVar = (g6c) obj;
                if (((dd7) obj5) == null) {
                    sk.c0(rd7Var.currentAccount, bvbVar, eVar, tLMethod, Boolean.valueOf(z2 && !z));
                }
                if (z2 && (g6cVar instanceof l6c)) {
                    rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                    break;
                }
                break;
            default:
                ku1 ku1Var = (ku1) fq7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                n57 n57Var = (n57) obj3;
                nb2 nb2Var = (nb2) obj2;
                vv0 vv0Var = (vv0) obj;
                if (!str.startsWith("video?")) {
                    if (z2 && !z) {
                        vv0Var.run();
                        ku1Var.getParentActivity();
                        i4h.p(str);
                        break;
                    } else {
                        ku1Var.ja(n57Var, false, false);
                        vv0Var.run();
                        ku1Var.za(characterStyle, str, false, nb2Var, n57Var);
                        break;
                    }
                } else {
                    ku1Var.t6(characterStyle, false, n57Var, nb2Var);
                    break;
                }
        }
    }
}
