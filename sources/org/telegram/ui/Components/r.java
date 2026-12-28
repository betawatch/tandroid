package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r {
    public pu4 b;
    public pu4 c;
    public pu4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final pu4[] a = new pu4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public r() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new pu4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        pu4 pu4Var = this.b;
        if (pu4Var == null || pu4Var.i != i) {
            if (VoIPService.getSharedInstance() == null && this.b == null) {
                this.b = this.d;
                return;
            }
            pu4 pu4Var2 = z ? this.b : null;
            this.c = pu4Var2;
            this.b = this.a[i];
            if (pu4Var2 != null) {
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
            ne2 ne2Var = sharedInstance.groupCall;
            if (ne2Var == null) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
                return;
            }
            d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
            if ((d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || pe2.w(14, sharedInstance.getChat())) && !sharedInstance.groupCall.b.rtmp_stream) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
            } else {
                sharedInstance.setMicMute(true, false, false);
                b(3, z);
            }
        }
    }
}
