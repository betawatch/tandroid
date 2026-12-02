package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
