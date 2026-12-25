package com.google.android.play.core.integrity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class au implements crd {
    private final grd a;
    private final grd b;

    public au(grd grdVar, grd grdVar2) {
        this.a = grdVar;
        this.b = grdVar2;
    }

    @Override // grd
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
