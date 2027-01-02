package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final gv7 mOnClickDelegate;

    private ClickableSpan(hv7 hv7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(hv7Var);
    }

    public static ClickableSpan create(hv7 hv7Var) {
        Objects.requireNonNull(hv7Var);
        return new ClickableSpan(hv7Var);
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

    public gv7 getOnClickDelegate() {
        gv7 gv7Var = this.mOnClickDelegate;
        Objects.requireNonNull(gv7Var);
        return gv7Var;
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
