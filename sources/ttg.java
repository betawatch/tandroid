// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ttg {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        ne2 ne2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            ne2 ne2Var2 = sharedInstance.groupCall;
            d1c d1cVar = ne2Var2 != null ? (d1c) ne2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (d1cVar == null || d1cVar.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ab1(new tm8(1, R.drawable.msg_voice_muted, ki6.M0(z2 ? 2131742839 : 2131742735, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ab1(new tm8(1, R.drawable.msg_voice_muted, ki6.M0(2131742675, null), true), 100, 0));
        } else {
            arrayList2.add(new ab1(new tm8(1, R.drawable.msg_voice_unmuted, ki6.M0(2131742738, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ab1(new tm8(2, R.drawable.pip_camera_on, ki6.M0(2131742682, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ab1(new tm8(2, R.drawable.pip_camera_off, ki6.M0(2131742683, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((ne2Var = sharedInstance.groupCall) != null && ne2Var.c()))), 60, 1));
        }
        arrayList2.add(new ab1(new tm8(3, R.drawable.msg_endcall, ki6.M0(z ? 2131742809 : 2131742857, null), true), 80, 2));
        Collections.sort(arrayList2, new ua((byte) 15));
        while (arrayList2.size() > i) {
            rh4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new ua((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ab1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        ne2 ne2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (y21.a) {
                StringBuilder m = emb.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                tg4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(b6f.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        mg5.h1(a.b, null, false, true);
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
                if (!z || ((ne2Var = sharedInstance.groupCall) != null && ne2Var.c())) {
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
