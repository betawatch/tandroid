package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements x18 {
    private final x18 mListener;

    private ParkedOnlyOnClickListener(x18 x18Var) {
        this.mListener = x18Var;
    }

    public static ParkedOnlyOnClickListener create(x18 x18Var) {
        Objects.requireNonNull(x18Var);
        return new ParkedOnlyOnClickListener(x18Var);
    }

    @Override // x18
    public void onClick() {
        this.mListener.onClick();
    }
}
