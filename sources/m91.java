// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class m91 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        dd2 dd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || i <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(3);
        int i2 = 0;
        if (z && sharedInstance.mutedByAdmin()) {
            dd2 dd2Var2 = sharedInstance.groupCall;
            TLRPC.GroupCallParticipant groupCallParticipant = dd2Var2 != null ? (TLRPC.GroupCallParticipant) dd2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (groupCallParticipant == null || groupCallParticipant.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new l91(new kg8(1, R.drawable.msg_voice_muted, sc6.M0(z2 ? 2131743038 : 2131742934, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new l91(new kg8(1, R.drawable.msg_voice_muted, sc6.M0(2131742874, null), true), 100, 0));
        } else {
            arrayList2.add(new l91(new kg8(1, R.drawable.msg_voice_unmuted, sc6.M0(2131742937, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new l91(new kg8(2, R.drawable.pip_camera_on, sc6.M0(2131742881, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new l91(new kg8(2, R.drawable.pip_camera_off, sc6.M0(2131742882, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((dd2Var = sharedInstance.groupCall) != null && dd2Var.c()))), 60, 1));
        }
        arrayList2.add(new l91(new kg8(3, R.drawable.msg_endcall, sc6.M0(z ? 2131743008 : 2131743056, null), true), 80, 2));
        Collections.sort(arrayList2, new sa((byte) 15));
        while (arrayList2.size() > i) {
            me4.v(1, arrayList2);
        }
        Collections.sort(arrayList2, new sa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((l91) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        dd2 dd2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (g11.a) {
                StringBuilder m = ck9.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                yc4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(pdc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        ha5.m1(a.b, null, false, true);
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
                if (!z || ((dd2Var = sharedInstance.groupCall) != null && dd2Var.c())) {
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
