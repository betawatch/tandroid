// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fz0 implements qz0, gu3, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fz0(hu3 hu3Var, int i, int i2, s72 s72Var) {
        this.a = (byte) 2;
        this.b = hu3Var;
        this.c = i;
        this.d = i2;
        this.e = s72Var;
    }

    @Override // gu3
    public final void a(String str) {
        hu3 hu3Var = (hu3) this.b;
        s72 s72Var = (s72) this.e;
        Editable text = hu3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof gm) && !(characterStyle instanceof y39)) {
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
            text.setSpan(hu3Var.B(str), i, i2, 33);
        } catch (Exception unused) {
        }
        fu3 fu3Var = hu3Var.U1;
        if (fu3Var != null) {
            fu3Var.c();
        }
        if (s72Var != null) {
            s72Var.run();
        }
    }

    @Override // xt2
    public final void accept(Object obj) {
        w07 w07Var = (w07) this.b;
        Surface surface = (Surface) this.e;
        qi8 qi8Var = (qi8) obj;
        ((cz6) w07Var.a.get()).getClass();
        if (surface == null) {
            qi8Var.Q(null);
            w07Var.n = null;
        } else {
            u07 u07Var = new u07(surface, this.c, this.d);
            w07Var.n = u07Var;
            qi8Var.Q(u07Var);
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

    public /* synthetic */ fz0(w07 w07Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = w07Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
