// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nw7 extends y26 implements lu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tw7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw7(tw7 tw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = tw7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // lu4
    public final Object invoke() {
        vs4 vs4Var;
        byte b = this.b;
        gfc gfcVar = gfc.a;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                tw7Var.a();
                break;
            case 1:
                vs4 vs4Var2 = tw7Var.c;
                if (vs4Var2 == null) {
                    xs xsVar = tw7Var.b;
                    ListIterator listIterator = xsVar.listIterator(xsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            vs4Var = listIterator.previous();
                            if (((vs4) vs4Var).a) {
                            }
                        } else {
                            vs4Var = 0;
                        }
                    }
                    vs4Var2 = vs4Var;
                }
                tw7Var.c = null;
                if (vs4Var2 != null) {
                    vs4Var2.a();
                    break;
                }
                break;
            default:
                tw7Var.a();
                break;
        }
        return gfcVar;
    }
}
