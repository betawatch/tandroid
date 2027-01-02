// default package

import android.graphics.Rect;
import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rf9 implements ote {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Layout b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rf9(Object obj, Layout layout, int i, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = layout;
        this.c = i;
        this.d = i2;
    }

    @Override // ote
    public final Layout a() {
        byte b = this.a;
        return this.b;
    }

    @Override // ote
    public final Rect c() {
        byte b = this.a;
        return null;
    }

    @Override // ote
    public final CharSequence getPrefix() {
        byte b = this.a;
        return null;
    }

    @Override // ote
    public final int getRow() {
        byte b = this.a;
        return 0;
    }

    @Override // ote
    public final CharSequence getText() {
        oic oicVar;
        rkc rkcVar;
        qrc qrcVar;
        qrc qrcVar2;
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                em0 U0 = ((sf9) ((mi4) obj).e).U0();
                return (U0 == null || (oicVar = U0.b) == null || (rkcVar = oicVar.caption) == null || (qrcVar = rkcVar.text) == null) ? "" : gqg.r(qrcVar, null, true);
            case 1:
                em0 em0Var = ((zf9) obj).f;
                if (em0Var == null) {
                    return "";
                }
                oic oicVar2 = em0Var.b;
                return oicVar2 instanceof ejc ? gqg.r(((ejc) oicVar2).title, null, true) : "";
            default:
                em0 em0Var2 = ((nl9) obj).a;
                if (em0Var2 == null) {
                    return "";
                }
                oic oicVar3 = em0Var2.b;
                return (!(oicVar3 instanceof kkc) || (qrcVar2 = ((kkc) oicVar3).title) == null) ? "" : gqg.r(qrcVar2, null, true);
        }
    }

    @Override // ote
    public final int getX() {
        switch (this.a) {
        }
        return this.c;
    }

    @Override // ote
    public final int getY() {
        switch (this.a) {
        }
        return this.d;
    }
}
