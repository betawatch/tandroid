// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v43 extends x43 {
    public static final v43 c = new v43("", 0);
    public static final v43 d = new v43("", 1);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v43(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override // x43
    /* renamed from: a */
    public final int compareTo(x43 x43Var) {
        switch (this.b) {
            case 0:
                return x43Var != this ? 1 : 0;
            case 1:
                return x43Var != this ? -1 : 0;
            default:
                return super.compareTo(x43Var);
        }
    }

    @Override // x43
    public final void b(StringBuilder sb) {
        switch (this.b) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.a);
                return;
        }
    }

    @Override // x43
    public final void c(StringBuilder sb) {
        switch (this.b) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.a);
                sb.append(')');
                return;
        }
    }

    @Override // x43, java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                return ((x43) obj) == this ? 0 : 1;
            case 1:
                return ((x43) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // x43
    public final Comparable d() {
        switch (this.b) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    @Override // x43
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            default:
                int i = x39.c;
                if (this.a.compareTo(comparable) <= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // x43
    public final int hashCode() {
        switch (this.b) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.a.hashCode();
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.a + "/";
        }
    }
}
