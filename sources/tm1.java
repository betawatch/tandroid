// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tm1(cv1 cv1Var, int i, int i2, CharacterStyle characterStyle, fc2 fc2Var) {
        this.d = cv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = fc2Var;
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
                cv1 cv1Var = (cv1) obj3;
                cv1Var.pc = i;
                cv1Var.qc = b2;
                cv1Var.rc = (CharacterStyle) obj2;
                ((fc2) obj).invalidate();
                break;
            default:
                cvc cvcVar = (cvc) obj;
                hl.d3(new twb(obj3, (Object) new bvc(((Context) obj2).getApplicationContext(), i, b2, cvcVar), (Object) cvcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tm1(fvc fvcVar, Context context, int i, int i2, cvc cvcVar) {
        this.d = fvcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = cvcVar;
    }
}
