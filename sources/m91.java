// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class m91 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            ed2 ed2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = ed2Var2 != null ? (TLRPC.GroupCallParticipant) ed2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new l91(new sh8(1, R.drawable.msg_voice_muted, xd6.M0(z2 ? 2131743038 : 2131742934, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new l91(new sh8(1, R.drawable.msg_voice_muted, xd6.M0(2131742874, null), true), 100, 0));
        } else {
            arrayList2.add(new l91(new sh8(1, R.drawable.msg_voice_unmuted, xd6.M0(2131742937, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new l91(new sh8(2, R.drawable.pip_camera_on, xd6.M0(2131742881, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new l91(new sh8(2, R.drawable.pip_camera_off, xd6.M0(2131742882, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((ed2Var = sharedInstance.groupCall) != null && ed2Var.c()))), 60, 1));
        }
        arrayList2.add(new l91(new sh8(3, R.drawable.msg_endcall, xd6.M0(z ? 2131743008 : 2131743056, null), true), 80, 2));
        Collections.sort(arrayList2, new ta((byte) 15));
        while (arrayList2.size() > i) {
            se4.w(1, arrayList2);
        }
        Collections.sort(arrayList2, new ta((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((l91) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (g11.a) {
                StringBuilder l = jl9.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                ed4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(wec.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        lb5.m1(a.b, null, false, true);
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
                if (!z || ((ed2Var = sharedInstance.groupCall) != null && ed2Var.c())) {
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
