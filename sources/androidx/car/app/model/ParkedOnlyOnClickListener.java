package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements o08 {
    private final o08 mListener;

    private ParkedOnlyOnClickListener(o08 o08Var) {
        this.mListener = o08Var;
    }

    public static ParkedOnlyOnClickListener create(o08 o08Var) {
        Objects.requireNonNull(o08Var);
        return new ParkedOnlyOnClickListener(o08Var);
    }

    @Override // o08
    public void onClick() {
        this.mListener.onClick();
    }
}
