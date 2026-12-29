package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements f28 {
    private final f28 mListener;

    private ParkedOnlyOnClickListener(f28 f28Var) {
        this.mListener = f28Var;
    }

    public static ParkedOnlyOnClickListener create(f28 f28Var) {
        Objects.requireNonNull(f28Var);
        return new ParkedOnlyOnClickListener(f28Var);
    }

    @Override // f28
    public void onClick() {
        this.mListener.onClick();
    }
}
