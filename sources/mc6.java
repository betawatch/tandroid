// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mc6 {
    public final Object a;
    public m41 b = new m41();
    public boolean c;
    public boolean d;

    public mc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mc6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mc6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
