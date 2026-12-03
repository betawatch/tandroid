// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class sw7 implements sb1 {
    public final us4 a;
    public final /* synthetic */ tw7 b;

    public sw7(tw7 tw7Var, us4 us4Var) {
        this.b = tw7Var;
        this.a = us4Var;
    }

    @Override // sb1
    public final void cancel() {
        tw7 tw7Var = this.b;
        ws wsVar = tw7Var.b;
        us4 us4Var = this.a;
        wsVar.remove(us4Var);
        if (pv5.a(tw7Var.c, us4Var)) {
            us4Var.a();
            tw7Var.c = null;
        }
        us4Var.b.remove(this);
        ku4 ku4Var = us4Var.c;
        if (ku4Var != null) {
            ku4Var.invoke();
        }
        us4Var.c = null;
    }
}
