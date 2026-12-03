// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sn1(bw1 bw1Var, int i, int i2, CharacterStyle characterStyle, ld2 ld2Var) {
        this.d = bw1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = ld2Var;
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
                bw1 bw1Var = (bw1) obj3;
                bw1Var.pc = i;
                bw1Var.qc = b2;
                bw1Var.rc = (CharacterStyle) obj2;
                ((ld2) obj).invalidate();
                break;
            default:
                bxc bxcVar = (bxc) obj;
                ol.d3(new tyb(obj3, (Object) new axc(((Context) obj2).getApplicationContext(), i, b2, bxcVar), (Object) bxcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sn1(exc excVar, Context context, int i, int i2, bxc bxcVar) {
        this.d = excVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = bxcVar;
    }
}
