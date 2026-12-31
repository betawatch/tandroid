package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final wx7 mOnClickDelegate;

    private ClickableSpan(xx7 xx7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(xx7Var);
    }

    public static ClickableSpan create(xx7 xx7Var) {
        Objects.requireNonNull(xx7Var);
        return new ClickableSpan(xx7Var);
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

    public wx7 getOnClickDelegate() {
        wx7 wx7Var = this.mOnClickDelegate;
        Objects.requireNonNull(wx7Var);
        return wx7Var;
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
