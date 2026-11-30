package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                return xd6.a0(null, null, 2131746293, objArr);
            case "REACT_WALLET_TONCONNECT_REQUEST":
                return xd6.a0(null, null, 2131746230, objArr);
            case "CHAT_REACT_POLL_APPEND":
                return xd6.a0(null, null, 2131746282, objArr);
            case "REACT_GEOLIVE":
                return xd6.a0(null, null, 2131746266, objArr);
            case "REACT_GAME_SCORE":
                return xd6.a0(null, null, 2131746268, objArr);
            case "REACT_STORY_HIDDEN":
                return xd6.a0(null, null, 2131746242, objArr);
            case "CHAT_REACT_TODO_DONE":
            case "CHAT_REACT_TODO_APPEND":
                return xd6.a0(null, null, 2131746274, objArr);
            case "REACT_RECURRING_PAY":
                return xd6.a0(null, null, 2131746252, objArr);
            case "REACT_STARGIFT_UPGRADE":
                return xd6.a0(null, null, 2131746245, objArr);
            case "REACT_HIDDEN":
                return xd6.a0(null, null, 2131746261, objArr);
            case "CHAT_REACT_NOTEXT":
                return xd6.a0(null, null, 2131746285, objArr);
            case "CHAT_REACT_GAME_SCORE":
                return xd6.a0(null, null, 2131746290, objArr);
            case "REACT_NOTEXT":
                return xd6.a0(null, null, 2131746259, objArr);
            case "REACT_PHOTO_SECRET":
                return xd6.a0(null, null, 2131746256, objArr);
            case "REACT_WALLPAPER":
                return xd6.a0(null, null, 2131746229, objArr);
            case "CHAT_REACT_INVOICE":
                return xd6.a0(null, null, 2131746286, objArr);
            case "CHAT_REACT_NOTHEME":
            case "CHAT_REACT_THEME":
                return xd6.a0(null, null, 2131746276, objArr);
            case "REACT_CONTACT":
                return xd6.a0(null, null, 2131746271, objArr);
            case "REACT_STARGIFT_PREPAID_UPGRADE":
                return xd6.a0(null, null, 2131746247, objArr);
            case "CHAT_REACT_STICKER":
                return xd6.a0(null, null, 2131746279, objArr);
            case "REACT_SAME_WALLPAPER":
                return xd6.a0(null, null, 2131746250, objArr);
            case "REACT_GRAM_TRANSFER_COMMENT":
                return xd6.a0(null, null, 2131746262, objArr);
            case "REACT_GAME":
                return xd6.a0(null, null, 2131746269, objArr);
            case "REACT_POLL":
                return xd6.a0(null, null, 2131746255, objArr);
            case "REACT_QUIZ":
                return xd6.a0(null, null, 2131746253, objArr);
            case "REACT_TEXT":
                return xd6.a0(null, null, 2131746237, objArr);
            case "REACT_TODO":
                return xd6.a0(null, null, 2131746235, objArr);
            case "REACT_INVOICE":
                return xd6.a0(null, null, 2131746260, objArr);
            case "REACT_SCREENSHOT":
                return xd6.a0(null, null, 2131746249, objArr);
            case "CHAT_REACT_DOC":
                return xd6.a0(null, null, 2131746292, objArr);
            case "CHAT_REACT_GEO":
                return xd6.a0(null, null, 2131746289, objArr);
            case "CHAT_REACT_GIF":
                return xd6.a0(null, null, 2131746287, objArr);
            case "REACT_TODO_DONE":
            case "REACT_TODO_APPEND":
                return xd6.a0(null, null, 2131746234, objArr);
            case "REACT_NOTHEME":
            case "REACT_THEME":
            case "REACT_GIFT_THEME":
                return xd6.a0(null, null, 2131746236, objArr);
            case "REACT_GRAM_TRANSFER":
                return xd6.a0(null, null, 2131746263, objArr);
            case "REACT_STARGIFT_UNPACK_UPGRADE":
                return xd6.a0(null, null, 2131746246, objArr);
            case "REACT_GIFTCODE":
                return xd6.a0(null, null, 2131746264, objArr);
            case "REACT_STICKER":
                return xd6.a0(null, null, 2131746244, objArr);
            case "CHAT_REACT_AUDIO":
                return xd6.a0(null, null, 2131746294, objArr);
            case "CHAT_REACT_PHOTO":
                return xd6.a0(null, null, 2131746284, objArr);
            case "CHAT_REACT_ROUND":
                return xd6.a0(null, null, 2131746280, objArr);
            case "CHAT_REACT_STORY":
                return xd6.a0(null, null, 2131746278, objArr);
            case "CHAT_REACT_VIDEO":
                return xd6.a0(null, null, 2131746273, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return xd6.a0(null, null, 2131747768, objArr);
            case "REACT_UNIQUE_STARGIFT":
                return xd6.a0(null, null, 2131746233, objArr);
            case "REACT_STORY_MENTION":
                return xd6.a0(null, null, 2131746240, objArr);
            case "REACT_GIVEAWAY_STARS":
                return xd6.a0(null, null, 2131747656, objArr);
            case "REACT_GIVEAWAY":
                return xd6.a0(null, null, 2131747656, objArr);
            case "REACT_STARGIFT":
                return xd6.a0(null, null, 2131746248, objArr);
            case "CHAT_REACT_GEOLIVE":
                return xd6.a0(null, null, 2131746288, objArr);
            case "REACT_VIDEO_SECRET":
                return xd6.a0(null, null, 2131746231, objArr);
            case "REACT_SUGGEST_BIRTHDAY":
                return xd6.a0(null, null, 2131746239, objArr);
            case "REACT_PROXIMITY":
                return xd6.a0(null, null, 2131746254, objArr);
            case "REACT_PAID_MEDIA":
                return xd6.a0(null, null, 2131746258, objArr);
            case "REACT_AUDIO":
                return xd6.a0(null, null, 2131746272, objArr);
            case "REACT_PHOTO":
                return xd6.a0(null, null, 2131746257, objArr);
            case "REACT_ROUND":
                return xd6.a0(null, null, 2131746251, objArr);
            case "REACT_STORY":
                return xd6.a0(null, null, 2131746243, objArr);
            case "REACT_VIDEO":
                return xd6.a0(null, null, 2131746232, objArr);
            case "REACT_SUGGEST_USERPIC":
                return xd6.a0(null, null, 2131746238, objArr);
            case "REACT_DOC":
                return xd6.a0(null, null, 2131746270, objArr);
            case "REACT_GEO":
                return xd6.a0(null, null, 2131746267, objArr);
            case "REACT_GIF":
                return xd6.a0(null, null, 2131746265, objArr);
            case "CHAT_REACT_GAME":
                return xd6.a0(null, null, 2131746291, objArr);
            case "CHAT_REACT_POLL":
                return xd6.a0(null, null, 2131746283, objArr);
            case "CHAT_REACT_QUIZ":
                return xd6.a0(null, null, 2131746281, objArr);
            case "CHAT_REACT_TEXT":
                return xd6.a0(null, null, 2131746277, objArr);
            case "CHAT_REACT_TODO":
                return xd6.a0(null, null, 2131746275, objArr);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$2(int i, TLRPC.TL_updates tL_updates) {
        ef7.s1(i).Y3(tL_updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$3(int i) {
        if (wec.h(i).e() != 0) {
            wec.h(i).b();
            ef7.s1(i).J3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$4(int i) {
        rf6 f = rf6.f(i);
        if (f.b.isEmpty()) {
            return;
        }
        f.I = SystemClock.elapsedRealtime() + 65000;
        f.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$5(int i, long j, int i2) {
        ef7.s1(i).y4(i2, j, true);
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
        if (g11.a) {
            ed4.b(str + " PRE INIT APP");
        }
        a.v();
        if (g11.a) {
            ed4.b(str + " POST INIT APP");
        }
        Utilities.d.c(new y19(str, str2, j, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        ef7.s1(i).k4(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(String str, int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, qia.g);
        if (str != null) {
            if (qia.h == 0 || qia.i == 0 || (qia.j && TextUtils.equals(qia.f, str))) {
                z = false;
            } else {
                qia.j = false;
                z = true;
            }
            qia.f = str;
            qia.e = i;
            for (int i2 = 0; i2 < 4; i2++) {
                wec h = wec.h(i2);
                h.d = false;
                h.u(false);
                if (h.e() != 0) {
                    if (z) {
                        String str2 = i == 2 ? "fcm" : "hcm";
                        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent.time = qia.h;
                        tL_inputAppEvent.type = str2.concat("_token_request");
                        tL_inputAppEvent.peer = 0L;
                        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent);
                        TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent2.time = qia.i;
                        tL_inputAppEvent2.type = str2.concat("_token_response");
                        tL_inputAppEvent2.peer = qia.i - qia.h;
                        tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent2);
                        qia.j = true;
                        qia.x();
                        ConnectionsManager.getInstance(i2).sendRequest(tL_help_saveAppLog, null);
                        z = false;
                    }
                    hl.d3(new at(i2, i, (Object) str, (byte) 13));
                }
            }
        }
    }

    private static void onDecryptError() {
        for (int i = 0; i < 4; i++) {
            if (wec.h(i).o()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static void processRemoteMessage(int i, String str, long j) {
        String str2 = i == 2 ? "FCM" : "HCM";
        if (g11.a) {
            ed4.b(str2.concat(" PRE START PROCESSING"));
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        hl.d3(new y19(str2, str, j, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        boolean z = g11.a;
        StringBuilder p = tn8.p("finished ", str2, " service, time = ");
        p.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        ed4.b(p.toString());
    }

    public static void sendRegistrationToServer(int i, String str) {
        Utilities.d.c(new rv7(str, i));
    }
}
