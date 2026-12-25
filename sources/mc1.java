// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class mc1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        dh2 dh2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            dh2 dh2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = dh2Var2 != null ? (TLRPC.GroupCallParticipant) dh2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new lc1(new hu8(1, R.drawable.msg_voice_muted, uo6.M0(z2 ? 2131742839 : 2131742735, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new lc1(new hu8(1, R.drawable.msg_voice_muted, uo6.M0(2131742675, null), true), 100, 0));
        } else {
            arrayList2.add(new lc1(new hu8(1, R.drawable.msg_voice_unmuted, uo6.M0(2131742738, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new lc1(new hu8(2, R.drawable.pip_camera_on, uo6.M0(2131742682, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new lc1(new hu8(2, R.drawable.pip_camera_off, uo6.M0(2131742683, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((dh2Var = sharedInstance.groupCall) != null && dh2Var.c()))), 60, 1));
        }
        arrayList2.add(new lc1(new hu8(3, R.drawable.msg_endcall, uo6.M0(z ? 2131742809 : 2131742857, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            pl4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((lc1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        dh2 dh2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (e41.a) {
                StringBuilder l = bxb.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                rk4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(yuc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        ul5.h1(a.b, null, false, true);
                        return;
                    } else {
                        sharedInstance.hangUp();
                        return;
                    }
                }
                return;
            }
            int videoState = sharedInstance.getVideoState(false);
            if (videoState == 2) {
                sharedInstance.setVideoState(false, 0);
                return;
            }
            if (a.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                if (!z || ((dh2Var = sharedInstance.groupCall) != null && dh2Var.c())) {
                    if (videoState == 0) {
                        sharedInstance.createCaptureDevice(false);
                        sharedInstance.requestVideoCall(false);
                    }
                    sharedInstance.setVideoState(false, 2);
                }
            }
        }
    }

    public static long c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0L;
        }
        return (((sharedInstance.getVideoState(false) << 1) + (sharedInstance.isMicMute() ? 1L : 0L)) << 1) + (sharedInstance.mutedByAdmin() ? 1L : 0L);
    }
}
