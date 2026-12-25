// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ra3 extends ta3 {
    public static final ra3 c = new ra3("", 0);
    public static final ra3 d = new ra3("", 1);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ra3(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override // ta3
    /* renamed from: a */
    public final int compareTo(ta3 ta3Var) {
        switch (this.b) {
            case 0:
                return ta3Var != this ? 1 : 0;
            case 1:
                return ta3Var != this ? -1 : 0;
            default:
                return super.compareTo(ta3Var);
        }
    }

    @Override // ta3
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

    @Override // ta3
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

    @Override // ta3, java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                return ((ta3) obj) == this ? 0 : 1;
            case 1:
                return ((ta3) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // ta3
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

    @Override // ta3
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            default:
                int i = gj9.c;
                if (this.a.compareTo(comparable) <= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ta3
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
