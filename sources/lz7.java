// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
