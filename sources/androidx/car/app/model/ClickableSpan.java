package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final j08 mOnClickDelegate;

    private ClickableSpan(k08 k08Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(k08Var);
    }

    public static ClickableSpan create(k08 k08Var) {
        Objects.requireNonNull(k08Var);
        return new ClickableSpan(k08Var);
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

    public j08 getOnClickDelegate() {
        j08 j08Var = this.mOnClickDelegate;
        Objects.requireNonNull(j08Var);
        return j08Var;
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
