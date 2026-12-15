// default package

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class sn9 implements iwb {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final /* synthetic */ Object c;

    public sn9(StaticLayout staticLayout, Rect rect) {
        this.b = staticLayout;
        this.c = rect;
    }

    @Override // iwb
    public final Layout a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return (StaticLayout) obj;
            default:
                ybd ybdVar = (ybd) obj;
                zbd zbdVar = ybdVar.h;
                if (zbdVar != null) {
                    return zbdVar;
                }
                zbd zbdVar2 = new zbd(ybdVar);
                ybdVar.h = zbdVar2;
                return zbdVar2;
        }
    }

    @Override // iwb
    public final Rect c() {
        switch (this.a) {
            case 0:
                return (Rect) this.c;
            default:
                return null;
        }
    }

    @Override // iwb
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // iwb
    public final int getRow() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gv9) this.c).X;
        }
    }

    @Override // iwb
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

    @Override // iwb
    public final int getX() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                gv9 gv9Var = (gv9) this.c;
                return (gv9Var.V - gv9Var.m0) + ((ybd) this.b).b;
        }
    }

    @Override // iwb
    public final int getY() {
        switch (this.a) {
            case 0:
                return 0;
            default:
                return ((gv9) this.c).W + ((ybd) this.b).c;
        }
    }

    public sn9(gv9 gv9Var, ybd ybdVar) {
        this.c = gv9Var;
        this.b = ybdVar;
    }
}
