// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mk1 extends u51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk1(rx8 rx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = rx8Var;
    }

    @Override // u51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((md2) obj).r2();
                break;
            case 1:
                ((md2) obj).r2();
                break;
            default:
                ((rx8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk1(md2 md2Var, md2 md2Var2, byte b) {
        super(md2Var);
        this.k = b;
        this.l = md2Var2;
    }
}
