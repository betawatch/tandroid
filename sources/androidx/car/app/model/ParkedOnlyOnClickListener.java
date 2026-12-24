package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements j88 {
    private final j88 mListener;

    private ParkedOnlyOnClickListener(j88 j88Var) {
        this.mListener = j88Var;
    }

    public static ParkedOnlyOnClickListener create(j88 j88Var) {
        Objects.requireNonNull(j88Var);
        return new ParkedOnlyOnClickListener(j88Var);
    }

    @Override // j88
    public void onClick() {
        this.mListener.onClick();
    }
}
