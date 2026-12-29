// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class uo9 implements ike {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public uo9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // ike
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                t2g t2gVar = (t2g) obj;
                u2g u2gVar = t2gVar.h;
                if (u2gVar != null) {
                    return u2gVar;
                }
                u2g u2gVar2 = new u2g(t2gVar);
                t2gVar.h = u2gVar2;
                return u2gVar2;
        }
    }

    @Override // ike
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // ike
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // ike
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ew9) this.c).a0;
        }
    }

    @Override // ike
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

    @Override // ike
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                ew9 ew9Var = (ew9) this.c;
                return (ew9Var.Y - ew9Var.p0) + ((t2g) this.b).b;
        }
    }

    @Override // ike
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((ew9) this.c).Z + ((t2g) this.b).c;
        }
    }

    public uo9(ew9 ew9Var, t2g t2gVar) {
        this.c = ew9Var;
        this.b = t2gVar;
    }
}
