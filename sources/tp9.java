// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class tp9 implements azb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public tp9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // azb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                ufd ufdVar = (ufd) obj;
                vfd vfdVar = ufdVar.h;
                if (vfdVar != null) {
                    return vfdVar;
                }
                vfd vfdVar2 = new vfd(ufdVar);
                ufdVar.h = vfdVar2;
                return vfdVar2;
        }
    }

    @Override // azb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // azb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // azb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((hx9) this.c).X;
        }
    }

    @Override // azb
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

    @Override // azb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                hx9 hx9Var = (hx9) this.c;
                return (hx9Var.V - hx9Var.m0) + ((ufd) this.b).b;
        }
    }

    @Override // azb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((hx9) this.c).W + ((ufd) this.b).c;
        }
    }

    public tp9(hx9 hx9Var, ufd ufdVar) {
        this.c = hx9Var;
        this.b = ufdVar;
    }
}
