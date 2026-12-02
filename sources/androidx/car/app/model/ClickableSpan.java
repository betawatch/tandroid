package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ClickableSpan extends CarSpan {
    private final gw7 mOnClickDelegate;

    private ClickableSpan(hw7 hw7Var) {
        this.mOnClickDelegate = OnClickDelegateImpl.create(hw7Var);
    }

    public static ClickableSpan create(hw7 hw7Var) {
        Objects.requireNonNull(hw7Var);
        return new ClickableSpan(hw7Var);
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

    public gw7 getOnClickDelegate() {
        gw7 gw7Var = this.mOnClickDelegate;
        Objects.requireNonNull(gw7Var);
        return gw7Var;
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
