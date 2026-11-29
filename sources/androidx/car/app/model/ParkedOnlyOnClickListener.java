package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements eu7 {
    private final eu7 mListener;

    private ParkedOnlyOnClickListener(eu7 eu7Var) {
        this.mListener = eu7Var;
    }

    public static ParkedOnlyOnClickListener create(eu7 eu7Var) {
        Objects.requireNonNull(eu7Var);
        return new ParkedOnlyOnClickListener(eu7Var);
    }

    @Override // eu7
    public void onClick() {
        this.mListener.onClick();
    }
}
