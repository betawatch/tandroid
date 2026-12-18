package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements u68 {
    private final u68 mListener;

    private ParkedOnlyOnClickListener(u68 u68Var) {
        this.mListener = u68Var;
    }

    public static ParkedOnlyOnClickListener create(u68 u68Var) {
        Objects.requireNonNull(u68Var);
        return new ParkedOnlyOnClickListener(u68Var);
    }

    @Override // u68
    public void onClick() {
        this.mListener.onClick();
    }
}
