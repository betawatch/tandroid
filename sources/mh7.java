// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mh7 {
    public long a;
    public long b;

    public static mh7 a(long j, long j2) {
        mh7 mh7Var = new mh7();
        mh7Var.a = j;
        mh7Var.b = j2;
        return mh7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mh7.class == obj.getClass()) {
            mh7 mh7Var = (mh7) obj;
            if (this.a == mh7Var.a && this.b == mh7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        return "TopicKey{dialogId=" + this.a + ", topicId=" + this.b + '}';
    }
}
