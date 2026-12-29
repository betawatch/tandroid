// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ixg {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        oe2 oe2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            oe2 oe2Var2 = sharedInstance.groupCall;
            u3c u3cVar = oe2Var2 != null ? (u3c) oe2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (u3cVar == null || u3cVar.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new bb1(new lo8(1, R.drawable.msg_voice_muted, fj6.M0(z2 ? 2131742804 : 2131742700, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new bb1(new lo8(1, R.drawable.msg_voice_muted, fj6.M0(2131742640, null), true), 100, 0));
        } else {
            arrayList2.add(new bb1(new lo8(1, R.drawable.msg_voice_unmuted, fj6.M0(2131742703, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new bb1(new lo8(2, R.drawable.pip_camera_on, fj6.M0(2131742647, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new bb1(new lo8(2, R.drawable.pip_camera_off, fj6.M0(2131742648, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((oe2Var = sharedInstance.groupCall) != null && oe2Var.c()))), 60, 1));
        }
        arrayList2.add(new bb1(new lo8(3, R.drawable.msg_endcall, fj6.M0(z ? 2131742774 : 2131742822, null), true), 80, 2));
        Collections.sort(arrayList2, new ua((byte) 15));
        while (arrayList2.size() > i) {
            sh4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new ua((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((bb1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        oe2 oe2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z21.a) {
                StringBuilder m = mob.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                ug4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(t9f.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        og5.h1(a.b, null, false, true);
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
                if (!z || ((oe2Var = sharedInstance.groupCall) != null && oe2Var.c())) {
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
