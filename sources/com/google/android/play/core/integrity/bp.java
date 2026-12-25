package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bp implements crd {
    private final grd a;
    private final grd b;
    private final grd c;

    public bp(grd grdVar, grd grdVar2, grd grdVar3, grd grdVar4) {
        this.a = grdVar;
        this.b = grdVar2;
        this.c = grdVar3;
    }

    @Override // grd
    public final /* bridge */ /* synthetic */ Object a() {
        return new bn((Context) this.a.a(), (bsd) this.b.a(), ((au) this.c).a(), new j());
    }
}
