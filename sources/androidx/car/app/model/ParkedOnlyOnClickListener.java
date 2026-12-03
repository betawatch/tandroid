package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
