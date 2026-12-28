// default package

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class p58 extends yv1 {
    public final /* synthetic */ w7f je;
    public final /* synthetic */ y58 ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p58(y58 y58Var, w7f w7fVar) {
        super(null);
        this.ke = y58Var;
        this.je = w7fVar;
    }

    @Override // yv1, o02
    public final long a() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yv1, mj6
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        bbc bbcVar;
        bbc bbcVar2;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            bbcVar2 = new bbc();
            bbcVar2.geo = messageMedia.geo;
        } else {
            if (!(messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                return;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) messageMedia;
            long j2 = tL_messageMediaVenue.query_id;
            if (j2 == -1 || j2 == -2) {
                bbc bbcVar3 = new bbc();
                bbcVar3.geo = messageMedia.geo;
                TL_stories.TL_geoPointAddress tL_geoPointAddress = tL_messageMediaVenue.geoAddress;
                bbcVar3.address = tL_geoPointAddress;
                if (tL_geoPointAddress != null) {
                    bbcVar3.flags |= 1;
                }
                Utilities.e.b(new wu7(messageMedia, bbcVar3, (byte) 14));
                bbcVar = bbcVar3;
            } else {
                zac zacVar = new zac();
                zacVar.query_id = tL_messageMediaVenue.query_id;
                zacVar.result_id = tL_messageMediaVenue.result_id;
                bbcVar = zacVar;
            }
            bbcVar2 = bbcVar;
        }
        this.je.a(messageMedia, bbcVar2);
    }

    @Override // yv1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return nm.X(this.ke.getContext());
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.ke.m1;
    }

    @Override // yv1, o02
    public final qzc i() {
        return b6f.h(this.currentAccount).f();
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
