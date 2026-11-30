package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements cv7 {
    private final cv7 mListener;

    private ParkedOnlyOnClickListener(cv7 cv7Var) {
        this.mListener = cv7Var;
    }

    public static ParkedOnlyOnClickListener create(cv7 cv7Var) {
        Objects.requireNonNull(cv7Var);
        return new ParkedOnlyOnClickListener(cv7Var);
    }

    @Override // cv7
    public void onClick() {
        this.mListener.onClick();
    }
}
