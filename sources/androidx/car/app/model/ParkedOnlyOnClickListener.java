package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
