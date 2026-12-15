package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final g08 mOnClickDelegate;

    private ClickableSpan(h08 h08Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(h08Var);
    }

    public static ClickableSpan create(h08 h08Var) {
        Objects.requireNonNull(h08Var);
        return new ClickableSpan(h08Var);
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

    public g08 getOnClickDelegate() {
        g08 g08Var = this.mOnClickDelegate;
        Objects.requireNonNull(g08Var);
        return g08Var;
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
