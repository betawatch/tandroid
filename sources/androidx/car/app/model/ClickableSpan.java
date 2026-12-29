package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final e28 mOnClickDelegate;

    private ClickableSpan(f28 f28Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(f28Var);
    }

    public static ClickableSpan create(f28 f28Var) {
        Objects.requireNonNull(f28Var);
        return new ClickableSpan(f28Var);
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

    public e28 getOnClickDelegate() {
        e28 e28Var = this.mOnClickDelegate;
        Objects.requireNonNull(e28Var);
        return e28Var;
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
