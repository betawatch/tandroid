package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
