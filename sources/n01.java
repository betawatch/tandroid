// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements y01, ww3, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n01(xw3 xw3Var, int i, int i2, i92 i92Var) {
        this.a = (byte) 2;
        this.b = xw3Var;
        this.c = i;
        this.d = i2;
        this.e = i92Var;
    }

    @Override // ww3
    public final void a(String str) {
        xw3 xw3Var = (xw3) this.b;
        i92 i92Var = (i92) this.e;
        Editable text = xw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof bn) && !(characterStyle instanceof sa9)) {
                    int spanStart = text.getSpanStart(characterStyle);
                    int spanEnd = text.getSpanEnd(characterStyle);
                    text.removeSpan(characterStyle);
                    if (spanStart < i) {
                        text.setSpan(characterStyle, spanStart, i, 33);
                    }
                    if (spanEnd > i2) {
                        text.setSpan(characterStyle, i2, spanEnd, 33);
                    }
                }
            }
        }
        try {
            text.setSpan(xw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        vw3 vw3Var = xw3Var.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
        if (i92Var != null) {
            i92Var.run();
        }
    }

    @Override // ew2
    public final void accept(Object obj) {
        w57 w57Var = (w57) this.b;
        Surface surface = (Surface) this.e;
        ip8 ip8Var = (ip8) obj;
        ((d47) w57Var.a.get()).getClass();
        if (surface == null) {
            ip8Var.Q(null);
            w57Var.n = null;
        } else {
            u57 u57Var = new u57(surface, this.c, this.d);
            w57Var.n = u57Var;
            ip8Var.Q(u57Var);
        }
    }

    @Override // y01
    public final void b(x01 x01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                g11 g11Var = (g11) obj2;
                g11Var.a.j(new q01(g11Var, this.c, obj, this.d, x01Var, (byte) 1), 0L);
                break;
            default:
                g11 g11Var2 = (g11) obj2;
                g11Var2.a.j(new q01(g11Var2, this.c, obj, this.d, x01Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ n01(g11 g11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = g11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ n01(w57 w57Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = w57Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
