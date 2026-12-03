package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
