package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class bh extends bm {
    final /* synthetic */ Bundle a;
    final /* synthetic */ Activity b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ int d;
    final /* synthetic */ bn e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bn bnVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i) {
        super(bnVar, taskCompletionSource);
        this.a = bundle;
        this.b = activity;
        this.c = taskCompletionSource2;
        this.d = i;
        this.e = bnVar;
    }

    @Override // pdd
    public final void b() {
        ndd nddVar;
        at atVar;
        if (bn.l(this.e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.e;
            ecd ecdVar = bnVar.a;
            bdd bddVar = (bdd) ecdVar.n;
            Bundle bundle = this.a;
            atVar = bnVar.e;
            as a = atVar.a(this.b, this.c, ecdVar);
            zcd zcdVar = (zcd) bddVar;
            zcdVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(zcdVar.c);
            int i = vcd.a;
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a);
            zcdVar.b(obtain, 6);
        } catch (RemoteException e) {
            bn bnVar2 = this.e;
            int i2 = this.d;
            nddVar = bnVar2.b;
            nddVar.a(e, "requestAndShowDialog(%s)", Integer.valueOf(i2));
            this.c.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
