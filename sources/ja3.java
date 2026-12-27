// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ja3 extends la3 {
    public static final ja3 c = new ja3("", 0);
    public static final ja3 d = new ja3("", 1);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja3(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override // la3
    /* renamed from: a */
    public final int compareTo(la3 la3Var) {
        switch (this.b) {
            case 0:
                return la3Var != this ? 1 : 0;
            case 1:
                return la3Var != this ? -1 : 0;
            default:
                return super.compareTo(la3Var);
        }
    }

    @Override // la3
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

    @Override // la3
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

    @Override // la3, java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                return ((la3) obj) == this ? 0 : 1;
            case 1:
                return ((la3) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // la3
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

    @Override // la3
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            default:
                int i = bj9.c;
                if (this.a.compareTo(comparable) <= 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // la3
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
