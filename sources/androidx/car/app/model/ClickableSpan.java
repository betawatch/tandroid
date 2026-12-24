package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final w18 mOnClickDelegate;

    private ClickableSpan(x18 x18Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(x18Var);
    }

    public static ClickableSpan create(x18 x18Var) {
        Objects.requireNonNull(x18Var);
        return new ClickableSpan(x18Var);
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

    public w18 getOnClickDelegate() {
        w18 w18Var = this.mOnClickDelegate;
        Objects.requireNonNull(w18Var);
        return w18Var;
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
