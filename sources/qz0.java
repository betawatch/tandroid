// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz0 implements b01, fv3, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qz0(gv3 gv3Var, int i, int i2, o82 o82Var) {
        this.a = (byte) 2;
        this.b = gv3Var;
        this.c = i;
        this.d = i2;
        this.e = o82Var;
    }

    @Override // fv3
    public final void a(String str) {
        gv3 gv3Var = (gv3) this.b;
        o82 o82Var = (o82) this.e;
        Editable text = gv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof gm) && !(characterStyle instanceof g69)) {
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
            text.setSpan(gv3Var.B(str), i, i2, 33);
        } catch (Exception unused) {
        }
        ev3 ev3Var = gv3Var.U1;
        if (ev3Var != null) {
            ev3Var.e();
        }
        if (o82Var != null) {
            o82Var.run();
        }
    }

    @Override // ru2
    public final void accept(Object obj) {
        w27 w27Var = (w27) this.b;
        Surface surface = (Surface) this.e;
        cl8 cl8Var = (cl8) obj;
        ((c17) w27Var.a.get()).getClass();
        if (surface == null) {
            cl8Var.Q(null);
            w27Var.n = null;
        } else {
            u27 u27Var = new u27(surface, this.c, this.d);
            w27Var.n = u27Var;
            cl8Var.Q(u27Var);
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

    public /* synthetic */ qz0(w27 w27Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = w27Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
