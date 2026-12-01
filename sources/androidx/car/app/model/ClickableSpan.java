package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
