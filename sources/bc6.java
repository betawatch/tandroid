// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bc6 {
    public final Object a;
    public l41 b = new l41();
    public boolean c;
    public boolean d;

    public bc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bc6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((bc6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
