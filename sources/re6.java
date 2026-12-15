// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class re6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public re6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || re6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((re6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
