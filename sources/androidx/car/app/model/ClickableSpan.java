package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final i88 mOnClickDelegate;

    private ClickableSpan(j88 j88Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(j88Var);
    }

    public static ClickableSpan create(j88 j88Var) {
        Objects.requireNonNull(j88Var);
        return new ClickableSpan(j88Var);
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

    public i88 getOnClickDelegate() {
        i88 i88Var = this.mOnClickDelegate;
        Objects.requireNonNull(i88Var);
        return i88Var;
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
