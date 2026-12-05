package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements gy7 {
    private final gy7 mListener;

    private ParkedOnlyOnClickListener(gy7 gy7Var) {
        this.mListener = gy7Var;
    }

    public static ParkedOnlyOnClickListener create(gy7 gy7Var) {
        Objects.requireNonNull(gy7Var);
        return new ParkedOnlyOnClickListener(gy7Var);
    }

    @Override // gy7
    public void onClick() {
        this.mListener.onClick();
    }
}
