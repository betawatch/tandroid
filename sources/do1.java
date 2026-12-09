// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class do1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ do1(kw1 kw1Var, int i, int i2, CharacterStyle characterStyle, vd2 vd2Var) {
        this.d = kw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = vd2Var;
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
                kw1 kw1Var = (kw1) obj3;
                kw1Var.uc = i;
                kw1Var.vc = b2;
                kw1Var.wc = (CharacterStyle) obj2;
                ((vd2) obj).invalidate();
                break;
            default:
                rzc rzcVar = (rzc) obj;
                bm.f3(new szc((vzc) obj3, new qzc(((Context) obj2).getApplicationContext(), i, b2, rzcVar), rzcVar, (byte) 0));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ do1(vzc vzcVar, Context context, int i, int i2, rzc rzcVar) {
        this.d = vzcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = rzcVar;
    }
}
