package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final ez7 mOnClickDelegate;

    private ClickableSpan(fz7 fz7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(fz7Var);
    }

    public static ClickableSpan create(fz7 fz7Var) {
        Objects.requireNonNull(fz7Var);
        return new ClickableSpan(fz7Var);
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

    public ez7 getOnClickDelegate() {
        ez7 ez7Var = this.mOnClickDelegate;
        Objects.requireNonNull(ez7Var);
        return ez7Var;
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
