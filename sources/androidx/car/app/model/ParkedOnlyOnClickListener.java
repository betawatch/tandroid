package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements hw7 {
    private final hw7 mListener;

    private ParkedOnlyOnClickListener(hw7 hw7Var) {
        this.mListener = hw7Var;
    }

    public static ParkedOnlyOnClickListener create(hw7 hw7Var) {
        Objects.requireNonNull(hw7Var);
        return new ParkedOnlyOnClickListener(hw7Var);
    }

    @Override // hw7
    public void onClick() {
        this.mListener.onClick();
    }
}
