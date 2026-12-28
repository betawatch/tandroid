// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v01 implements g11, mx3, nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v01(nx3 nx3Var, int i, int i2, b92 b92Var) {
        this.a = (byte) 2;
        this.b = nx3Var;
        this.c = i;
        this.d = i2;
        this.e = b92Var;
    }

    @Override // mx3
    public final void a(String str) {
        nx3 nx3Var = (nx3) this.b;
        b92 b92Var = (b92) this.e;
        Editable text = nx3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof nn) && !(characterStyle instanceof ea9)) {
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
            text.setSpan(nx3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        lx3 lx3Var = nx3Var.X1;
        if (lx3Var != null) {
            lx3Var.l();
        }
        if (b92Var != null) {
            b92Var.run();
        }
    }

    @Override // nv2
    public final void accept(Object obj) {
        x57 x57Var = (x57) this.b;
        Surface surface = (Surface) this.e;
        ap8 ap8Var = (ap8) obj;
        ((d47) x57Var.a.get()).getClass();
        if (surface == null) {
            ap8Var.Q(null);
            x57Var.n = null;
        } else {
            v57 v57Var = new v57(surface, this.c, this.d);
            x57Var.n = v57Var;
            ap8Var.Q(v57Var);
        }
    }

    @Override // g11
    public final void b(f11 f11Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                o11 o11Var = (o11) obj2;
                o11Var.a.j(new y01(o11Var, this.c, obj, this.d, f11Var, (byte) 1), 0L);
                break;
            default:
                o11 o11Var2 = (o11) obj2;
                o11Var2.a.j(new y01(o11Var2, this.c, obj, this.d, f11Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ v01(o11 o11Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = o11Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ v01(x57 x57Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = x57Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
