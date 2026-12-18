// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class pb1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        bg2 bg2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            bg2 bg2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = bg2Var2 != null ? (TLRPC.GroupCallParticipant) bg2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ob1(new vt8(1, R.drawable.msg_voice_muted, on6.M0(z2 ? 2131742912 : 2131742808, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ob1(new vt8(1, R.drawable.msg_voice_muted, on6.M0(2131742748, null), true), 100, 0));
        } else {
            arrayList2.add(new ob1(new vt8(1, R.drawable.msg_voice_unmuted, on6.M0(2131742811, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ob1(new vt8(2, R.drawable.pip_camera_on, on6.M0(2131742755, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ob1(new vt8(2, R.drawable.pip_camera_off, on6.M0(2131742756, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((bg2Var = sharedInstance.groupCall) != null && bg2Var.c()))), 60, 1));
        }
        arrayList2.add(new ob1(new vt8(3, R.drawable.msg_endcall, on6.M0(z ? 2131742882 : 2131742930, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            nk4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ob1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        bg2 bg2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (g31.a) {
                StringBuilder m = le9.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                pj4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(ztc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        rk5.g1(a.b, null, false, true);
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
                if (!z || ((bg2Var = sharedInstance.groupCall) != null && bg2Var.c())) {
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
