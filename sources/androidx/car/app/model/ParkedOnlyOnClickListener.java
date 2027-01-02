package androidx.car.app.model;

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements hv7 {
    private final hv7 mListener;

    private ParkedOnlyOnClickListener(hv7 hv7Var) {
        this.mListener = hv7Var;
    }

    public static ParkedOnlyOnClickListener create(hv7 hv7Var) {
        Objects.requireNonNull(hv7Var);
        return new ParkedOnlyOnClickListener(hv7Var);
    }

    @Override // hv7
    public void onClick() {
        this.mListener.onClick();
    }
}
