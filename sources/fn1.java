// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fn1(ov1 ov1Var, int i, int i2, CharacterStyle characterStyle, yc2 yc2Var) {
        this.d = ov1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = yc2Var;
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
                ov1 ov1Var = (ov1) obj3;
                ov1Var.pc = i;
                ov1Var.qc = b2;
                ov1Var.rc = (CharacterStyle) obj2;
                ((yc2) obj).invalidate();
                break;
            default:
                gwc gwcVar = (gwc) obj;
                gl.d3(new byb(obj3, (Object) new fwc(((Context) obj2).getApplicationContext(), i, b2, gwcVar), (Object) gwcVar, (byte) 28));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fn1(jwc jwcVar, Context context, int i, int i2, gwc gwcVar) {
        this.d = jwcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = gwcVar;
    }
}
