// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements y01, iw3, uv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n01(jw3 jw3Var, int i, int i2, k92 k92Var) {
        this.a = (byte) 2;
        this.b = jw3Var;
        this.c = i;
        this.d = i2;
        this.e = k92Var;
    }

    @Override // iw3
    public final void a(String str) {
        jw3 jw3Var = (jw3) this.b;
        k92 k92Var = (k92) this.e;
        Editable text = jw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof bn) && !(characterStyle instanceof x99)) {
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
            text.setSpan(jw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        hw3 hw3Var = jw3Var.U1;
        if (hw3Var != null) {
            hw3Var.o();
        }
        if (k92Var != null) {
            k92Var.run();
        }
    }

    @Override // uv2
    public final void accept(Object obj) {
        k57 k57Var = (k57) this.b;
        Surface surface = (Surface) this.e;
        po8 po8Var = (po8) obj;
        ((q37) k57Var.a.get()).getClass();
        if (surface == null) {
            po8Var.Q(null);
            k57Var.n = null;
        } else {
            i57 i57Var = new i57(surface, this.c, this.d);
            k57Var.n = i57Var;
            po8Var.Q(i57Var);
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

    public /* synthetic */ n01(k57 k57Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = k57Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
