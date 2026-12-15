package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final d08 mOnClickDelegate;

    private ClickableSpan(e08 e08Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(e08Var);
    }

    public static ClickableSpan create(e08 e08Var) {
        Objects.requireNonNull(e08Var);
        return new ClickableSpan(e08Var);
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

    public d08 getOnClickDelegate() {
        d08 d08Var = this.mOnClickDelegate;
        Objects.requireNonNull(d08Var);
        return d08Var;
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
