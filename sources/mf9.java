// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mf9 implements ote {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public mf9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // ote
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                fag fagVar = (fag) obj;
                gag gagVar = fagVar.h;
                if (gagVar != null) {
                    return gagVar;
                }
                gag gagVar2 = new gag(fagVar);
                fagVar.h = gagVar2;
                return gagVar2;
        }
    }

    @Override // ote
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // ote
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // ote
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((yl9) this.c).a0;
        }
    }

    @Override // ote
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

    @Override // ote
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                yl9 yl9Var = (yl9) this.c;
                return (yl9Var.Y - yl9Var.p0) + ((fag) this.b).b;
        }
    }

    @Override // ote
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((yl9) this.c).Z + ((fag) this.b).c;
        }
    }

    public mf9(yl9 yl9Var, fag fagVar) {
        this.c = yl9Var;
        this.b = fagVar;
    }
}
