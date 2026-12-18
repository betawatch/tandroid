// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d11 implements o11, kz3, kx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d11(lz3 lz3Var, int i, int i2, la2 la2Var) {
        this.a = (byte) 2;
        this.b = lz3Var;
        this.c = i;
        this.d = i2;
        this.e = la2Var;
    }

    @Override // kz3
    public final void a(String str) {
        lz3 lz3Var = (lz3) this.b;
        la2 la2Var = (la2) this.e;
        Editable text = lz3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof cn) && !(characterStyle instanceof qh9)) {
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
            text.setSpan(lz3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        jz3 jz3Var = lz3Var.X1;
        if (jz3Var != null) {
            jz3Var.i();
        }
        if (la2Var != null) {
            la2Var.run();
        }
    }

    @Override // kx2
    public final void accept(Object obj) {
        pb7 pb7Var = (pb7) this.b;
        Surface surface = (Surface) this.e;
        cw8 cw8Var = (cw8) obj;
        ((w97) pb7Var.a.get()).getClass();
        if (surface == null) {
            cw8Var.Q(null);
            pb7Var.n = null;
        } else {
            nb7 nb7Var = new nb7(surface, this.c, this.d);
            pb7Var.n = nb7Var;
            cw8Var.Q(nb7Var);
        }
    }

    @Override // o11
    public final void b(n11 n11Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                w11 w11Var = (w11) obj2;
                w11Var.a.j(new g11(w11Var, this.c, obj, this.d, n11Var, (byte) 1), 0L);
                break;
            default:
                w11 w11Var2 = (w11) obj2;
                w11Var2.a.j(new g11(w11Var2, this.c, obj, this.d, n11Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ d11(w11 w11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = w11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ d11(pb7 pb7Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = pb7Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
