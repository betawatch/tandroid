package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements xx7 {
    private final xx7 mListener;

    private ParkedOnlyOnClickListener(xx7 xx7Var) {
        this.mListener = xx7Var;
    }

    public static ParkedOnlyOnClickListener create(xx7 xx7Var) {
        Objects.requireNonNull(xx7Var);
        return new ParkedOnlyOnClickListener(xx7Var);
    }

    @Override // xx7
    public void onClick() {
        this.mListener.onClick();
    }
}
