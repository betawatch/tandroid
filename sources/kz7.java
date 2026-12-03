// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kz7 implements av3 {
    public final /* synthetic */ byte a = 0;
    public String b;

    public kz7(String str) {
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

    public /* synthetic */ kz7() {
    }
}
