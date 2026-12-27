// default package

import android.content.Context;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mp1(rx1 rx1Var, int i, int i2, CharacterStyle characterStyle, wf2 wf2Var) {
        this.d = rx1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = wf2Var;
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
                rx1 rx1Var = (rx1) obj3;
                rx1Var.Gc = i;
                rx1Var.Hc = b2;
                rx1Var.Ic = (CharacterStyle) obj2;
                ((wf2) obj).invalidate();
                break;
            default:
                sxe sxeVar = (sxe) obj;
                an.h3(new yle((vxe) obj3, new rxe(((Context) obj2).getApplicationContext(), i, b2, sxeVar), sxeVar, (byte) 14));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mp1(vxe vxeVar, Context context, int i, int i2, sxe sxeVar) {
        this.d = vxeVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = sxeVar;
    }
}
