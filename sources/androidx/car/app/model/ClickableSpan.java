package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final l78 mOnClickDelegate;

    private ClickableSpan(m78 m78Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(m78Var);
    }

    public static ClickableSpan create(m78 m78Var) {
        Objects.requireNonNull(m78Var);
        return new ClickableSpan(m78Var);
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

    public l78 getOnClickDelegate() {
        l78 l78Var = this.mOnClickDelegate;
        Objects.requireNonNull(l78Var);
        return l78Var;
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
