package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements h78 {
    private final h78 mListener;

    private ParkedOnlyOnClickListener(h78 h78Var) {
        this.mListener = h78Var;
    }

    public static ParkedOnlyOnClickListener create(h78 h78Var) {
        Objects.requireNonNull(h78Var);
        return new ParkedOnlyOnClickListener(h78Var);
    }

    @Override // h78
    public void onClick() {
        this.mListener.onClick();
    }
}
