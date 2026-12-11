// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements y01, gw3, sv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n01(hw3 hw3Var, int i, int i2, i92 i92Var) {
        this.a = (byte) 2;
        this.b = hw3Var;
        this.c = i;
        this.d = i2;
        this.e = i92Var;
    }

    @Override // gw3
    public final void a(String str) {
        hw3 hw3Var = (hw3) this.b;
        i92 i92Var = (i92) this.e;
        Editable text = hw3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof an) && !(characterStyle instanceof o99)) {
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
            text.setSpan(hw3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        fw3 fw3Var = hw3Var.U1;
        if (fw3Var != null) {
            fw3Var.l();
        }
        if (i92Var != null) {
            i92Var.run();
        }
    }

    @Override // sv2
    public final void accept(Object obj) {
        y47 y47Var = (y47) this.b;
        Surface surface = (Surface) this.e;
        fo8 fo8Var = (fo8) obj;
        ((e37) y47Var.a.get()).getClass();
        if (surface == null) {
            fo8Var.Q(null);
            y47Var.n = null;
        } else {
            w47 w47Var = new w47(surface, this.c, this.d);
            y47Var.n = w47Var;
            fo8Var.Q(w47Var);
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

    public /* synthetic */ n01(y47 y47Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = y47Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
