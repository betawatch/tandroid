package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements h08 {
    private final h08 mListener;

    private ParkedOnlyOnClickListener(h08 h08Var) {
        this.mListener = h08Var;
    }

    public static ParkedOnlyOnClickListener create(h08 h08Var) {
        Objects.requireNonNull(h08Var);
        return new ParkedOnlyOnClickListener(h08Var);
    }

    @Override // h08
    public void onClick() {
        this.mListener.onClick();
    }
}
