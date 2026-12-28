package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final n08 mOnClickDelegate;

    private ClickableSpan(o08 o08Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(o08Var);
    }

    public static ClickableSpan create(o08 o08Var) {
        Objects.requireNonNull(o08Var);
        return new ClickableSpan(o08Var);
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

    public n08 getOnClickDelegate() {
        n08 n08Var = this.mOnClickDelegate;
        Objects.requireNonNull(n08Var);
        return n08Var;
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
