package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements xw7 {
    private final xw7 mListener;

    private ParkedOnlyOnClickListener(xw7 xw7Var) {
        this.mListener = xw7Var;
    }

    public static ParkedOnlyOnClickListener create(xw7 xw7Var) {
        Objects.requireNonNull(xw7Var);
        return new ParkedOnlyOnClickListener(xw7Var);
    }

    @Override // xw7
    public void onClick() {
        this.mListener.onClick();
    }
}
