// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lp1(qx1 qx1Var, int i, int i2, CharacterStyle characterStyle, vf2 vf2Var) {
        this.d = qx1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = vf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj3;
                qx1Var.Gc = i;
                qx1Var.Hc = b2;
                qx1Var.Ic = (CharacterStyle) obj2;
                ((vf2) obj).invalidate();
                break;
            default:
                ewe eweVar = (ewe) obj;
                an.h3(new nke((hwe) obj3, new dwe(((Context) obj2).getApplicationContext(), i, b2, eweVar), eweVar, (byte) 13));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lp1(hwe hweVar, Context context, int i, int i2, ewe eweVar) {
        this.d = hweVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = eweVar;
    }
}
