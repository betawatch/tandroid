// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o73 extends q73 {
    public static final o73 c = new o73("", 0);
    public static final o73 d = new o73("", 1);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o73(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override // q73
    /* renamed from: a */
    public final int compareTo(q73 q73Var) {
        switch (this.b) {
            case 0:
                return q73Var != this ? 1 : 0;
            case 1:
                return q73Var != this ? -1 : 0;
            default:
                return super.compareTo(q73Var);
        }
    }

    @Override // q73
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

    @Override // q73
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

    @Override // q73, java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                return ((q73) obj) == this ? 0 : 1;
            case 1:
                return ((q73) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // q73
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

    @Override // q73
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            default:
                int i = ab9.c;
                if (this.a.compareTo(comparable) <= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // q73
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
