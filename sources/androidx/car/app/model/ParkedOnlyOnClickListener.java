package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements ww7 {
    private final ww7 mListener;

    private ParkedOnlyOnClickListener(ww7 ww7Var) {
        this.mListener = ww7Var;
    }

    public static ParkedOnlyOnClickListener create(ww7 ww7Var) {
        Objects.requireNonNull(ww7Var);
        return new ParkedOnlyOnClickListener(ww7Var);
    }

    @Override // ww7
    public void onClick() {
        this.mListener.onClick();
    }
}
