// default package

import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.Surface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class c01 implements n01, yv3, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c01(zv3 zv3Var, int i, int i2, b92 b92Var) {
        this.a = (byte) 2;
        this.b = zv3Var;
        this.c = i;
        this.d = i2;
        this.e = b92Var;
    }

    @Override // yv3
    public final void a(String str) {
        zv3 zv3Var = (zv3) this.b;
        b92 b92Var = (b92) this.e;
        Editable text = zv3Var.getText();
        int i = this.c;
        int i2 = this.d;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) text.getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0) {
            for (CharacterStyle characterStyle : characterStyleArr) {
                if (!(characterStyle instanceof om) && !(characterStyle instanceof a79)) {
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
            text.setSpan(zv3Var.C(str), i, i2, 33);
        } catch (Exception unused) {
        }
        xv3 xv3Var = zv3Var.U1;
        if (xv3Var != null) {
            xv3Var.o();
        }
        if (b92Var != null) {
            b92Var.run();
        }
    }

    @Override // kv2
    public final void accept(Object obj) {
        p37 p37Var = (p37) this.b;
        Surface surface = (Surface) this.e;
        ul8 ul8Var = (ul8) obj;
        ((v17) p37Var.a.get()).getClass();
        if (surface == null) {
            ul8Var.Q(null);
            p37Var.n = null;
        } else {
            n37 n37Var = new n37(surface, this.c, this.d);
            p37Var.n = n37Var;
            ul8Var.Q(n37Var);
        }
    }

    @Override // n01
    public final void b(m01 m01Var) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                v01 v01Var = (v01) obj2;
                v01Var.a.j(new f01(v01Var, this.c, obj, this.d, m01Var, (byte) 1), 0L);
                break;
            default:
                v01 v01Var2 = (v01) obj2;
                v01Var2.a.j(new f01(v01Var2, this.c, obj, this.d, m01Var, (byte) 0), 0L);
                break;
        }
    }

    public /* synthetic */ c01(v01 v01Var, int i, Object obj, int i2, byte b) {
        this.a = b;
        this.b = v01Var;
        this.c = i;
        this.e = obj;
        this.d = i2;
    }

    public /* synthetic */ c01(p37 p37Var, Surface surface, int i, int i2) {
        this.a = (byte) 3;
        this.b = p37Var;
        this.e = surface;
        this.c = i;
        this.d = i2;
    }
}
