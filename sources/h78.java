// default package

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h78 extends yv1 {
    public final /* synthetic */ nbf je;
    public final /* synthetic */ q78 ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h78(q78 q78Var, nbf nbfVar) {
        super(null);
        this.ke = q78Var;
        this.je = nbfVar;
    }

    @Override // yv1, p02
    public final long a() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv1, hk6
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tdc tdcVar;
        tdc tdcVar2;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            tdcVar2 = new tdc();
            tdcVar2.geo = messageMedia.geo;
        } else {
            if (!(messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                return;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) messageMedia;
            long j2 = tL_messageMediaVenue.query_id;
            if (j2 == -1 || j2 == -2) {
                tdc tdcVar3 = new tdc();
                tdcVar3.geo = messageMedia.geo;
                TL_stories.TL_geoPointAddress tL_geoPointAddress = tL_messageMediaVenue.geoAddress;
                tdcVar3.address = tL_geoPointAddress;
                if (tL_geoPointAddress != null) {
                    tdcVar3.flags |= 1;
                }
                Utilities.e.b(new lv7(messageMedia, tdcVar3, (byte) 19));
                tdcVar = tdcVar3;
            } else {
                rdc rdcVar = new rdc();
                rdcVar.query_id = tL_messageMediaVenue.query_id;
                rdcVar.result_id = tL_messageMediaVenue.result_id;
                tdcVar = rdcVar;
            }
            tdcVar2 = tdcVar;
        }
        this.je.a(messageMedia, tdcVar2);
    }

    @Override // yv1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e, zx5
    public final Activity getParentActivity() {
        return nm.X(this.ke.getContext());
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        return this.ke.m1;
    }

    @Override // yv1, p02
    public final k2d i() {
        return t9f.h(this.currentAccount).f();
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
