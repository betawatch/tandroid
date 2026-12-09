package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final rz7 mOnClickDelegate;

    private ClickableSpan(sz7 sz7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(sz7Var);
    }

    public static ClickableSpan create(sz7 sz7Var) {
        Objects.requireNonNull(sz7Var);
        return new ClickableSpan(sz7Var);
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

    public rz7 getOnClickDelegate() {
        rz7 rz7Var = this.mOnClickDelegate;
        Objects.requireNonNull(rz7Var);
        return rz7Var;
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
