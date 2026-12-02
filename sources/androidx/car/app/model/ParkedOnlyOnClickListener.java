package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements hw7 {
    private final hw7 mListener;

    private ParkedOnlyOnClickListener(hw7 hw7Var) {
        this.mListener = hw7Var;
    }

    public static ParkedOnlyOnClickListener create(hw7 hw7Var) {
        Objects.requireNonNull(hw7Var);
        return new ParkedOnlyOnClickListener(hw7Var);
    }

    @Override // hw7
    public void onClick() {
        this.mListener.onClick();
    }
}
