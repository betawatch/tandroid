// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mv9 implements p5c {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public mv9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // p5c, zv7
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                aod aodVar = (aod) obj;
                bod bodVar = aodVar.h;
                if (bodVar != null) {
                    return bodVar;
                }
                bod bodVar2 = new bod(aodVar);
                aodVar.h = bodVar2;
                return bodVar2;
        }
    }

    @Override // p5c
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // p5c
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // p5c
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((y2a) this.c).a0;
        }
    }

    @Override // p5c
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

    @Override // p5c
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                y2a y2aVar = (y2a) this.c;
                return (y2aVar.Y - y2aVar.p0) + ((aod) this.b).b;
        }
    }

    @Override // p5c
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((y2a) this.c).Z + ((aod) this.b).c;
        }
    }

    public mv9(y2a y2aVar, aod aodVar) {
        this.c = y2aVar;
        this.b = aodVar;
    }
}
