// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nw7 extends x26 implements ku4 {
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
    @Override // ku4
    public final Object invoke() {
        us4 us4Var;
        byte b = this.b;
        gfc gfcVar = gfc.a;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                tw7Var.a();
                break;
            case 1:
                us4 us4Var2 = tw7Var.c;
                if (us4Var2 == null) {
                    ws wsVar = tw7Var.b;
                    ListIterator listIterator = wsVar.listIterator(wsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            us4Var = listIterator.previous();
                            if (((us4) us4Var).a) {
                            }
                        } else {
                            us4Var = 0;
                        }
                    }
                    us4Var2 = us4Var;
                }
                tw7Var.c = null;
                if (us4Var2 != null) {
                    us4Var2.a();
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
