package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements fz7 {
    private final fz7 mListener;

    private ParkedOnlyOnClickListener(fz7 fz7Var) {
        this.mListener = fz7Var;
    }

    public static ParkedOnlyOnClickListener create(fz7 fz7Var) {
        Objects.requireNonNull(fz7Var);
        return new ParkedOnlyOnClickListener(fz7Var);
    }

    @Override // fz7
    public void onClick() {
        this.mListener.onClick();
    }
}
