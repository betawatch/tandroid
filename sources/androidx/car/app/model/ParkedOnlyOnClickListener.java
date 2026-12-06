package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements ny7 {
    private final ny7 mListener;

    private ParkedOnlyOnClickListener(ny7 ny7Var) {
        this.mListener = ny7Var;
    }

    public static ParkedOnlyOnClickListener create(ny7 ny7Var) {
        Objects.requireNonNull(ny7Var);
        return new ParkedOnlyOnClickListener(ny7Var);
    }

    @Override // ny7
    public void onClick() {
        this.mListener.onClick();
    }
}
