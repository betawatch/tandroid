// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bo1(yv1 yv1Var, int i, int i2, CharacterStyle characterStyle, od2 od2Var) {
        this.d = yv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = od2Var;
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
                yv1 yv1Var = (yv1) obj3;
                yv1Var.Gc = i;
                yv1Var.Hc = b2;
                yv1Var.Ic = (CharacterStyle) obj2;
                ((od2) obj).invalidate();
                break;
            default:
                fof fofVar = (fof) obj;
                nm.h3(new ocf((iof) obj3, new eof(((Context) obj2).getApplicationContext(), i, b2, fofVar), fofVar, (byte) 13));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bo1(iof iofVar, Context context, int i, int i2, fof fofVar) {
        this.d = iofVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = fofVar;
    }
}
