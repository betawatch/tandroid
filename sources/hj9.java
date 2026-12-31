// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class hj9 implements kte {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public hj9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // kte
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                kag kagVar = (kag) obj;
                lag lagVar = kagVar.h;
                if (lagVar != null) {
                    return lagVar;
                }
                lag lagVar2 = new lag(kagVar);
                kagVar.h = lagVar2;
                return lagVar2;
        }
    }

    @Override // kte
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // kte
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // kte
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fq9) this.c).a0;
        }
    }

    @Override // kte
    public final CharSequence getText() {
        switch (this.a) {
            case 0:
                StaticLayout staticLayout = (StaticLayout) this.b;
                if (staticLayout != null) {
                    return staticLayout.getText();
                }
                return null;
            default:
                Layout a = a();
                if (a != null) {
                    return a.getText();
                }
                return null;
        }
    }

    @Override // kte
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                fq9 fq9Var = (fq9) this.c;
                return (fq9Var.Y - fq9Var.p0) + ((kag) this.b).b;
        }
    }

    @Override // kte
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fq9) this.c).Z + ((kag) this.b).c;
        }
    }

    public hj9(fq9 fq9Var, kag kagVar) {
        this.c = fq9Var;
        this.b = kagVar;
    }
}
