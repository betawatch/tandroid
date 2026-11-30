package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final tt7 mOnClickDelegate;

    private ClickableSpan(ut7 ut7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(ut7Var);
    }

    public static ClickableSpan create(ut7 ut7Var) {
        Objects.requireNonNull(ut7Var);
        return new ClickableSpan(ut7Var);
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

    public tt7 getOnClickDelegate() {
        tt7 tt7Var = this.mOnClickDelegate;
        Objects.requireNonNull(tt7Var);
        return tt7Var;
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
