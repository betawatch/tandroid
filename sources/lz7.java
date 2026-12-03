// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lz7 implements bv3 {
    public final /* synthetic */ byte a = 0;
    public String b;

    public lz7(String str) {
        this.b = str;
    }

    @Override // bv3
    public final int a(int i) {
        return -1;
    }

    @Override // bv3
    public final boolean b(int i) {
        return false;
    }

    @Override // bv3
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // bv3
    public final int length() {
        return this.b.length();
    }

    @Override // bv3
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
