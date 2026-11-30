package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements ut7 {
    private final ut7 mListener;

    private ParkedOnlyOnClickListener(ut7 ut7Var) {
        this.mListener = ut7Var;
    }

    public static ParkedOnlyOnClickListener create(ut7 ut7Var) {
        Objects.requireNonNull(ut7Var);
        return new ParkedOnlyOnClickListener(ut7Var);
    }

    @Override // ut7
    public void onClick() {
        this.mListener.onClick();
    }
}
