// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class kk9 implements isb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public kk9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // isb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                x7d x7dVar = (x7d) obj;
                y7d y7dVar = x7dVar.h;
                if (y7dVar != null) {
                    return y7dVar;
                }
                y7d y7dVar2 = new y7d(x7dVar);
                x7dVar.h = y7dVar2;
                return y7dVar2;
        }
    }

    @Override // isb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // isb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // isb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((wr9) this.c).X;
        }
    }

    @Override // isb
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

    @Override // isb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                wr9 wr9Var = (wr9) this.c;
                return (wr9Var.V - wr9Var.m0) + ((x7d) this.b).b;
        }
    }

    @Override // isb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((wr9) this.c).W + ((x7d) this.b).c;
        }
    }

    public kk9(wr9 wr9Var, x7d x7dVar) {
        this.c = wr9Var;
        this.b = x7dVar;
    }
}
