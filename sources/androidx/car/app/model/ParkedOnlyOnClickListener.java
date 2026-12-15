package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements k08 {
    private final k08 mListener;

    private ParkedOnlyOnClickListener(k08 k08Var) {
        this.mListener = k08Var;
    }

    public static ParkedOnlyOnClickListener create(k08 k08Var) {
        Objects.requireNonNull(k08Var);
        return new ParkedOnlyOnClickListener(k08Var);
    }

    @Override // k08
    public void onClick() {
        this.mListener.onClick();
    }
}
