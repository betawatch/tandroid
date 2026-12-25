package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements m78 {
    private final m78 mListener;

    private ParkedOnlyOnClickListener(m78 m78Var) {
        this.mListener = m78Var;
    }

    public static ParkedOnlyOnClickListener create(m78 m78Var) {
        Objects.requireNonNull(m78Var);
        return new ParkedOnlyOnClickListener(m78Var);
    }

    @Override // m78
    public void onClick() {
        this.mListener.onClick();
    }
}
