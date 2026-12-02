package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final gw7 mOnClickDelegate;

    private ClickableSpan(hw7 hw7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(hw7Var);
    }

    public static ClickableSpan create(hw7 hw7Var) {
        Objects.requireNonNull(hw7Var);
        return new ClickableSpan(hw7Var);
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

    public gw7 getOnClickDelegate() {
        gw7 gw7Var = this.mOnClickDelegate;
        Objects.requireNonNull(gw7Var);
        return gw7Var;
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
