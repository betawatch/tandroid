package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
    public interface IPushListenerServiceProvider {
        String getLogTitle();

        int getPushType();

        boolean hasServices();

        void onRequestPushToken();
    }

    private static String getReactedText(String str, Object[] objArr) {
        str.getClass();
        switch (str) {
            case "CHAT_REACT_CONTACT":
                return ue6.a0(null, null, 2131746288, objArr);
            case "REACT_WALLET_TONCONNECT_REQUEST":
                return ue6.a0(null, null, 2131746225, objArr);
            case "CHAT_REACT_POLL_APPEND":
                return ue6.a0(null, null, 2131746277, objArr);
            case "REACT_GEOLIVE":
                return ue6.a0(null, null, 2131746261, objArr);
            case "REACT_GAME_SCORE":
                return ue6.a0(null, null, 2131746263, objArr);
            case "REACT_STORY_HIDDEN":
                return ue6.a0(null, null, 2131746237, objArr);
            case "CHAT_REACT_TODO_DONE":
            case "CHAT_REACT_TODO_APPEND":
                return ue6.a0(null, null, 2131746269, objArr);
            case "REACT_RECURRING_PAY":
                return ue6.a0(null, null, 2131746247, objArr);
            case "REACT_STARGIFT_UPGRADE":
                return ue6.a0(null, null, 2131746240, objArr);
            case "REACT_HIDDEN":
                return ue6.a0(null, null, 2131746256, objArr);
            case "CHAT_REACT_NOTEXT":
                return ue6.a0(null, null, 2131746280, objArr);
            case "CHAT_REACT_GAME_SCORE":
                return ue6.a0(null, null, 2131746285, objArr);
            case "REACT_NOTEXT":
                return ue6.a0(null, null, 2131746254, objArr);
            case "REACT_PHOTO_SECRET":
                return ue6.a0(null, null, 2131746251, objArr);
            case "REACT_WALLPAPER":
                return ue6.a0(null, null, 2131746224, objArr);
            case "CHAT_REACT_INVOICE":
                return ue6.a0(null, null, 2131746281, objArr);
            case "CHAT_REACT_NOTHEME":
            case "CHAT_REACT_THEME":
                return ue6.a0(null, null, 2131746271, objArr);
            case "REACT_CONTACT":
                return ue6.a0(null, null, 2131746266, objArr);
            case "REACT_STARGIFT_PREPAID_UPGRADE":
                return ue6.a0(null, null, 2131746242, objArr);
            case "CHAT_REACT_STICKER":
                return ue6.a0(null, null, 2131746274, objArr);
            case "REACT_SAME_WALLPAPER":
                return ue6.a0(null, null, 2131746245, objArr);
            case "REACT_GRAM_TRANSFER_COMMENT":
                return ue6.a0(null, null, 2131746257, objArr);
            case "REACT_GAME":
                return ue6.a0(null, null, 2131746264, objArr);
            case "REACT_POLL":
                return ue6.a0(null, null, 2131746250, objArr);
            case "REACT_QUIZ":
                return ue6.a0(null, null, 2131746248, objArr);
            case "REACT_TEXT":
                return ue6.a0(null, null, 2131746232, objArr);
            case "REACT_TODO":
                return ue6.a0(null, null, 2131746230, objArr);
            case "REACT_INVOICE":
                return ue6.a0(null, null, 2131746255, objArr);
            case "REACT_SCREENSHOT":
                return ue6.a0(null, null, 2131746244, objArr);
            case "CHAT_REACT_DOC":
                return ue6.a0(null, null, 2131746287, objArr);
            case "CHAT_REACT_GEO":
                return ue6.a0(null, null, 2131746284, objArr);
            case "CHAT_REACT_GIF":
                return ue6.a0(null, null, 2131746282, objArr);
            case "REACT_TODO_DONE":
            case "REACT_TODO_APPEND":
                return ue6.a0(null, null, 2131746229, objArr);
            case "REACT_NOTHEME":
            case "REACT_THEME":
            case "REACT_GIFT_THEME":
                return ue6.a0(null, null, 2131746231, objArr);
            case "REACT_GRAM_TRANSFER":
                return ue6.a0(null, null, 2131746258, objArr);
            case "REACT_STARGIFT_UNPACK_UPGRADE":
                return ue6.a0(null, null, 2131746241, objArr);
            case "REACT_GIFTCODE":
                return ue6.a0(null, null, 2131746259, objArr);
            case "REACT_STICKER":
                return ue6.a0(null, null, 2131746239, objArr);
            case "CHAT_REACT_AUDIO":
                return ue6.a0(null, null, 2131746289, objArr);
            case "CHAT_REACT_PHOTO":
                return ue6.a0(null, null, 2131746279, objArr);
            case "CHAT_REACT_ROUND":
                return ue6.a0(null, null, 2131746275, objArr);
            case "CHAT_REACT_STORY":
                return ue6.a0(null, null, 2131746273, objArr);
            case "CHAT_REACT_VIDEO":
                return ue6.a0(null, null, 2131746268, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return ue6.a0(null, null, 2131747763, objArr);
            case "REACT_UNIQUE_STARGIFT":
                return ue6.a0(null, null, 2131746228, objArr);
            case "REACT_STORY_MENTION":
                return ue6.a0(null, null, 2131746235, objArr);
            case "REACT_GIVEAWAY_STARS":
                return ue6.a0(null, null, 2131747651, objArr);
            case "REACT_GIVEAWAY":
                return ue6.a0(null, null, 2131747651, objArr);
            case "REACT_STARGIFT":
                return ue6.a0(null, null, 2131746243, objArr);
            case "CHAT_REACT_GEOLIVE":
                return ue6.a0(null, null, 2131746283, objArr);
            case "REACT_VIDEO_SECRET":
                return ue6.a0(null, null, 2131746226, objArr);
            case "REACT_SUGGEST_BIRTHDAY":
                return ue6.a0(null, null, 2131746234, objArr);
            case "REACT_PROXIMITY":
                return ue6.a0(null, null, 2131746249, objArr);
            case "REACT_PAID_MEDIA":
                return ue6.a0(null, null, 2131746253, objArr);
            case "REACT_AUDIO":
                return ue6.a0(null, null, 2131746267, objArr);
            case "REACT_PHOTO":
                return ue6.a0(null, null, 2131746252, objArr);
            case "REACT_ROUND":
                return ue6.a0(null, null, 2131746246, objArr);
            case "REACT_STORY":
                return ue6.a0(null, null, 2131746238, objArr);
            case "REACT_VIDEO":
                return ue6.a0(null, null, 2131746227, objArr);
            case "REACT_SUGGEST_USERPIC":
                return ue6.a0(null, null, 2131746233, objArr);
            case "REACT_DOC":
                return ue6.a0(null, null, 2131746265, objArr);
            case "REACT_GEO":
                return ue6.a0(null, null, 2131746262, objArr);
            case "REACT_GIF":
                return ue6.a0(null, null, 2131746260, objArr);
            case "CHAT_REACT_GAME":
                return ue6.a0(null, null, 2131746286, objArr);
            case "CHAT_REACT_POLL":
                return ue6.a0(null, null, 2131746278, objArr);
            case "CHAT_REACT_QUIZ":
                return ue6.a0(null, null, 2131746276, objArr);
            case "CHAT_REACT_TEXT":
                return ue6.a0(null, null, 2131746272, objArr);
            case "CHAT_REACT_TODO":
                return ue6.a0(null, null, 2131746270, objArr);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$2(int i, TLRPC.TL_updates tL_updates) {
        fg7.s1(i).Y3(tL_updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$3(int i) {
        if (dgc.h(i).e() != 0) {
            dgc.h(i).b();
            fg7.s1(i).J3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$4(int i) {
        og6 f = og6.f(i);
        if (f.b.isEmpty()) {
            return;
        }
        f.I = SystemClock.elapsedRealtime() + 65000;
        f.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$5(int i, long j, int i2) {
        fg7.s1(i).y4(i2, j, true);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$6(java.lang.String r86, java.lang.String r87, long r88) {
        /*
            Method dump skipped, instructions count: 10304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.PushListenerController.lambda$processRemoteMessage$6(java.lang.String, java.lang.String, long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$7(String str, String str2, long j) {
        if (r11.a) {
            zd4.b(str + " PRE INIT APP");
        }
        a.v();
        if (r11.a) {
            zd4.b(str + " POST INIT APP");
        }
        Utilities.d.c(new c39(str, str2, j, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        fg7.s1(i).k4(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(String str, int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, wja.g);
        if (str != null) {
            if (wja.h == 0 || wja.i == 0 || (wja.j && TextUtils.equals(wja.f, str))) {
                z = false;
            } else {
                wja.j = false;
                z = true;
            }
            wja.f = str;
            wja.e = i;
            for (int i2 = 0; i2 < 4; i2++) {
                dgc h = dgc.h(i2);
                h.d = false;
                h.u(false);
                if (h.e() != 0) {
                    if (z) {
                        String str2 = i == 2 ? "fcm" : "hcm";
                        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent.time = wja.h;
                        tL_inputAppEvent.type = str2.concat("_token_request");
                        tL_inputAppEvent.peer = 0L;
                        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent);
                        TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent2.time = wja.i;
                        tL_inputAppEvent2.type = str2.concat("_token_response");
                        tL_inputAppEvent2.peer = wja.i - wja.h;
                        tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent2);
                        wja.j = true;
                        wja.x();
                        ConnectionsManager.getInstance(i2).sendRequest(tL_help_saveAppLog, null);
                        z = false;
                    }
                    gl.d3(new zs(i2, i, (Object) str, (byte) 13));
                }
            }
        }
    }

    private static void onDecryptError() {
        for (int i = 0; i < 4; i++) {
            if (dgc.h(i).o()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static void processRemoteMessage(int i, String str, long j) {
        String str2 = i == 2 ? "FCM" : "HCM";
        if (r11.a) {
            zd4.b(str2.concat(" PRE START PROCESSING"));
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        gl.d3(new c39(str2, str, j, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        boolean z = r11.a;
        StringBuilder p = zo8.p("finished ", str2, " service, time = ");
        p.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        zd4.b(p.toString());
    }

    public static void sendRegistrationToServer(int i, String str) {
        Utilities.d.c(new ww7(str, i));
    }
}
