// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz0 implements b01, ev3, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qz0(fv3 fv3Var, int i, int i2, o82 o82Var) {
        this.a = (byte) 2;
        this.b = fv3Var;
        this.c = i;
        this.d = i2;
        this.e = o82Var;
    }

    @Override // ev3
    public final void a(String str) {
        fv3 fv3Var = (fv3) this.b;
        o82 o82Var = (o82) this.e;
        Editable text = fv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof gm) && !(characterStyle instanceof i69)) {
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
            text.setSpan(fv3Var.B(str), i, i2, 33);
        } catch (Exception unused) {
        }
        dv3 dv3Var = fv3Var.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
        if (o82Var != null) {
            o82Var.run();
        }
    }

    @Override // ru2
    public final void accept(Object obj) {
        v27 v27Var = (v27) this.b;
        Surface surface = (Surface) this.e;
        el8 el8Var = (el8) obj;
        ((b17) v27Var.a.get()).getClass();
        if (surface == null) {
            el8Var.Q(null);
            v27Var.n = null;
        } else {
            t27 t27Var = new t27(surface, this.c, this.d);
            v27Var.n = t27Var;
            el8Var.Q(t27Var);
        }
    }

    @Override // b01
    public final void b(a01 a01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                j01 j01Var = (j01) obj2;
                j01Var.a.j(new tz0(j01Var, this.c, obj, this.d, a01Var, (byte) 1), 0L);
                break;
            default:
                j01 j01Var2 = (j01) obj2;
                j01Var2.a.j(new tz0(j01Var2, this.c, obj, this.d, a01Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ qz0(j01 j01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = j01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ qz0(v27 v27Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = v27Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
