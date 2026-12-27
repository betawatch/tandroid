package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final g78 mOnClickDelegate;

    private ClickableSpan(h78 h78Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(h78Var);
    }

    public static ClickableSpan create(h78 h78Var) {
        Objects.requireNonNull(h78Var);
        return new ClickableSpan(h78Var);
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

    public g78 getOnClickDelegate() {
        g78 g78Var = this.mOnClickDelegate;
        Objects.requireNonNull(g78Var);
        return g78Var;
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
