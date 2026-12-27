// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hv9 implements rod {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public hv9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // rod
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                a7f a7fVar = (a7f) obj;
                b7f b7fVar = a7fVar.h;
                if (b7fVar != null) {
                    return b7fVar;
                }
                b7f b7fVar2 = new b7f(a7fVar);
                a7fVar.h = b7fVar2;
                return b7fVar2;
        }
    }

    @Override // rod
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // rod
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // rod
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((t2a) this.c).a0;
        }
    }

    @Override // rod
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

    @Override // rod
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                t2a t2aVar = (t2a) this.c;
                return (t2aVar.Y - t2aVar.p0) + ((a7f) this.b).b;
        }
    }

    @Override // rod
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((t2a) this.c).Z + ((a7f) this.b).c;
        }
    }

    public hv9(t2a t2aVar, a7f a7fVar) {
        this.c = t2aVar;
        this.b = a7fVar;
    }
}
