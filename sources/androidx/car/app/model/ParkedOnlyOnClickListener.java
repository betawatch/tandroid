package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements i08 {
    private final i08 mListener;

    private ParkedOnlyOnClickListener(i08 i08Var) {
        this.mListener = i08Var;
    }

    public static ParkedOnlyOnClickListener create(i08 i08Var) {
        Objects.requireNonNull(i08Var);
        return new ParkedOnlyOnClickListener(i08Var);
    }

    @Override // i08
    public void onClick() {
        this.mListener.onClick();
    }
}
