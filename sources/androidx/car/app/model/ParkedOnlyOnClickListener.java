package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements e88 {
    private final e88 mListener;

    private ParkedOnlyOnClickListener(e88 e88Var) {
        this.mListener = e88Var;
    }

    public static ParkedOnlyOnClickListener create(e88 e88Var) {
        Objects.requireNonNull(e88Var);
        return new ParkedOnlyOnClickListener(e88Var);
    }

    @Override // e88
    public void onClick() {
        this.mListener.onClick();
    }
}
