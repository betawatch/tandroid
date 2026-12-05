// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class la1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        le2 le2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            le2 le2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = le2Var2 != null ? (TLRPC.GroupCallParticipant) le2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ka1(new vk8(1, R.drawable.msg_voice_muted, ag6.M0(z2 ? 2131742987 : 2131742883, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ka1(new vk8(1, R.drawable.msg_voice_muted, ag6.M0(2131742823, null), true), 100, 0));
        } else {
            arrayList2.add(new ka1(new vk8(1, R.drawable.msg_voice_unmuted, ag6.M0(2131742886, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ka1(new vk8(2, R.drawable.pip_camera_on, ag6.M0(2131742830, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ka1(new vk8(2, R.drawable.pip_camera_off, ag6.M0(2131742831, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((le2Var = sharedInstance.groupCall) != null && le2Var.c()))), 60, 1));
        }
        arrayList2.add(new ka1(new vk8(3, R.drawable.msg_endcall, ag6.M0(z ? 2131742957 : 2131743005, null), true), 80, 2));
        Collections.sort(arrayList2, new ta((byte) 15));
        while (arrayList2.size() > i) {
            tg4.w(1, arrayList2);
        }
        Collections.sort(arrayList2, new ta((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ka1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        le2 le2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (e21.a) {
                StringBuilder l = io9.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                ef4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(nic.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        nd5.g1(a.b, null, false, true);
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
                if (!z || ((le2Var = sharedInstance.groupCall) != null && le2Var.c())) {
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
