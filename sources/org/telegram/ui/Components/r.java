package org.telegram.ui.Components;

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r {
    public iq4 b;
    public iq4 c;
    public iq4 d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public long j;
    public final iq4[] a = new iq4[4];
    public float k = 1.0f;
    public final ArrayList l = new ArrayList();
    public final Paint m = new Paint(1);
    Path n = new Path();

    public r() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new iq4(i);
        }
    }

    public final void a(float f) {
        this.g = f;
        float f2 = this.e;
        this.h = (f - f2) / 250.0f;
        this.i = (f - f2) / 120.0f;
    }

    public final void b(int i, boolean z) {
        iq4 iq4Var = this.b;
        if (iq4Var == null || iq4Var.i != i) {
            if (VoIPService.getSharedInstance() == null && this.b == null) {
                this.b = this.d;
                return;
            }
            iq4 iq4Var2 = z ? this.b : null;
            this.c = iq4Var2;
            this.b = this.a[i];
            if (iq4Var2 != null) {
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
            jc2 jc2Var = sharedInstance.groupCall;
            if (jc2Var == null) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
                return;
            }
            pwb pwbVar = (pwb) jc2Var.d.f(sharedInstance.getSelfId());
            if ((pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || lc2.w(14, sharedInstance.getChat())) && !sharedInstance.groupCall.b.rtmp_stream) {
                b(sharedInstance.isMicMute() ? 1 : 0, z);
            } else {
                sharedInstance.setMicMute(true, false, false);
                b(3, z);
            }
        }
    }
}
