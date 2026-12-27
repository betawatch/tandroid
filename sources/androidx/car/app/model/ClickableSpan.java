package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final d88 mOnClickDelegate;

    private ClickableSpan(e88 e88Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(e88Var);
    }

    public static ClickableSpan create(e88 e88Var) {
        Objects.requireNonNull(e88Var);
        return new ClickableSpan(e88Var);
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

    public d88 getOnClickDelegate() {
        d88 d88Var = this.mOnClickDelegate;
        Objects.requireNonNull(d88Var);
        return d88Var;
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
