// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class n5h {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        jc2 jc2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            jc2 jc2Var2 = sharedInstance.groupCall;
            pwb pwbVar = jc2Var2 != null ? (pwb) jc2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (pwbVar == null || pwbVar.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ga1(new xg8(1, R.drawable.msg_voice_muted, md6.M0(z2 ? 2131742740 : 2131742636, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ga1(new xg8(1, R.drawable.msg_voice_muted, md6.M0(2131742576, null), true), 100, 0));
        } else {
            arrayList2.add(new ga1(new xg8(1, R.drawable.msg_voice_unmuted, md6.M0(2131742639, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ga1(new xg8(2, R.drawable.pip_camera_on, md6.M0(2131742583, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ga1(new xg8(2, R.drawable.pip_camera_off, md6.M0(2131742584, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((jc2Var = sharedInstance.groupCall) != null && jc2Var.c()))), 60, 1));
        }
        arrayList2.add(new ga1(new xg8(3, R.drawable.msg_endcall, md6.M0(z ? 2131742710 : 2131742758, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            vd4.w(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ga1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        jc2 jc2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (i21.a) {
                StringBuilder m = dja.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                xc4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(yhf.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        vb5.h1(a.b, null, false, true);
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
                if (!z || ((jc2Var = sharedInstance.groupCall) != null && jc2Var.c())) {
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
