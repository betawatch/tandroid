// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class uj9 implements orb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public uj9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // orb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                y6d y6dVar = (y6d) obj;
                z6d z6dVar = y6dVar.h;
                if (z6dVar != null) {
                    return z6dVar;
                }
                z6d z6dVar2 = new z6d(y6dVar);
                y6dVar.h = z6dVar2;
                return z6dVar2;
        }
    }

    @Override // orb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // orb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // orb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gr9) this.c).X;
        }
    }

    @Override // orb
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

    @Override // orb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                gr9 gr9Var = (gr9) this.c;
                return (gr9Var.V - gr9Var.m0) + ((y6d) this.b).b;
        }
    }

    @Override // orb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gr9) this.c).W + ((y6d) this.b).c;
        }
    }

    public uj9(gr9 gr9Var, y6d y6dVar) {
        this.c = gr9Var;
        this.b = y6dVar;
    }
}
