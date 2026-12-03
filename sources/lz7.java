// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lz7 implements av3 {
    public final /* synthetic */ byte a = 0;
    public String b;

    public lz7(String str) {
        this.b = str;
    }

    @Override // av3
    public final int a(int i) {
        return -1;
    }

    @Override // av3
    public final boolean b(int i) {
        return false;
    }

    @Override // av3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // av3
    public final int length() {
        return this.b.length();
    }

    @Override // av3
    public final CharSequence subSequence(int i, int i2) {
        return this.b.subSequence(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ lz7() {
    }
}
