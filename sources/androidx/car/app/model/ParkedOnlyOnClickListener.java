package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements sz7 {
    private final sz7 mListener;

    private ParkedOnlyOnClickListener(sz7 sz7Var) {
        this.mListener = sz7Var;
    }

    public static ParkedOnlyOnClickListener create(sz7 sz7Var) {
        Objects.requireNonNull(sz7Var);
        return new ParkedOnlyOnClickListener(sz7Var);
    }

    @Override // sz7
    public void onClick() {
        this.mListener.onClick();
    }
}
