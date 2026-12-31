// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oj9 implements kte {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oj9(Object obj, Layout layout, int i, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = layout;
        this.c = i;
        this.d = i2;
    }

    @Override // kte
    public final Layout a() {
        byte b = this.a;
        return this.b;
    }

    @Override // kte
    public final Rect c() {
        byte b = this.a;
        return null;
    }

    @Override // kte
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // kte
    public final int getRow() {
        byte b = this.a;
        return 0;
    }

    @Override // kte
    public final CharSequence getText() {
        wjc wjcVar;
        ylc ylcVar;
        urc urcVar;
        urc urcVar2;
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                hm0 W = ((pj9) ((gk4) obj).e).W();
                return (W == null || (wjcVar = W.b) == null || (ylcVar = wjcVar.caption) == null || (urcVar = ylcVar.text) == null) ? "" : eq9.r(urcVar, null, true);
            case 1:
                hm0 hm0Var = ((vj9) obj).f;
                if (hm0Var == null) {
                    return "";
                }
                wjc wjcVar2 = hm0Var.b;
                return wjcVar2 instanceof mkc ? eq9.r(((mkc) wjcVar2).title, null, true) : "";
            default:
                hm0 hm0Var2 = ((tp9) obj).a;
                if (hm0Var2 == null) {
                    return "";
                }
                wjc wjcVar3 = hm0Var2.b;
                return (!(wjcVar3 instanceof slc) || (urcVar2 = ((slc) wjcVar3).title) == null) ? "" : eq9.r(urcVar2, null, true);
        }
    }

    @Override // kte
    public final int getX() {
        switch (this.a) {
        }
        return this.c;
    }

    @Override // kte
    public final int getY() {
        switch (this.a) {
        }
        return this.d;
    }
}
