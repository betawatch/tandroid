package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements e08 {
    private final e08 mListener;

    private ParkedOnlyOnClickListener(e08 e08Var) {
        this.mListener = e08Var;
    }

    public static ParkedOnlyOnClickListener create(e08 e08Var) {
        Objects.requireNonNull(e08Var);
        return new ParkedOnlyOnClickListener(e08Var);
    }

    @Override // e08
    public void onClick() {
        this.mListener.onClick();
    }
}
