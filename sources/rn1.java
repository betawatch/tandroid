// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rn1(zv1 zv1Var, int i, int i2, CharacterStyle characterStyle, bd2 bd2Var) {
        this.d = zv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = bd2Var;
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
                zv1 zv1Var = (zv1) obj3;
                zv1Var.oc = i;
                zv1Var.pc = b2;
                zv1Var.qc = (CharacterStyle) obj2;
                ((bd2) obj).invalidate();
                break;
            default:
                buc bucVar = (buc) obj;
                hm.c3(new c9c((euc) obj3, new auc(((Context) obj2).getApplicationContext(), i, b2, bucVar), bucVar, (byte) 22));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rn1(euc eucVar, Context context, int i, int i2, buc bucVar) {
        this.d = eucVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = bucVar;
    }
}
