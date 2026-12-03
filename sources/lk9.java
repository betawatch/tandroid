// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class lk9 implements jsb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public lk9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // jsb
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

    @Override // jsb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // jsb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // jsb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((xr9) this.c).X;
        }
    }

    @Override // jsb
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

    @Override // jsb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                xr9 xr9Var = (xr9) this.c;
                return (xr9Var.V - xr9Var.m0) + ((x7d) this.b).b;
        }
    }

    @Override // jsb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((xr9) this.c).W + ((x7d) this.b).c;
        }
    }

    public lk9(xr9 xr9Var, x7d x7dVar) {
        this.c = xr9Var;
        this.b = x7dVar;
    }
}
