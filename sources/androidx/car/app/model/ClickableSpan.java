package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final du7 mOnClickDelegate;

    private ClickableSpan(eu7 eu7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(eu7Var);
    }

    public static ClickableSpan create(eu7 eu7Var) {
        Objects.requireNonNull(eu7Var);
        return new ClickableSpan(eu7Var);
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

    public du7 getOnClickDelegate() {
        du7 du7Var = this.mOnClickDelegate;
        Objects.requireNonNull(du7Var);
        return du7Var;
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
