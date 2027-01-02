// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class g01 implements r01, nu3, ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g01(ou3 ou3Var, int i, int i2, f72 f72Var) {
        this.a = (byte) 2;
        this.b = ou3Var;
        this.c = i;
        this.d = i2;
        this.e = f72Var;
    }

    @Override // nu3
    public final void a(String str) {
        ou3 ou3Var = (ou3) this.b;
        f72 f72Var = (f72) this.e;
        Editable text = ou3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof pn) && !(characterStyle instanceof c39)) {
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
            text.setSpan(ou3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        mu3 mu3Var = ou3Var.X1;
        if (mu3Var != null) {
            mu3Var.i();
        }
        if (f72Var != null) {
            f72Var.run();
        }
    }

    @Override // ct2
    public final void accept(Object obj) {
        a17 a17Var = (a17) this.b;
        Surface surface = (Surface) this.e;
        ej8 ej8Var = (ej8) obj;
        ((gz6) a17Var.a.get()).getClass();
        if (surface == null) {
            ej8Var.Q(null);
            a17Var.n = null;
        } else {
            y07 y07Var = new y07(surface, this.c, this.d);
            a17Var.n = y07Var;
            ej8Var.Q(y07Var);
        }
    }

    @Override // r01
    public final void b(q01 q01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                z01 z01Var = (z01) obj2;
                z01Var.a.j(new j01(z01Var, this.c, obj, this.d, q01Var, (byte) 1), 0L);
                break;
            default:
                z01 z01Var2 = (z01) obj2;
                z01Var2.a.j(new j01(z01Var2, this.c, obj, this.d, q01Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ g01(z01 z01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = z01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ g01(a17 a17Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = a17Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
