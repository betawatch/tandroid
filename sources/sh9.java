// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class sh9 implements mpb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public sh9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // mpb, xk7
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                n4d n4dVar = (n4d) obj;
                o4d o4dVar = n4dVar.h;
                if (o4dVar != null) {
                    return o4dVar;
                }
                o4d o4dVar2 = new o4d(n4dVar);
                n4dVar.h = o4dVar2;
                return o4dVar2;
        }
    }

    @Override // mpb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // mpb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // mpb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fp9) this.c).V;
        }
    }

    @Override // mpb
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

    @Override // mpb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                fp9 fp9Var = (fp9) this.c;
                return (fp9Var.T - fp9Var.k0) + ((n4d) this.b).b;
        }
    }

    @Override // mpb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((fp9) this.c).U + ((n4d) this.b).c;
        }
    }

    public sh9(fp9 fp9Var, n4d n4dVar) {
        this.c = fp9Var;
        this.b = n4dVar;
    }
}
