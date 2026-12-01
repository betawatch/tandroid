package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements gw7 {
    private final gw7 mListener;

    private ParkedOnlyOnClickListener(gw7 gw7Var) {
        this.mListener = gw7Var;
    }

    public static ParkedOnlyOnClickListener create(gw7 gw7Var) {
        Objects.requireNonNull(gw7Var);
        return new ParkedOnlyOnClickListener(gw7Var);
    }

    @Override // gw7
    public void onClick() {
        this.mListener.onClick();
    }
}
