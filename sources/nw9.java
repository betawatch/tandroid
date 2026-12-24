// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nw9 implements w6c {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public nw9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // w6c, nw7
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                kpd kpdVar = (kpd) obj;
                lpd lpdVar = kpdVar.h;
                if (lpdVar != null) {
                    return lpdVar;
                }
                lpd lpdVar2 = new lpd(kpdVar);
                kpdVar.h = lpdVar2;
                return lpdVar2;
        }
    }

    @Override // w6c
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // w6c
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // w6c
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((z3a) this.c).a0;
        }
    }

    @Override // w6c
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

    @Override // w6c
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                z3a z3aVar = (z3a) this.c;
                return (z3aVar.Y - z3aVar.p0) + ((kpd) this.b).b;
        }
    }

    @Override // w6c
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((z3a) this.c).Z + ((kpd) this.b).c;
        }
    }

    public nw9(z3a z3aVar, kpd kpdVar) {
        this.c = z3aVar;
        this.b = kpdVar;
    }
}
