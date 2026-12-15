package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final h08 mOnClickDelegate;

    private ClickableSpan(i08 i08Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(i08Var);
    }

    public static ClickableSpan create(i08 i08Var) {
        Objects.requireNonNull(i08Var);
        return new ClickableSpan(i08Var);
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

    public h08 getOnClickDelegate() {
        h08 h08Var = this.mOnClickDelegate;
        Objects.requireNonNull(h08Var);
        return h08Var;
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
