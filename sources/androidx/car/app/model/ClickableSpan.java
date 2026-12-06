package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final my7 mOnClickDelegate;

    private ClickableSpan(ny7 ny7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(ny7Var);
    }

    public static ClickableSpan create(ny7 ny7Var) {
        Objects.requireNonNull(ny7Var);
        return new ClickableSpan(ny7Var);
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

    public my7 getOnClickDelegate() {
        my7 my7Var = this.mOnClickDelegate;
        Objects.requireNonNull(my7Var);
        return my7Var;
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
