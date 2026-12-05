package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final fy7 mOnClickDelegate;

    private ClickableSpan(gy7 gy7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(gy7Var);
    }

    public static ClickableSpan create(gy7 gy7Var) {
        Objects.requireNonNull(gy7Var);
        return new ClickableSpan(gy7Var);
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

    public fy7 getOnClickDelegate() {
        fy7 fy7Var = this.mOnClickDelegate;
        Objects.requireNonNull(fy7Var);
        return fy7Var;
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
