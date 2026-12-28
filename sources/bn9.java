// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bn9 implements mhe {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public bn9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // mhe
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                zyf zyfVar = (zyf) obj;
                azf azfVar = zyfVar.h;
                if (azfVar != null) {
                    return azfVar;
                }
                azf azfVar2 = new azf(zyfVar);
                zyfVar.h = azfVar2;
                return azfVar2;
        }
    }

    @Override // mhe
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // mhe
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // mhe
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ku9) this.c).a0;
        }
    }

    @Override // mhe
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

    @Override // mhe
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                ku9 ku9Var = (ku9) this.c;
                return (ku9Var.Y - ku9Var.p0) + ((zyf) this.b).b;
        }
    }

    @Override // mhe
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ku9) this.c).Z + ((zyf) this.b).c;
        }
    }

    public bn9(ku9 ku9Var, zyf zyfVar) {
        this.c = ku9Var;
        this.b = zyfVar;
    }
}
