// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ co1(yv1 yv1Var, int i, int i2, CharacterStyle characterStyle, pd2 pd2Var) {
        this.d = yv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = pd2Var;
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
                ((pd2) obj).invalidate();
                break;
            default:
                zrf zrfVar = (zrf) obj;
                nm.h3(new def((csf) obj3, new yrf(((Context) obj2).getApplicationContext(), i, b2, zrfVar), zrfVar, (byte) 15));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ co1(csf csfVar, Context context, int i, int i2, zrf zrfVar) {
        this.d = csfVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = zrfVar;
    }
}
