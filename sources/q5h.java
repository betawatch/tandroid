// default package

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class q5h {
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
            xyb xybVar = ed2Var2 != null ? (xyb) ed2Var2.d.f(sharedInstance.getSelfId()) : null;
            boolean z2 = (xybVar == null || xybVar.raise_hand_rating == 0) ? false : true;
            arrayList2.add(new ma1(new rj8(1, R.drawable.msg_voice_muted, rf6.M0(z2 ? 2131742802 : 2131742698, null), !z2), 100, 0));
        } else if (sharedInstance.isMicMute()) {
            arrayList2.add(new ma1(new rj8(1, R.drawable.msg_voice_muted, rf6.M0(2131742638, null), true), 100, 0));
        } else {
            arrayList2.add(new ma1(new rj8(1, R.drawable.msg_voice_unmuted, rf6.M0(2131742701, null), true), 100, 0));
        }
        int videoState = sharedInstance.getVideoState(false);
        if (videoState == 2) {
            arrayList2.add(new ma1(new rj8(2, R.drawable.pip_camera_on, rf6.M0(2131742645, null), true), 90, 1));
        } else if (a || videoState == 1) {
            arrayList2.add(new ma1(new rj8(2, R.drawable.pip_camera_off, rf6.M0(2131742646, null), a.b.checkSelfPermission("android.permission.CAMERA") == 0 && (!z || ((ed2Var = sharedInstance.groupCall) != null && ed2Var.c()))), 60, 1));
        }
        arrayList2.add(new ma1(new rj8(3, R.drawable.msg_endcall, rf6.M0(z ? 2131742772 : 2131742820, null), true), 80, 2));
        Collections.sort(arrayList2, new wa((byte) 15));
        while (arrayList2.size() > i) {
            of4.w(1, arrayList2);
        }
        Collections.sort(arrayList2, new wa((byte) 16));
        int size = arrayList2.size();
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            arrayList.add(((ma1) obj).a);
        }
    }

    public static void b(int i, boolean z) {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (n21.a) {
                StringBuilder n = loa.n(i, "call pip: action ", ", camera ");
                n.append(sharedInstance.getVideoState(false));
                n.append(", mic muted ");
                n.append(sharedInstance.isMicMute());
                qe4.b(n.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(zhf.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                    return;
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    if (z) {
                        rd5.h1(a.b, null, false, true);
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
