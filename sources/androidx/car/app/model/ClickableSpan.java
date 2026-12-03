package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final ww7 mOnClickDelegate;

    private ClickableSpan(xw7 xw7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(xw7Var);
    }

    public static ClickableSpan create(xw7 xw7Var) {
        Objects.requireNonNull(xw7Var);
        return new ClickableSpan(xw7Var);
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

    public ww7 getOnClickDelegate() {
        ww7 ww7Var = this.mOnClickDelegate;
        Objects.requireNonNull(ww7Var);
        return ww7Var;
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
