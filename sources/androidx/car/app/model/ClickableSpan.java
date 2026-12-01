package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final fw7 mOnClickDelegate;

    private ClickableSpan(gw7 gw7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(gw7Var);
    }

    public static ClickableSpan create(gw7 gw7Var) {
        Objects.requireNonNull(gw7Var);
        return new ClickableSpan(gw7Var);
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

    public fw7 getOnClickDelegate() {
        fw7 fw7Var = this.mOnClickDelegate;
        Objects.requireNonNull(fw7Var);
        return fw7Var;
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
