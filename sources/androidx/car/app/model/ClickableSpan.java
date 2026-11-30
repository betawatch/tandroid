package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final bv7 mOnClickDelegate;

    private ClickableSpan(cv7 cv7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(cv7Var);
    }

    public static ClickableSpan create(cv7 cv7Var) {
        Objects.requireNonNull(cv7Var);
        return new ClickableSpan(cv7Var);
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

    public bv7 getOnClickDelegate() {
        bv7 bv7Var = this.mOnClickDelegate;
        Objects.requireNonNull(bv7Var);
        return bv7Var;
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
