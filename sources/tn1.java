// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tn1(cw1 cw1Var, int i, int i2, CharacterStyle characterStyle, md2 md2Var) {
        this.d = cw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = md2Var;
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
                cw1 cw1Var = (cw1) obj3;
                cw1Var.pc = i;
                cw1Var.qc = b2;
                cw1Var.rc = (CharacterStyle) obj2;
                ((md2) obj).invalidate();
                break;
            default:
                cxc cxcVar = (cxc) obj;
                pl.e3(new tyb(obj3, (Object) new bxc(((Context) obj2).getApplicationContext(), i, b2, cxcVar), (Object) cxcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tn1(fxc fxcVar, Context context, int i, int i2, cxc cxcVar) {
        this.d = fxcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cxcVar;
    }
}
