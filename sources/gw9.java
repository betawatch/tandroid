// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gw9 implements aqd {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public gw9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // aqd
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                p8f p8fVar = (p8f) obj;
                q8f q8fVar = p8fVar.h;
                if (q8fVar != null) {
                    return q8fVar;
                }
                q8f q8fVar2 = new q8f(p8fVar);
                p8fVar.h = q8fVar2;
                return q8fVar2;
        }
    }

    @Override // aqd
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // aqd
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // aqd
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((s3a) this.c).a0;
        }
    }

    @Override // aqd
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

    @Override // aqd
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                s3a s3aVar = (s3a) this.c;
                return (s3aVar.Y - s3aVar.p0) + ((p8f) this.b).b;
        }
    }

    @Override // aqd
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((s3a) this.c).Z + ((p8f) this.b).c;
        }
    }

    public gw9(s3a s3aVar, p8f p8fVar) {
        this.c = s3aVar;
        this.b = p8fVar;
    }
}
