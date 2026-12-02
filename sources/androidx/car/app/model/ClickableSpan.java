package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
