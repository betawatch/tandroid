package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final t68 mOnClickDelegate;

    private ClickableSpan(u68 u68Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(u68Var);
    }

    public static ClickableSpan create(u68 u68Var) {
        Objects.requireNonNull(u68Var);
        return new ClickableSpan(u68Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickableSpan)) {
            return false;
        }
        return Boolean.valueOf(this.mOnClickDelegate == null).equals(Boolean.valueOf(((ClickableSpan) obj).mOnClickDelegate == null));
    }

    public t68 getOnClickDelegate() {
        t68 t68Var = this.mOnClickDelegate;
        Objects.requireNonNull(t68Var);
        return t68Var;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mOnClickDelegate == null));
    }

    public String toString() {
        return "[clickable]";
    }

    private ClickableSpan() {
        this.mOnClickDelegate = null;
    }
}
