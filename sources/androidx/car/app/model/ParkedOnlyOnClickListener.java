package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
