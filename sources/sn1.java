// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                cxc cxcVar = (cxc) obj;
                ol.d3(new uyb(obj3, (Object) new bxc(((Context) obj2).getApplicationContext(), i, b2, cxcVar), (Object) cxcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sn1(fxc fxcVar, Context context, int i, int i2, cxc cxcVar) {
        this.d = fxcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cxcVar;
    }
}
