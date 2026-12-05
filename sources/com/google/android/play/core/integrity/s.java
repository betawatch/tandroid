package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class s {
    private final rcd a;
    private final rcd b;
    private final rcd c;
    private final rcd d;
    private final rcd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            b8d.i("instance cannot be null");
            throw null;
        }
        uk0 uk0Var = new uk0(context, false);
        this.a = uk0Var;
        adVar = ac.a;
        ncd b = ncd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(uk0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        ncd b2 = ncd.b(new al(uk0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = ncd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
