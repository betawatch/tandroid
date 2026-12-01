package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                return ve6.a0(null, null, 2131746293, objArr);
            case "REACT_WALLET_TONCONNECT_REQUEST":
                return ve6.a0(null, null, 2131746230, objArr);
            case "CHAT_REACT_POLL_APPEND":
                return ve6.a0(null, null, 2131746282, objArr);
            case "REACT_GEOLIVE":
                return ve6.a0(null, null, 2131746266, objArr);
            case "REACT_GAME_SCORE":
                return ve6.a0(null, null, 2131746268, objArr);
            case "REACT_STORY_HIDDEN":
                return ve6.a0(null, null, 2131746242, objArr);
            case "CHAT_REACT_TODO_DONE":
            case "CHAT_REACT_TODO_APPEND":
                return ve6.a0(null, null, 2131746274, objArr);
            case "REACT_RECURRING_PAY":
                return ve6.a0(null, null, 2131746252, objArr);
            case "REACT_STARGIFT_UPGRADE":
                return ve6.a0(null, null, 2131746245, objArr);
            case "REACT_HIDDEN":
                return ve6.a0(null, null, 2131746261, objArr);
            case "CHAT_REACT_NOTEXT":
                return ve6.a0(null, null, 2131746285, objArr);
            case "CHAT_REACT_GAME_SCORE":
                return ve6.a0(null, null, 2131746290, objArr);
            case "REACT_NOTEXT":
                return ve6.a0(null, null, 2131746259, objArr);
            case "REACT_PHOTO_SECRET":
                return ve6.a0(null, null, 2131746256, objArr);
            case "REACT_WALLPAPER":
                return ve6.a0(null, null, 2131746229, objArr);
            case "CHAT_REACT_INVOICE":
                return ve6.a0(null, null, 2131746286, objArr);
            case "CHAT_REACT_NOTHEME":
            case "CHAT_REACT_THEME":
                return ve6.a0(null, null, 2131746276, objArr);
            case "REACT_CONTACT":
                return ve6.a0(null, null, 2131746271, objArr);
            case "REACT_STARGIFT_PREPAID_UPGRADE":
                return ve6.a0(null, null, 2131746247, objArr);
            case "CHAT_REACT_STICKER":
                return ve6.a0(null, null, 2131746279, objArr);
            case "REACT_SAME_WALLPAPER":
                return ve6.a0(null, null, 2131746250, objArr);
            case "REACT_GRAM_TRANSFER_COMMENT":
                return ve6.a0(null, null, 2131746262, objArr);
            case "REACT_GAME":
                return ve6.a0(null, null, 2131746269, objArr);
            case "REACT_POLL":
                return ve6.a0(null, null, 2131746255, objArr);
            case "REACT_QUIZ":
                return ve6.a0(null, null, 2131746253, objArr);
            case "REACT_TEXT":
                return ve6.a0(null, null, 2131746237, objArr);
            case "REACT_TODO":
                return ve6.a0(null, null, 2131746235, objArr);
            case "REACT_INVOICE":
                return ve6.a0(null, null, 2131746260, objArr);
            case "REACT_SCREENSHOT":
                return ve6.a0(null, null, 2131746249, objArr);
            case "CHAT_REACT_DOC":
                return ve6.a0(null, null, 2131746292, objArr);
            case "CHAT_REACT_GEO":
                return ve6.a0(null, null, 2131746289, objArr);
            case "CHAT_REACT_GIF":
                return ve6.a0(null, null, 2131746287, objArr);
            case "REACT_TODO_DONE":
            case "REACT_TODO_APPEND":
                return ve6.a0(null, null, 2131746234, objArr);
            case "REACT_NOTHEME":
            case "REACT_THEME":
            case "REACT_GIFT_THEME":
                return ve6.a0(null, null, 2131746236, objArr);
            case "REACT_GRAM_TRANSFER":
                return ve6.a0(null, null, 2131746263, objArr);
            case "REACT_STARGIFT_UNPACK_UPGRADE":
                return ve6.a0(null, null, 2131746246, objArr);
            case "REACT_GIFTCODE":
                return ve6.a0(null, null, 2131746264, objArr);
            case "REACT_STICKER":
                return ve6.a0(null, null, 2131746244, objArr);
            case "CHAT_REACT_AUDIO":
                return ve6.a0(null, null, 2131746294, objArr);
            case "CHAT_REACT_PHOTO":
                return ve6.a0(null, null, 2131746284, objArr);
            case "CHAT_REACT_ROUND":
                return ve6.a0(null, null, 2131746280, objArr);
            case "CHAT_REACT_STORY":
                return ve6.a0(null, null, 2131746278, objArr);
            case "CHAT_REACT_VIDEO":
                return ve6.a0(null, null, 2131746273, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return ve6.a0(null, null, 2131747768, objArr);
            case "REACT_UNIQUE_STARGIFT":
                return ve6.a0(null, null, 2131746233, objArr);
            case "REACT_STORY_MENTION":
                return ve6.a0(null, null, 2131746240, objArr);
            case "REACT_GIVEAWAY_STARS":
                return ve6.a0(null, null, 2131747656, objArr);
            case "REACT_GIVEAWAY":
                return ve6.a0(null, null, 2131747656, objArr);
            case "REACT_STARGIFT":
                return ve6.a0(null, null, 2131746248, objArr);
            case "CHAT_REACT_GEOLIVE":
                return ve6.a0(null, null, 2131746288, objArr);
            case "REACT_VIDEO_SECRET":
                return ve6.a0(null, null, 2131746231, objArr);
            case "REACT_SUGGEST_BIRTHDAY":
                return ve6.a0(null, null, 2131746239, objArr);
            case "REACT_PROXIMITY":
                return ve6.a0(null, null, 2131746254, objArr);
            case "REACT_PAID_MEDIA":
                return ve6.a0(null, null, 2131746258, objArr);
            case "REACT_AUDIO":
                return ve6.a0(null, null, 2131746272, objArr);
            case "REACT_PHOTO":
                return ve6.a0(null, null, 2131746257, objArr);
            case "REACT_ROUND":
                return ve6.a0(null, null, 2131746251, objArr);
            case "REACT_STORY":
                return ve6.a0(null, null, 2131746243, objArr);
            case "REACT_VIDEO":
                return ve6.a0(null, null, 2131746232, objArr);
            case "REACT_SUGGEST_USERPIC":
                return ve6.a0(null, null, 2131746238, objArr);
            case "REACT_DOC":
                return ve6.a0(null, null, 2131746270, objArr);
            case "REACT_GEO":
                return ve6.a0(null, null, 2131746267, objArr);
            case "REACT_GIF":
                return ve6.a0(null, null, 2131746265, objArr);
            case "CHAT_REACT_GAME":
                return ve6.a0(null, null, 2131746291, objArr);
            case "CHAT_REACT_POLL":
                return ve6.a0(null, null, 2131746283, objArr);
            case "CHAT_REACT_QUIZ":
                return ve6.a0(null, null, 2131746281, objArr);
            case "CHAT_REACT_TEXT":
                return ve6.a0(null, null, 2131746277, objArr);
            case "CHAT_REACT_TODO":
                return ve6.a0(null, null, 2131746275, objArr);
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
        if (bgc.h(i).e() != 0) {
            bgc.h(i).b();
            fg7.s1(i).J3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$4(int i) {
        pg6 f = pg6.f(i);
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
            ae4.b(str + " PRE INIT APP");
        }
        a.v();
        if (r11.a) {
            ae4.b(str + " POST INIT APP");
        }
        Utilities.d.c(new b39(str, str2, j, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        fg7.s1(i).k4(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(String str, int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, vja.g);
        if (str != null) {
            if (vja.h == 0 || vja.i == 0 || (vja.j && TextUtils.equals(vja.f, str))) {
                z = false;
            } else {
                vja.j = false;
                z = true;
            }
            vja.f = str;
            vja.e = i;
            for (int i2 = 0; i2 < 4; i2++) {
                bgc h = bgc.h(i2);
                h.d = false;
                h.u(false);
                if (h.e() != 0) {
                    if (z) {
                        String str2 = i == 2 ? "fcm" : "hcm";
                        TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent.time = vja.h;
                        tL_inputAppEvent.type = str2.concat("_token_request");
                        tL_inputAppEvent.peer = 0L;
                        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent);
                        TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent2.time = vja.i;
                        tL_inputAppEvent2.type = str2.concat("_token_response");
                        tL_inputAppEvent2.peer = vja.i - vja.h;
                        tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                        tL_help_saveAppLog.events.add(tL_inputAppEvent2);
                        vja.j = true;
                        vja.x();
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
            if (bgc.h(i).o()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static void processRemoteMessage(int i, String str, long j) {
        String str2 = i == 2 ? "FCM" : "HCM";
        if (r11.a) {
            ae4.b(str2.concat(" PRE START PROCESSING"));
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        gl.d3(new b39(str2, str, j, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        boolean z = r11.a;
        StringBuilder p = yo8.p("finished ", str2, " service, time = ");
        p.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        ae4.b(p.toString());
    }

    public static void sendRegistrationToServer(int i, String str) {
        Utilities.d.c(new vw7(str, i));
    }
}
