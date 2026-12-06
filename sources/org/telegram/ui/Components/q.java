package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q {
    public bt4 b;
    public bt4 c;
    public bt4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final bt4[] a = new bt4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public q() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new bt4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        bt4 bt4Var = this.b;
        if (bt4Var == null || bt4Var.i != i) {
            if (VoIPService.getSharedInstance() == null && this.b == null) {
                this.b = this.d;
                return;
            }
            bt4 bt4Var2 = z ? this.b : null;
            this.c = bt4Var2;
            this.b = this.a[i];
            if (bt4Var2 != null) {
                this.k = 0.0f;
            } else {
                this.k = 1.0f;
            }
        }
    }

    public final void c(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int callState = sharedInstance.getCallState();
            if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                b(2, z);
                return;
            }
            qe2 qe2Var = sharedInstance.groupCall;
            if (qe2Var == null) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
                return;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
            if ((groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || se2.w(14, sharedInstance.getChat())) && !sharedInstance.groupCall.b.rtmp_stream) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
            } else {
                sharedInstance.setMicMute(true, false, false);
                b(3, z);
            }
        }
    }
}
