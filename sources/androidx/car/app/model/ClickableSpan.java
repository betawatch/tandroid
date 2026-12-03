package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final vw7 mOnClickDelegate;

    private ClickableSpan(ww7 ww7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(ww7Var);
    }

    public static ClickableSpan create(ww7 ww7Var) {
        Objects.requireNonNull(ww7Var);
        return new ClickableSpan(ww7Var);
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

    public vw7 getOnClickDelegate() {
        vw7 vw7Var = this.mOnClickDelegate;
        Objects.requireNonNull(vw7Var);
        return vw7Var;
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
