package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                return nd6.a0(null, null, 2131746269, objArr);
            case "REACT_WALLET_TONCONNECT_REQUEST":
                return nd6.a0(null, null, 2131746206, objArr);
            case "CHAT_REACT_POLL_APPEND":
                return nd6.a0(null, null, 2131746258, objArr);
            case "REACT_GEOLIVE":
                return nd6.a0(null, null, 2131746242, objArr);
            case "REACT_GAME_SCORE":
                return nd6.a0(null, null, 2131746244, objArr);
            case "REACT_STORY_HIDDEN":
                return nd6.a0(null, null, 2131746218, objArr);
            case "CHAT_REACT_TODO_DONE":
            case "CHAT_REACT_TODO_APPEND":
                return nd6.a0(null, null, 2131746250, objArr);
            case "REACT_RECURRING_PAY":
                return nd6.a0(null, null, 2131746228, objArr);
            case "REACT_STARGIFT_UPGRADE":
                return nd6.a0(null, null, 2131746221, objArr);
            case "REACT_HIDDEN":
                return nd6.a0(null, null, 2131746237, objArr);
            case "CHAT_REACT_NOTEXT":
                return nd6.a0(null, null, 2131746261, objArr);
            case "CHAT_REACT_GAME_SCORE":
                return nd6.a0(null, null, 2131746266, objArr);
            case "REACT_NOTEXT":
                return nd6.a0(null, null, 2131746235, objArr);
            case "REACT_PHOTO_SECRET":
                return nd6.a0(null, null, 2131746232, objArr);
            case "REACT_WALLPAPER":
                return nd6.a0(null, null, 2131746205, objArr);
            case "CHAT_REACT_INVOICE":
                return nd6.a0(null, null, 2131746262, objArr);
            case "CHAT_REACT_NOTHEME":
            case "CHAT_REACT_THEME":
                return nd6.a0(null, null, 2131746252, objArr);
            case "REACT_CONTACT":
                return nd6.a0(null, null, 2131746247, objArr);
            case "REACT_STARGIFT_PREPAID_UPGRADE":
                return nd6.a0(null, null, 2131746223, objArr);
            case "CHAT_REACT_STICKER":
                return nd6.a0(null, null, 2131746255, objArr);
            case "REACT_SAME_WALLPAPER":
                return nd6.a0(null, null, 2131746226, objArr);
            case "REACT_GRAM_TRANSFER_COMMENT":
                return nd6.a0(null, null, 2131746238, objArr);
            case "REACT_GAME":
                return nd6.a0(null, null, 2131746245, objArr);
            case "REACT_POLL":
                return nd6.a0(null, null, 2131746231, objArr);
            case "REACT_QUIZ":
                return nd6.a0(null, null, 2131746229, objArr);
            case "REACT_TEXT":
                return nd6.a0(null, null, 2131746213, objArr);
            case "REACT_TODO":
                return nd6.a0(null, null, 2131746211, objArr);
            case "REACT_INVOICE":
                return nd6.a0(null, null, 2131746236, objArr);
            case "REACT_SCREENSHOT":
                return nd6.a0(null, null, 2131746225, objArr);
            case "CHAT_REACT_DOC":
                return nd6.a0(null, null, 2131746268, objArr);
            case "CHAT_REACT_GEO":
                return nd6.a0(null, null, 2131746265, objArr);
            case "CHAT_REACT_GIF":
                return nd6.a0(null, null, 2131746263, objArr);
            case "REACT_TODO_DONE":
            case "REACT_TODO_APPEND":
                return nd6.a0(null, null, 2131746210, objArr);
            case "REACT_NOTHEME":
            case "REACT_THEME":
            case "REACT_GIFT_THEME":
                return nd6.a0(null, null, 2131746212, objArr);
            case "REACT_GRAM_TRANSFER":
                return nd6.a0(null, null, 2131746239, objArr);
            case "REACT_STARGIFT_UNPACK_UPGRADE":
                return nd6.a0(null, null, 2131746222, objArr);
            case "REACT_GIFTCODE":
                return nd6.a0(null, null, 2131746240, objArr);
            case "REACT_STICKER":
                return nd6.a0(null, null, 2131746220, objArr);
            case "CHAT_REACT_AUDIO":
                return nd6.a0(null, null, 2131746270, objArr);
            case "CHAT_REACT_PHOTO":
                return nd6.a0(null, null, 2131746260, objArr);
            case "CHAT_REACT_ROUND":
                return nd6.a0(null, null, 2131746256, objArr);
            case "CHAT_REACT_STORY":
                return nd6.a0(null, null, 2131746254, objArr);
            case "CHAT_REACT_VIDEO":
                return nd6.a0(null, null, 2131746249, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return nd6.a0(null, null, 2131747744, objArr);
            case "REACT_UNIQUE_STARGIFT":
                return nd6.a0(null, null, 2131746209, objArr);
            case "REACT_STORY_MENTION":
                return nd6.a0(null, null, 2131746216, objArr);
            case "REACT_GIVEAWAY_STARS":
                return nd6.a0(null, null, 2131747632, objArr);
            case "REACT_GIVEAWAY":
                return nd6.a0(null, null, 2131747632, objArr);
            case "REACT_STARGIFT":
                return nd6.a0(null, null, 2131746224, objArr);
            case "CHAT_REACT_GEOLIVE":
                return nd6.a0(null, null, 2131746264, objArr);
            case "REACT_VIDEO_SECRET":
                return nd6.a0(null, null, 2131746207, objArr);
            case "REACT_SUGGEST_BIRTHDAY":
                return nd6.a0(null, null, 2131746215, objArr);
            case "REACT_PROXIMITY":
                return nd6.a0(null, null, 2131746230, objArr);
            case "REACT_PAID_MEDIA":
                return nd6.a0(null, null, 2131746234, objArr);
            case "REACT_AUDIO":
                return nd6.a0(null, null, 2131746248, objArr);
            case "REACT_PHOTO":
                return nd6.a0(null, null, 2131746233, objArr);
            case "REACT_ROUND":
                return nd6.a0(null, null, 2131746227, objArr);
            case "REACT_STORY":
                return nd6.a0(null, null, 2131746219, objArr);
            case "REACT_VIDEO":
                return nd6.a0(null, null, 2131746208, objArr);
            case "REACT_SUGGEST_USERPIC":
                return nd6.a0(null, null, 2131746214, objArr);
            case "REACT_DOC":
                return nd6.a0(null, null, 2131746246, objArr);
            case "REACT_GEO":
                return nd6.a0(null, null, 2131746243, objArr);
            case "REACT_GIF":
                return nd6.a0(null, null, 2131746241, objArr);
            case "CHAT_REACT_GAME":
                return nd6.a0(null, null, 2131746267, objArr);
            case "CHAT_REACT_POLL":
                return nd6.a0(null, null, 2131746259, objArr);
            case "CHAT_REACT_QUIZ":
                return nd6.a0(null, null, 2131746257, objArr);
            case "CHAT_REACT_TEXT":
                return nd6.a0(null, null, 2131746253, objArr);
            case "CHAT_REACT_TODO":
                return nd6.a0(null, null, 2131746251, objArr);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$2(int i, TLRPC.TL_updates tL_updates) {
        ye7.t1(i).Z3(tL_updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$3(int i) {
        if (aec.h(i).e() != 0) {
            aec.h(i).b();
            ye7.t1(i).K3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$4(int i) {
        hf6 f = hf6.f(i);
        if (f.b.isEmpty()) {
            return;
        }
        f.I = SystemClock.elapsedRealtime() + 65000;
        f.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$5(int i, long j, int i2) {
        ye7.t1(i).z4(i2, j, true);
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
        if (f21.a) {
            fd4.b(str + " PRE INIT APP");
        }
        a.v();
        if (f21.a) {
            fd4.b(str + " POST INIT APP");
        }
        Utilities.d.c(new x09(str, str2, j, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        ye7.t1(i).l4(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(String str, int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, rha.g);
        if (str != null) {
            if (rha.h == 0 || rha.i == 0 || (rha.j && TextUtils.equals(rha.f, str))) {
                z = false;
            } else {
                rha.j = false;
                z = true;
            }
            rha.f = str;
            rha.e = i;
            for (int i2 = 0; i2 < 4; i2++) {
                aec h = aec.h(i2);
                h.d = false;
                h.u(false);
                if (h.e() != 0) {
                    if (z) {
                        String str2 = i == 2 ? "fcm" : "hcm";
                        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent.time = rha.h;
                        tL_inputAppEvent.type = str2.concat("_token_request");
                        tL_inputAppEvent.peer = 0L;
                        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent);
                        TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent2.time = rha.i;
                        tL_inputAppEvent2.type = str2.concat("_token_response");
                        tL_inputAppEvent2.peer = rha.i - rha.h;
                        tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent2);
                        rha.j = true;
                        rha.x();
                        ConnectionsManager.getInstance(i2).sendRequest(tL_help_saveAppLog, null);
                        z = false;
                    }
                    hm.c3(new bu(i2, i, (Object) str, (byte) 13));
                }
            }
        }
    }

    private static void onDecryptError() {
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).o()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static void processRemoteMessage(int i, String str, long j) {
        String str2 = i == 2 ? "FCM" : "HCM";
        if (f21.a) {
            fd4.b(str2.concat(" PRE START PROCESSING"));
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hm.c3(new x09(str2, str, j, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        boolean z = f21.a;
        StringBuilder p = um8.p("finished ", str2, " service, time = ");
        p.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        fd4.b(p.toString());
    }

    public static void sendRegistrationToServer(int i, String str) {
        Utilities.d.c(new tu7(str, i));
    }
}
