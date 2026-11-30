// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz0 implements qz0, ku3, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fz0(lu3 lu3Var, int i, int i2, t72 t72Var) {
        this.a = (byte) 2;
        this.b = lu3Var;
        this.c = i;
        this.d = i2;
        this.e = t72Var;
    }

    @Override // ku3
    public final void a(String str) {
        lu3 lu3Var = (lu3) this.b;
        t72 t72Var = (t72) this.e;
        Editable text = lu3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof hm) && !(characterStyle instanceof e59)) {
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
            text.setSpan(lu3Var.B(str), i, i2, 33);
        } catch (Exception unused) {
        }
        ju3 ju3Var = lu3Var.U1;
        if (ju3Var != null) {
            ju3Var.n();
        }
        if (t72Var != null) {
            t72Var.run();
        }
    }

    @Override // xt2
    public final void accept(Object obj) {
        x17 x17Var = (x17) this.b;
        Surface surface = (Surface) this.e;
        yj8 yj8Var = (yj8) obj;
        ((d07) x17Var.a.get()).getClass();
        if (surface == null) {
            yj8Var.Q(null);
            x17Var.n = null;
        } else {
            v17 v17Var = new v17(surface, this.c, this.d);
            x17Var.n = v17Var;
            yj8Var.Q(v17Var);
        }
    }

    @Override // qz0
    public final void b(pz0 pz0Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yz0 yz0Var = (yz0) obj2;
                yz0Var.a.j(new iz0(yz0Var, this.c, obj, this.d, pz0Var, (byte) 1), 0L);
                break;
            default:
                yz0 yz0Var2 = (yz0) obj2;
                yz0Var2.a.j(new iz0(yz0Var2, this.c, obj, this.d, pz0Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ fz0(yz0 yz0Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = yz0Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ fz0(x17 x17Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = x17Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
