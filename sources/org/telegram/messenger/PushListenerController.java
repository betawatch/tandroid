package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseBooleanArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_help_saveAppLog;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                return wi6.a0(null, null, 2131746166, objArr);
            case "REACT_WALLET_TONCONNECT_REQUEST":
                return wi6.a0(null, null, 2131746103, objArr);
            case "CHAT_REACT_POLL_APPEND":
                return wi6.a0(null, null, 2131746155, objArr);
            case "REACT_GEOLIVE":
                return wi6.a0(null, null, 2131746139, objArr);
            case "REACT_GAME_SCORE":
                return wi6.a0(null, null, 2131746141, objArr);
            case "REACT_STORY_HIDDEN":
                return wi6.a0(null, null, 2131746115, objArr);
            case "CHAT_REACT_TODO_DONE":
            case "CHAT_REACT_TODO_APPEND":
                return wi6.a0(null, null, 2131746147, objArr);
            case "REACT_RECURRING_PAY":
                return wi6.a0(null, null, 2131746125, objArr);
            case "REACT_STARGIFT_UPGRADE":
                return wi6.a0(null, null, 2131746118, objArr);
            case "REACT_HIDDEN":
                return wi6.a0(null, null, 2131746134, objArr);
            case "CHAT_REACT_NOTEXT":
                return wi6.a0(null, null, 2131746158, objArr);
            case "CHAT_REACT_GAME_SCORE":
                return wi6.a0(null, null, 2131746163, objArr);
            case "REACT_NOTEXT":
                return wi6.a0(null, null, 2131746132, objArr);
            case "REACT_PHOTO_SECRET":
                return wi6.a0(null, null, 2131746129, objArr);
            case "REACT_WALLPAPER":
                return wi6.a0(null, null, 2131746102, objArr);
            case "CHAT_REACT_INVOICE":
                return wi6.a0(null, null, 2131746159, objArr);
            case "CHAT_REACT_NOTHEME":
            case "CHAT_REACT_THEME":
                return wi6.a0(null, null, 2131746149, objArr);
            case "REACT_CONTACT":
                return wi6.a0(null, null, 2131746144, objArr);
            case "REACT_STARGIFT_PREPAID_UPGRADE":
                return wi6.a0(null, null, 2131746120, objArr);
            case "CHAT_REACT_STICKER":
                return wi6.a0(null, null, 2131746152, objArr);
            case "REACT_SAME_WALLPAPER":
                return wi6.a0(null, null, 2131746123, objArr);
            case "REACT_GRAM_TRANSFER_COMMENT":
                return wi6.a0(null, null, 2131746135, objArr);
            case "REACT_GAME":
                return wi6.a0(null, null, 2131746142, objArr);
            case "REACT_POLL":
                return wi6.a0(null, null, 2131746128, objArr);
            case "REACT_QUIZ":
                return wi6.a0(null, null, 2131746126, objArr);
            case "REACT_TEXT":
                return wi6.a0(null, null, 2131746110, objArr);
            case "REACT_TODO":
                return wi6.a0(null, null, 2131746108, objArr);
            case "REACT_INVOICE":
                return wi6.a0(null, null, 2131746133, objArr);
            case "REACT_SCREENSHOT":
                return wi6.a0(null, null, 2131746122, objArr);
            case "CHAT_REACT_DOC":
                return wi6.a0(null, null, 2131746165, objArr);
            case "CHAT_REACT_GEO":
                return wi6.a0(null, null, 2131746162, objArr);
            case "CHAT_REACT_GIF":
                return wi6.a0(null, null, 2131746160, objArr);
            case "REACT_TODO_DONE":
            case "REACT_TODO_APPEND":
                return wi6.a0(null, null, 2131746107, objArr);
            case "REACT_NOTHEME":
            case "REACT_THEME":
            case "REACT_GIFT_THEME":
                return wi6.a0(null, null, 2131746109, objArr);
            case "REACT_GRAM_TRANSFER":
                return wi6.a0(null, null, 2131746136, objArr);
            case "REACT_STARGIFT_UNPACK_UPGRADE":
                return wi6.a0(null, null, 2131746119, objArr);
            case "REACT_GIFTCODE":
                return wi6.a0(null, null, 2131746137, objArr);
            case "REACT_STICKER":
                return wi6.a0(null, null, 2131746117, objArr);
            case "CHAT_REACT_AUDIO":
                return wi6.a0(null, null, 2131746167, objArr);
            case "CHAT_REACT_PHOTO":
                return wi6.a0(null, null, 2131746157, objArr);
            case "CHAT_REACT_ROUND":
                return wi6.a0(null, null, 2131746153, objArr);
            case "CHAT_REACT_STORY":
                return wi6.a0(null, null, 2131746151, objArr);
            case "CHAT_REACT_VIDEO":
                return wi6.a0(null, null, 2131746146, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return wi6.a0(null, null, 2131747642, objArr);
            case "REACT_UNIQUE_STARGIFT":
                return wi6.a0(null, null, 2131746106, objArr);
            case "REACT_STORY_MENTION":
                return wi6.a0(null, null, 2131746113, objArr);
            case "REACT_GIVEAWAY_STARS":
                return wi6.a0(null, null, 2131747530, objArr);
            case "REACT_GIVEAWAY":
                return wi6.a0(null, null, 2131747530, objArr);
            case "REACT_STARGIFT":
                return wi6.a0(null, null, 2131746121, objArr);
            case "CHAT_REACT_GEOLIVE":
                return wi6.a0(null, null, 2131746161, objArr);
            case "REACT_VIDEO_SECRET":
                return wi6.a0(null, null, 2131746104, objArr);
            case "REACT_SUGGEST_BIRTHDAY":
                return wi6.a0(null, null, 2131746112, objArr);
            case "REACT_PROXIMITY":
                return wi6.a0(null, null, 2131746127, objArr);
            case "REACT_PAID_MEDIA":
                return wi6.a0(null, null, 2131746131, objArr);
            case "REACT_AUDIO":
                return wi6.a0(null, null, 2131746145, objArr);
            case "REACT_PHOTO":
                return wi6.a0(null, null, 2131746130, objArr);
            case "REACT_ROUND":
                return wi6.a0(null, null, 2131746124, objArr);
            case "REACT_STORY":
                return wi6.a0(null, null, 2131746116, objArr);
            case "REACT_VIDEO":
                return wi6.a0(null, null, 2131746105, objArr);
            case "REACT_SUGGEST_USERPIC":
                return wi6.a0(null, null, 2131746111, objArr);
            case "REACT_DOC":
                return wi6.a0(null, null, 2131746143, objArr);
            case "REACT_GEO":
                return wi6.a0(null, null, 2131746140, objArr);
            case "REACT_GIF":
                return wi6.a0(null, null, 2131746138, objArr);
            case "CHAT_REACT_GAME":
                return wi6.a0(null, null, 2131746164, objArr);
            case "CHAT_REACT_POLL":
                return wi6.a0(null, null, 2131746156, objArr);
            case "CHAT_REACT_QUIZ":
                return wi6.a0(null, null, 2131746154, objArr);
            case "CHAT_REACT_TEXT":
                return wi6.a0(null, null, 2131746150, objArr);
            case "CHAT_REACT_TODO":
                return wi6.a0(null, null, 2131746148, objArr);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$2(int i, TLRPC.TL_updates tL_updates) {
        pk7.u1(i).b4(tL_updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$3(int i) {
        if (znc.h(i).e() != 0) {
            znc.h(i).b();
            pk7.u1(i).M3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$processRemoteMessage$4(int i) {
        qk6 f = qk6.f(i);
        if (f.b.isEmpty()) {
            return;
        }
        f.I = SystemClock.elapsedRealtime() + 65000;
        f.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$5(int i, long j, int i2) {
        pk7.u1(i).B4(i2, j, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1043:0x22c0, code lost:
    
        if (r5.equals("CHAT_CREATED") != false) goto L990;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1092:0x077b, code lost:
    
        if (en7.a0(r27).n(r12) == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03c6, code lost:
    
        if (r5.equals("MESSAGE_WALLET_TONCONNECT_REQUEST") != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:805:0x1899, code lost:
    
        if (r5.equals("MESSAGE_GRAM_TRANSFER_UNKNOWN") != false) goto L724;
     */
    /* JADX WARN: Code restructure failed: missing block: B:849:0x1aa2, code lost:
    
        if (r5.equals("PHONE_CALL_REQUEST") != false) goto L786;
     */
    /* JADX WARN: Code restructure failed: missing block: B:927:0x1dc2, code lost:
    
        if (r5.equals("CHANNEL_MESSAGE_TEXT") != false) goto L866;
     */
    /* JADX WARN: Code restructure failed: missing block: B:985:0x2036, code lost:
    
        if (r5.equals("MESSAGE_MUTED") != false) goto L933;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x0484: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:1128:0x0484 */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x2548 A[Catch: all -> 0x25d3, TryCatch #8 {all -> 0x25d3, blocks: (B:186:0x2564, B:188:0x2572, B:190:0x257f, B:192:0x2589, B:194:0x259a, B:196:0x259e, B:198:0x25a2, B:199:0x25a9, B:203:0x25c3, B:204:0x25c8, B:209:0x25bb, B:339:0x239e, B:341:0x23a2, B:343:0x23d0, B:345:0x23d8, B:348:0x23e3, B:352:0x23ed, B:355:0x23f7, B:357:0x2400, B:359:0x2409, B:360:0x2410, B:362:0x2418, B:373:0x24aa, B:374:0x24be, B:376:0x24c2, B:378:0x24ca, B:381:0x24d5, B:383:0x24dd, B:386:0x24e6, B:388:0x251e, B:390:0x2522, B:392:0x2526, B:394:0x252a, B:399:0x2534, B:400:0x253c, B:412:0x242e, B:413:0x243c, B:605:0x230c, B:753:0x22c2, B:961:0x1f6d, B:963:0x1f79, B:964:0x1f88, B:965:0x1f9e, B:968:0x2359, B:970:0x235d, B:972:0x1faa, B:974:0x1fb4, B:975:0x1fcb, B:977:0x1fd5, B:978:0x1fec, B:980:0x1ff6, B:981:0x200d, B:983:0x2017, B:984:0x202e, B:986:0x203a, B:988:0x2044, B:989:0x2059, B:991:0x2063, B:992:0x2080, B:994:0x208a, B:995:0x20a3, B:997:0x20ad, B:998:0x20cb, B:1000:0x20d5, B:1001:0x20ee, B:1003:0x20f8, B:1004:0x2111, B:1008:0x211d, B:1010:0x2127, B:1013:0x2153, B:1015:0x215d, B:1016:0x217a, B:1018:0x2184, B:1019:0x219d, B:1021:0x21a7, B:1022:0x21c6, B:1024:0x21d0, B:1025:0x21e7, B:1027:0x21f1, B:1028:0x2208, B:1030:0x2212, B:1031:0x2229, B:1033:0x2233, B:1034:0x225a, B:1036:0x2266, B:1038:0x226a, B:1040:0x2272, B:1041:0x22a1, B:1042:0x22b8, B:1044:0x22db, B:1046:0x22e5, B:1047:0x2302, B:1050:0x233b, B:1052:0x2346, B:1054:0x237d, B:1077:0x2548, B:1079:0x2554), top: B:175:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x07b1 A[Catch: all -> 0x2481, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x2481, blocks: (B:1115:0x0498, B:163:0x04ce, B:166:0x04e8, B:171:0x04f8, B:173:0x0500, B:214:0x053c, B:216:0x054b, B:219:0x056c, B:220:0x059d, B:221:0x057c, B:223:0x0585, B:224:0x0598, B:225:0x058f, B:228:0x05b8, B:232:0x05dc, B:237:0x0602, B:238:0x0615, B:240:0x0618, B:242:0x0624, B:244:0x0645, B:248:0x067a, B:249:0x0692, B:251:0x0695, B:253:0x06a9, B:255:0x06c5, B:261:0x0700, B:265:0x071d, B:267:0x0738, B:269:0x074c, B:270:0x0766, B:277:0x0788, B:282:0x079d, B:284:0x07a3, B:296:0x07ef, B:301:0x080a, B:307:0x0828, B:309:0x0839, B:313:0x084a, B:315:0x084d, B:319:0x0864, B:321:0x0867, B:323:0x086d, B:333:0x094b, B:335:0x0953, B:366:0x2457, B:406:0x2467, B:408:0x2475, B:418:0x0970, B:420:0x0978, B:422:0x0997, B:424:0x099f, B:428:0x09c6, B:430:0x09ce, B:431:0x09e5, B:433:0x09ed, B:434:0x0a14, B:437:0x0a1e, B:441:0x0a39, B:442:0x0a58, B:443:0x0a71, B:445:0x0a79, B:446:0x0a92, B:448:0x0a98, B:450:0x0aa1, B:457:0x0aab, B:459:0x0ab3, B:460:0x0ae2, B:462:0x0aea, B:465:0x0b17, B:467:0x0b1f, B:468:0x0b32, B:470:0x0b3a, B:471:0x0b57, B:473:0x0b5f, B:474:0x0b7c, B:476:0x0b84, B:477:0x0b9b, B:479:0x0ba3, B:480:0x0bc0, B:482:0x0bc8, B:483:0x0be5, B:485:0x0bed, B:486:0x0c0a, B:488:0x0c12, B:489:0x0c39, B:491:0x0c41, B:492:0x0c68, B:495:0x0c72, B:497:0x0c7a, B:498:0x0c9d, B:500:0x0ca5, B:501:0x0cbd, B:503:0x0cc5, B:504:0x0cee, B:506:0x0cf6, B:507:0x0d1d, B:509:0x0d25, B:510:0x0d54, B:512:0x0d5c, B:513:0x0d73, B:515:0x0d7b, B:516:0x0d92, B:518:0x0d9a, B:519:0x0db1, B:521:0x0db9, B:522:0x0dd0, B:524:0x0dd8, B:525:0x0dfd, B:527:0x0e05, B:528:0x0e1c, B:530:0x0e24, B:531:0x0e53, B:533:0x0e5b, B:534:0x0e77, B:538:0x0e81, B:540:0x0e8b, B:543:0x0eab, B:545:0x0eb3, B:546:0x0ed0, B:548:0x0ed8, B:549:0x0ef1, B:552:0x0efb, B:554:0x0f16, B:555:0x0f2f, B:556:0x0f42, B:558:0x0f4a, B:559:0x0f65, B:562:0x1dc4, B:563:0x0f6f, B:565:0x0f77, B:566:0x0f95, B:568:0x0f9d, B:569:0x0fb8, B:571:0x0fc0, B:572:0x0fdd, B:574:0x0fe5, B:575:0x100e, B:577:0x1016, B:578:0x103d, B:580:0x1045, B:581:0x104e, B:583:0x1056, B:584:0x1077, B:586:0x107f, B:587:0x10a0, B:589:0x10a8, B:590:0x10ce, B:592:0x10d6, B:593:0x10f7, B:595:0x10ff, B:596:0x1122, B:598:0x112a, B:599:0x115b, B:601:0x1163, B:602:0x1192, B:606:0x119e, B:609:0x11a8, B:612:0x11c2, B:613:0x11d8, B:614:0x11e8, B:616:0x11f0, B:617:0x1214, B:619:0x121c, B:620:0x123b, B:624:0x1245, B:626:0x124f, B:629:0x1273, B:631:0x127b, B:632:0x1298, B:634:0x12a0, B:635:0x12bb, B:638:0x12c5, B:640:0x12e0, B:641:0x12f9, B:642:0x130c, B:645:0x1316, B:647:0x1331, B:648:0x134a, B:649:0x135d, B:652:0x1367, B:654:0x1382, B:655:0x139b, B:656:0x13ae, B:659:0x13b8, B:661:0x13d3, B:662:0x13ec, B:663:0x13ff, B:665:0x1407, B:666:0x141f, B:669:0x189b, B:671:0x18a9, B:678:0x18c6, B:685:0x1429, B:687:0x1431, B:688:0x144b, B:690:0x1453, B:691:0x146c, B:693:0x1474, B:694:0x149f, B:697:0x14a9, B:699:0x14b1, B:700:0x14c8, B:702:0x14d0, B:703:0x14e7, B:705:0x14ef, B:706:0x1506, B:708:0x150e, B:709:0x1525, B:711:0x152d, B:712:0x1546, B:714:0x154e, B:715:0x1565, B:717:0x156d, B:719:0x1571, B:721:0x1579, B:722:0x15b0, B:723:0x15e3, B:725:0x15eb, B:726:0x15fc, B:728:0x1604, B:729:0x1621, B:731:0x1629, B:732:0x1646, B:734:0x164e, B:735:0x166b, B:737:0x1673, B:738:0x1692, B:740:0x169a, B:741:0x16bc, B:744:0x16c6, B:746:0x16ce, B:747:0x16e7, B:749:0x16ef, B:750:0x1700, B:754:0x170c, B:757:0x1716, B:759:0x171e, B:760:0x173a, B:762:0x1742, B:766:0x1756, B:767:0x1753, B:768:0x176a, B:770:0x1772, B:771:0x1783, B:773:0x178b, B:774:0x179d, B:777:0x17a7, B:780:0x17b1, B:782:0x17b9, B:783:0x17dc, B:786:0x17e6, B:788:0x17ee, B:789:0x1805, B:791:0x180d, B:792:0x1827, B:794:0x182f, B:795:0x1846, B:797:0x184e, B:798:0x1867, B:801:0x1871, B:803:0x1879, B:804:0x1893, B:806:0x18e2, B:809:0x18ec, B:812:0x1906, B:813:0x191c, B:814:0x192c, B:817:0x1936, B:820:0x1950, B:821:0x1966, B:822:0x1976, B:825:0x1980, B:827:0x199b, B:828:0x19b4, B:829:0x19c7, B:832:0x19d1, B:835:0x19eb, B:836:0x1a01, B:837:0x1a11, B:839:0x1a1b, B:841:0x1a1f, B:843:0x1a27, B:844:0x1a56, B:845:0x1a6d, B:847:0x1a75, B:848:0x1a9c, B:850:0x1aa8, B:853:0x1ab2, B:855:0x1ab6, B:857:0x1abe, B:858:0x1ad5, B:860:0x1aea, B:862:0x1aee, B:864:0x1af6, B:865:0x1b13, B:866:0x1b2c, B:868:0x1b30, B:870:0x1b38, B:871:0x1b4f, B:872:0x1b62, B:874:0x1b68, B:875:0x1b84, B:877:0x1b8c, B:878:0x1ba3, B:881:0x1bad, B:884:0x1bc7, B:885:0x1be3, B:886:0x1bf9, B:889:0x1c03, B:891:0x1c1e, B:892:0x1c3d, B:893:0x1c56, B:896:0x1c60, B:899:0x1c7a, B:900:0x1c96, B:901:0x1cac, B:904:0x1cb6, B:907:0x1cd0, B:908:0x1cec, B:909:0x1d02, B:912:0x1d0c, B:915:0x1d26, B:916:0x1d3c, B:917:0x1d4c, B:919:0x1d54, B:920:0x1d77, B:922:0x1d7f, B:923:0x1d99, B:925:0x1da1, B:926:0x1dbc, B:928:0x1dde, B:930:0x1de6, B:931:0x1e05, B:933:0x1e0d, B:934:0x1e27, B:936:0x1e2f, B:937:0x1e56, B:939:0x1e5e, B:940:0x1e8b, B:942:0x1e93, B:943:0x1eba, B:946:0x1ec4, B:949:0x1edd, B:950:0x1ef2, B:951:0x1f01, B:953:0x1f09, B:954:0x1f36, B:956:0x1f3e, B:1059:0x0892, B:1082:0x07b1, B:1091:0x0773, B:1096:0x070b), top: B:1114:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:1085:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:1086:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:1089:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:1105:0x25f4  */
    /* JADX WARN: Removed duplicated region for block: B:1108:0x260b  */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x2604  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0412 A[Catch: all -> 0x0449, TRY_ENTER, TryCatch #6 {all -> 0x0449, blocks: (B:58:0x01ca, B:60:0x01ce, B:61:0x01e2, B:66:0x01ee, B:69:0x020b, B:71:0x0216, B:77:0x023e, B:79:0x0246, B:81:0x0258, B:84:0x03c8, B:87:0x03d4, B:88:0x03dd, B:91:0x0260, B:93:0x0268, B:95:0x02ae, B:97:0x02b6, B:99:0x02bc, B:101:0x02c9, B:105:0x02d5, B:107:0x02e1, B:109:0x032a, B:112:0x0333, B:116:0x034f, B:122:0x037d, B:124:0x0385, B:126:0x039b, B:128:0x03a1, B:130:0x03c0, B:134:0x03fc, B:138:0x0412, B:140:0x0416, B:141:0x042a, B:146:0x043a), top: B:56:0x01c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0430 A[Catch: all -> 0x25df, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x25df, blocks: (B:55:0x01c0, B:63:0x01e8, B:67:0x0203, B:73:0x022d, B:132:0x03f4, B:136:0x040c, B:143:0x0430), top: B:54:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x071d A[Catch: all -> 0x2481, TRY_ENTER, TryCatch #0 {all -> 0x2481, blocks: (B:1115:0x0498, B:163:0x04ce, B:166:0x04e8, B:171:0x04f8, B:173:0x0500, B:214:0x053c, B:216:0x054b, B:219:0x056c, B:220:0x059d, B:221:0x057c, B:223:0x0585, B:224:0x0598, B:225:0x058f, B:228:0x05b8, B:232:0x05dc, B:237:0x0602, B:238:0x0615, B:240:0x0618, B:242:0x0624, B:244:0x0645, B:248:0x067a, B:249:0x0692, B:251:0x0695, B:253:0x06a9, B:255:0x06c5, B:261:0x0700, B:265:0x071d, B:267:0x0738, B:269:0x074c, B:270:0x0766, B:277:0x0788, B:282:0x079d, B:284:0x07a3, B:296:0x07ef, B:301:0x080a, B:307:0x0828, B:309:0x0839, B:313:0x084a, B:315:0x084d, B:319:0x0864, B:321:0x0867, B:323:0x086d, B:333:0x094b, B:335:0x0953, B:366:0x2457, B:406:0x2467, B:408:0x2475, B:418:0x0970, B:420:0x0978, B:422:0x0997, B:424:0x099f, B:428:0x09c6, B:430:0x09ce, B:431:0x09e5, B:433:0x09ed, B:434:0x0a14, B:437:0x0a1e, B:441:0x0a39, B:442:0x0a58, B:443:0x0a71, B:445:0x0a79, B:446:0x0a92, B:448:0x0a98, B:450:0x0aa1, B:457:0x0aab, B:459:0x0ab3, B:460:0x0ae2, B:462:0x0aea, B:465:0x0b17, B:467:0x0b1f, B:468:0x0b32, B:470:0x0b3a, B:471:0x0b57, B:473:0x0b5f, B:474:0x0b7c, B:476:0x0b84, B:477:0x0b9b, B:479:0x0ba3, B:480:0x0bc0, B:482:0x0bc8, B:483:0x0be5, B:485:0x0bed, B:486:0x0c0a, B:488:0x0c12, B:489:0x0c39, B:491:0x0c41, B:492:0x0c68, B:495:0x0c72, B:497:0x0c7a, B:498:0x0c9d, B:500:0x0ca5, B:501:0x0cbd, B:503:0x0cc5, B:504:0x0cee, B:506:0x0cf6, B:507:0x0d1d, B:509:0x0d25, B:510:0x0d54, B:512:0x0d5c, B:513:0x0d73, B:515:0x0d7b, B:516:0x0d92, B:518:0x0d9a, B:519:0x0db1, B:521:0x0db9, B:522:0x0dd0, B:524:0x0dd8, B:525:0x0dfd, B:527:0x0e05, B:528:0x0e1c, B:530:0x0e24, B:531:0x0e53, B:533:0x0e5b, B:534:0x0e77, B:538:0x0e81, B:540:0x0e8b, B:543:0x0eab, B:545:0x0eb3, B:546:0x0ed0, B:548:0x0ed8, B:549:0x0ef1, B:552:0x0efb, B:554:0x0f16, B:555:0x0f2f, B:556:0x0f42, B:558:0x0f4a, B:559:0x0f65, B:562:0x1dc4, B:563:0x0f6f, B:565:0x0f77, B:566:0x0f95, B:568:0x0f9d, B:569:0x0fb8, B:571:0x0fc0, B:572:0x0fdd, B:574:0x0fe5, B:575:0x100e, B:577:0x1016, B:578:0x103d, B:580:0x1045, B:581:0x104e, B:583:0x1056, B:584:0x1077, B:586:0x107f, B:587:0x10a0, B:589:0x10a8, B:590:0x10ce, B:592:0x10d6, B:593:0x10f7, B:595:0x10ff, B:596:0x1122, B:598:0x112a, B:599:0x115b, B:601:0x1163, B:602:0x1192, B:606:0x119e, B:609:0x11a8, B:612:0x11c2, B:613:0x11d8, B:614:0x11e8, B:616:0x11f0, B:617:0x1214, B:619:0x121c, B:620:0x123b, B:624:0x1245, B:626:0x124f, B:629:0x1273, B:631:0x127b, B:632:0x1298, B:634:0x12a0, B:635:0x12bb, B:638:0x12c5, B:640:0x12e0, B:641:0x12f9, B:642:0x130c, B:645:0x1316, B:647:0x1331, B:648:0x134a, B:649:0x135d, B:652:0x1367, B:654:0x1382, B:655:0x139b, B:656:0x13ae, B:659:0x13b8, B:661:0x13d3, B:662:0x13ec, B:663:0x13ff, B:665:0x1407, B:666:0x141f, B:669:0x189b, B:671:0x18a9, B:678:0x18c6, B:685:0x1429, B:687:0x1431, B:688:0x144b, B:690:0x1453, B:691:0x146c, B:693:0x1474, B:694:0x149f, B:697:0x14a9, B:699:0x14b1, B:700:0x14c8, B:702:0x14d0, B:703:0x14e7, B:705:0x14ef, B:706:0x1506, B:708:0x150e, B:709:0x1525, B:711:0x152d, B:712:0x1546, B:714:0x154e, B:715:0x1565, B:717:0x156d, B:719:0x1571, B:721:0x1579, B:722:0x15b0, B:723:0x15e3, B:725:0x15eb, B:726:0x15fc, B:728:0x1604, B:729:0x1621, B:731:0x1629, B:732:0x1646, B:734:0x164e, B:735:0x166b, B:737:0x1673, B:738:0x1692, B:740:0x169a, B:741:0x16bc, B:744:0x16c6, B:746:0x16ce, B:747:0x16e7, B:749:0x16ef, B:750:0x1700, B:754:0x170c, B:757:0x1716, B:759:0x171e, B:760:0x173a, B:762:0x1742, B:766:0x1756, B:767:0x1753, B:768:0x176a, B:770:0x1772, B:771:0x1783, B:773:0x178b, B:774:0x179d, B:777:0x17a7, B:780:0x17b1, B:782:0x17b9, B:783:0x17dc, B:786:0x17e6, B:788:0x17ee, B:789:0x1805, B:791:0x180d, B:792:0x1827, B:794:0x182f, B:795:0x1846, B:797:0x184e, B:798:0x1867, B:801:0x1871, B:803:0x1879, B:804:0x1893, B:806:0x18e2, B:809:0x18ec, B:812:0x1906, B:813:0x191c, B:814:0x192c, B:817:0x1936, B:820:0x1950, B:821:0x1966, B:822:0x1976, B:825:0x1980, B:827:0x199b, B:828:0x19b4, B:829:0x19c7, B:832:0x19d1, B:835:0x19eb, B:836:0x1a01, B:837:0x1a11, B:839:0x1a1b, B:841:0x1a1f, B:843:0x1a27, B:844:0x1a56, B:845:0x1a6d, B:847:0x1a75, B:848:0x1a9c, B:850:0x1aa8, B:853:0x1ab2, B:855:0x1ab6, B:857:0x1abe, B:858:0x1ad5, B:860:0x1aea, B:862:0x1aee, B:864:0x1af6, B:865:0x1b13, B:866:0x1b2c, B:868:0x1b30, B:870:0x1b38, B:871:0x1b4f, B:872:0x1b62, B:874:0x1b68, B:875:0x1b84, B:877:0x1b8c, B:878:0x1ba3, B:881:0x1bad, B:884:0x1bc7, B:885:0x1be3, B:886:0x1bf9, B:889:0x1c03, B:891:0x1c1e, B:892:0x1c3d, B:893:0x1c56, B:896:0x1c60, B:899:0x1c7a, B:900:0x1c96, B:901:0x1cac, B:904:0x1cb6, B:907:0x1cd0, B:908:0x1cec, B:909:0x1d02, B:912:0x1d0c, B:915:0x1d26, B:916:0x1d3c, B:917:0x1d4c, B:919:0x1d54, B:920:0x1d77, B:922:0x1d7f, B:923:0x1d99, B:925:0x1da1, B:926:0x1dbc, B:928:0x1dde, B:930:0x1de6, B:931:0x1e05, B:933:0x1e0d, B:934:0x1e27, B:936:0x1e2f, B:937:0x1e56, B:939:0x1e5e, B:940:0x1e8b, B:942:0x1e93, B:943:0x1eba, B:946:0x1ec4, B:949:0x1edd, B:950:0x1ef2, B:951:0x1f01, B:953:0x1f09, B:954:0x1f36, B:956:0x1f3e, B:1059:0x0892, B:1082:0x07b1, B:1091:0x0773, B:1096:0x070b), top: B:1114:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0738 A[Catch: all -> 0x2481, TryCatch #0 {all -> 0x2481, blocks: (B:1115:0x0498, B:163:0x04ce, B:166:0x04e8, B:171:0x04f8, B:173:0x0500, B:214:0x053c, B:216:0x054b, B:219:0x056c, B:220:0x059d, B:221:0x057c, B:223:0x0585, B:224:0x0598, B:225:0x058f, B:228:0x05b8, B:232:0x05dc, B:237:0x0602, B:238:0x0615, B:240:0x0618, B:242:0x0624, B:244:0x0645, B:248:0x067a, B:249:0x0692, B:251:0x0695, B:253:0x06a9, B:255:0x06c5, B:261:0x0700, B:265:0x071d, B:267:0x0738, B:269:0x074c, B:270:0x0766, B:277:0x0788, B:282:0x079d, B:284:0x07a3, B:296:0x07ef, B:301:0x080a, B:307:0x0828, B:309:0x0839, B:313:0x084a, B:315:0x084d, B:319:0x0864, B:321:0x0867, B:323:0x086d, B:333:0x094b, B:335:0x0953, B:366:0x2457, B:406:0x2467, B:408:0x2475, B:418:0x0970, B:420:0x0978, B:422:0x0997, B:424:0x099f, B:428:0x09c6, B:430:0x09ce, B:431:0x09e5, B:433:0x09ed, B:434:0x0a14, B:437:0x0a1e, B:441:0x0a39, B:442:0x0a58, B:443:0x0a71, B:445:0x0a79, B:446:0x0a92, B:448:0x0a98, B:450:0x0aa1, B:457:0x0aab, B:459:0x0ab3, B:460:0x0ae2, B:462:0x0aea, B:465:0x0b17, B:467:0x0b1f, B:468:0x0b32, B:470:0x0b3a, B:471:0x0b57, B:473:0x0b5f, B:474:0x0b7c, B:476:0x0b84, B:477:0x0b9b, B:479:0x0ba3, B:480:0x0bc0, B:482:0x0bc8, B:483:0x0be5, B:485:0x0bed, B:486:0x0c0a, B:488:0x0c12, B:489:0x0c39, B:491:0x0c41, B:492:0x0c68, B:495:0x0c72, B:497:0x0c7a, B:498:0x0c9d, B:500:0x0ca5, B:501:0x0cbd, B:503:0x0cc5, B:504:0x0cee, B:506:0x0cf6, B:507:0x0d1d, B:509:0x0d25, B:510:0x0d54, B:512:0x0d5c, B:513:0x0d73, B:515:0x0d7b, B:516:0x0d92, B:518:0x0d9a, B:519:0x0db1, B:521:0x0db9, B:522:0x0dd0, B:524:0x0dd8, B:525:0x0dfd, B:527:0x0e05, B:528:0x0e1c, B:530:0x0e24, B:531:0x0e53, B:533:0x0e5b, B:534:0x0e77, B:538:0x0e81, B:540:0x0e8b, B:543:0x0eab, B:545:0x0eb3, B:546:0x0ed0, B:548:0x0ed8, B:549:0x0ef1, B:552:0x0efb, B:554:0x0f16, B:555:0x0f2f, B:556:0x0f42, B:558:0x0f4a, B:559:0x0f65, B:562:0x1dc4, B:563:0x0f6f, B:565:0x0f77, B:566:0x0f95, B:568:0x0f9d, B:569:0x0fb8, B:571:0x0fc0, B:572:0x0fdd, B:574:0x0fe5, B:575:0x100e, B:577:0x1016, B:578:0x103d, B:580:0x1045, B:581:0x104e, B:583:0x1056, B:584:0x1077, B:586:0x107f, B:587:0x10a0, B:589:0x10a8, B:590:0x10ce, B:592:0x10d6, B:593:0x10f7, B:595:0x10ff, B:596:0x1122, B:598:0x112a, B:599:0x115b, B:601:0x1163, B:602:0x1192, B:606:0x119e, B:609:0x11a8, B:612:0x11c2, B:613:0x11d8, B:614:0x11e8, B:616:0x11f0, B:617:0x1214, B:619:0x121c, B:620:0x123b, B:624:0x1245, B:626:0x124f, B:629:0x1273, B:631:0x127b, B:632:0x1298, B:634:0x12a0, B:635:0x12bb, B:638:0x12c5, B:640:0x12e0, B:641:0x12f9, B:642:0x130c, B:645:0x1316, B:647:0x1331, B:648:0x134a, B:649:0x135d, B:652:0x1367, B:654:0x1382, B:655:0x139b, B:656:0x13ae, B:659:0x13b8, B:661:0x13d3, B:662:0x13ec, B:663:0x13ff, B:665:0x1407, B:666:0x141f, B:669:0x189b, B:671:0x18a9, B:678:0x18c6, B:685:0x1429, B:687:0x1431, B:688:0x144b, B:690:0x1453, B:691:0x146c, B:693:0x1474, B:694:0x149f, B:697:0x14a9, B:699:0x14b1, B:700:0x14c8, B:702:0x14d0, B:703:0x14e7, B:705:0x14ef, B:706:0x1506, B:708:0x150e, B:709:0x1525, B:711:0x152d, B:712:0x1546, B:714:0x154e, B:715:0x1565, B:717:0x156d, B:719:0x1571, B:721:0x1579, B:722:0x15b0, B:723:0x15e3, B:725:0x15eb, B:726:0x15fc, B:728:0x1604, B:729:0x1621, B:731:0x1629, B:732:0x1646, B:734:0x164e, B:735:0x166b, B:737:0x1673, B:738:0x1692, B:740:0x169a, B:741:0x16bc, B:744:0x16c6, B:746:0x16ce, B:747:0x16e7, B:749:0x16ef, B:750:0x1700, B:754:0x170c, B:757:0x1716, B:759:0x171e, B:760:0x173a, B:762:0x1742, B:766:0x1756, B:767:0x1753, B:768:0x176a, B:770:0x1772, B:771:0x1783, B:773:0x178b, B:774:0x179d, B:777:0x17a7, B:780:0x17b1, B:782:0x17b9, B:783:0x17dc, B:786:0x17e6, B:788:0x17ee, B:789:0x1805, B:791:0x180d, B:792:0x1827, B:794:0x182f, B:795:0x1846, B:797:0x184e, B:798:0x1867, B:801:0x1871, B:803:0x1879, B:804:0x1893, B:806:0x18e2, B:809:0x18ec, B:812:0x1906, B:813:0x191c, B:814:0x192c, B:817:0x1936, B:820:0x1950, B:821:0x1966, B:822:0x1976, B:825:0x1980, B:827:0x199b, B:828:0x19b4, B:829:0x19c7, B:832:0x19d1, B:835:0x19eb, B:836:0x1a01, B:837:0x1a11, B:839:0x1a1b, B:841:0x1a1f, B:843:0x1a27, B:844:0x1a56, B:845:0x1a6d, B:847:0x1a75, B:848:0x1a9c, B:850:0x1aa8, B:853:0x1ab2, B:855:0x1ab6, B:857:0x1abe, B:858:0x1ad5, B:860:0x1aea, B:862:0x1aee, B:864:0x1af6, B:865:0x1b13, B:866:0x1b2c, B:868:0x1b30, B:870:0x1b38, B:871:0x1b4f, B:872:0x1b62, B:874:0x1b68, B:875:0x1b84, B:877:0x1b8c, B:878:0x1ba3, B:881:0x1bad, B:884:0x1bc7, B:885:0x1be3, B:886:0x1bf9, B:889:0x1c03, B:891:0x1c1e, B:892:0x1c3d, B:893:0x1c56, B:896:0x1c60, B:899:0x1c7a, B:900:0x1c96, B:901:0x1cac, B:904:0x1cb6, B:907:0x1cd0, B:908:0x1cec, B:909:0x1d02, B:912:0x1d0c, B:915:0x1d26, B:916:0x1d3c, B:917:0x1d4c, B:919:0x1d54, B:920:0x1d77, B:922:0x1d7f, B:923:0x1d99, B:925:0x1da1, B:926:0x1dbc, B:928:0x1dde, B:930:0x1de6, B:931:0x1e05, B:933:0x1e0d, B:934:0x1e27, B:936:0x1e2f, B:937:0x1e56, B:939:0x1e5e, B:940:0x1e8b, B:942:0x1e93, B:943:0x1eba, B:946:0x1ec4, B:949:0x1edd, B:950:0x1ef2, B:951:0x1f01, B:953:0x1f09, B:954:0x1f36, B:956:0x1f3e, B:1059:0x0892, B:1082:0x07b1, B:1091:0x0773, B:1096:0x070b), top: B:1114:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08e3 A[Catch: all -> 0x25d6, TryCatch #9 {all -> 0x25d6, blocks: (B:158:0x0490, B:161:0x04a0, B:164:0x04e0, B:178:0x050a, B:182:0x051c, B:201:0x25b3, B:211:0x0530, B:226:0x05b0, B:229:0x05d0, B:234:0x05f4, B:246:0x0672, B:257:0x06f2, B:259:0x06f8, B:263:0x0715, B:274:0x0780, B:279:0x078f, B:289:0x07c2, B:294:0x07e7, B:299:0x0804, B:305:0x0822, B:316:0x0852, B:326:0x08dd, B:328:0x08e3, B:330:0x08e9, B:363:0x244b, B:370:0x248d, B:409:0x2484, B:415:0x2449, B:957:0x1f59, B:959:0x1f61, B:1062:0x089f, B:1069:0x08bd, B:1080:0x07ab, B:1094:0x0705), top: B:157:0x0490 }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x23a2 A[Catch: all -> 0x25d3, TryCatch #8 {all -> 0x25d3, blocks: (B:186:0x2564, B:188:0x2572, B:190:0x257f, B:192:0x2589, B:194:0x259a, B:196:0x259e, B:198:0x25a2, B:199:0x25a9, B:203:0x25c3, B:204:0x25c8, B:209:0x25bb, B:339:0x239e, B:341:0x23a2, B:343:0x23d0, B:345:0x23d8, B:348:0x23e3, B:352:0x23ed, B:355:0x23f7, B:357:0x2400, B:359:0x2409, B:360:0x2410, B:362:0x2418, B:373:0x24aa, B:374:0x24be, B:376:0x24c2, B:378:0x24ca, B:381:0x24d5, B:383:0x24dd, B:386:0x24e6, B:388:0x251e, B:390:0x2522, B:392:0x2526, B:394:0x252a, B:399:0x2534, B:400:0x253c, B:412:0x242e, B:413:0x243c, B:605:0x230c, B:753:0x22c2, B:961:0x1f6d, B:963:0x1f79, B:964:0x1f88, B:965:0x1f9e, B:968:0x2359, B:970:0x235d, B:972:0x1faa, B:974:0x1fb4, B:975:0x1fcb, B:977:0x1fd5, B:978:0x1fec, B:980:0x1ff6, B:981:0x200d, B:983:0x2017, B:984:0x202e, B:986:0x203a, B:988:0x2044, B:989:0x2059, B:991:0x2063, B:992:0x2080, B:994:0x208a, B:995:0x20a3, B:997:0x20ad, B:998:0x20cb, B:1000:0x20d5, B:1001:0x20ee, B:1003:0x20f8, B:1004:0x2111, B:1008:0x211d, B:1010:0x2127, B:1013:0x2153, B:1015:0x215d, B:1016:0x217a, B:1018:0x2184, B:1019:0x219d, B:1021:0x21a7, B:1022:0x21c6, B:1024:0x21d0, B:1025:0x21e7, B:1027:0x21f1, B:1028:0x2208, B:1030:0x2212, B:1031:0x2229, B:1033:0x2233, B:1034:0x225a, B:1036:0x2266, B:1038:0x226a, B:1040:0x2272, B:1041:0x22a1, B:1042:0x22b8, B:1044:0x22db, B:1046:0x22e5, B:1047:0x2302, B:1050:0x233b, B:1052:0x2346, B:1054:0x237d, B:1077:0x2548, B:1079:0x2554), top: B:175:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x23d0 A[Catch: all -> 0x25d3, TryCatch #8 {all -> 0x25d3, blocks: (B:186:0x2564, B:188:0x2572, B:190:0x257f, B:192:0x2589, B:194:0x259a, B:196:0x259e, B:198:0x25a2, B:199:0x25a9, B:203:0x25c3, B:204:0x25c8, B:209:0x25bb, B:339:0x239e, B:341:0x23a2, B:343:0x23d0, B:345:0x23d8, B:348:0x23e3, B:352:0x23ed, B:355:0x23f7, B:357:0x2400, B:359:0x2409, B:360:0x2410, B:362:0x2418, B:373:0x24aa, B:374:0x24be, B:376:0x24c2, B:378:0x24ca, B:381:0x24d5, B:383:0x24dd, B:386:0x24e6, B:388:0x251e, B:390:0x2522, B:392:0x2526, B:394:0x252a, B:399:0x2534, B:400:0x253c, B:412:0x242e, B:413:0x243c, B:605:0x230c, B:753:0x22c2, B:961:0x1f6d, B:963:0x1f79, B:964:0x1f88, B:965:0x1f9e, B:968:0x2359, B:970:0x235d, B:972:0x1faa, B:974:0x1fb4, B:975:0x1fcb, B:977:0x1fd5, B:978:0x1fec, B:980:0x1ff6, B:981:0x200d, B:983:0x2017, B:984:0x202e, B:986:0x203a, B:988:0x2044, B:989:0x2059, B:991:0x2063, B:992:0x2080, B:994:0x208a, B:995:0x20a3, B:997:0x20ad, B:998:0x20cb, B:1000:0x20d5, B:1001:0x20ee, B:1003:0x20f8, B:1004:0x2111, B:1008:0x211d, B:1010:0x2127, B:1013:0x2153, B:1015:0x215d, B:1016:0x217a, B:1018:0x2184, B:1019:0x219d, B:1021:0x21a7, B:1022:0x21c6, B:1024:0x21d0, B:1025:0x21e7, B:1027:0x21f1, B:1028:0x2208, B:1030:0x2212, B:1031:0x2229, B:1033:0x2233, B:1034:0x225a, B:1036:0x2266, B:1038:0x226a, B:1040:0x2272, B:1041:0x22a1, B:1042:0x22b8, B:1044:0x22db, B:1046:0x22e5, B:1047:0x2302, B:1050:0x233b, B:1052:0x2346, B:1054:0x237d, B:1077:0x2548, B:1079:0x2554), top: B:175:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x23cc  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x18a9 A[Catch: all -> 0x2481, TryCatch #0 {all -> 0x2481, blocks: (B:1115:0x0498, B:163:0x04ce, B:166:0x04e8, B:171:0x04f8, B:173:0x0500, B:214:0x053c, B:216:0x054b, B:219:0x056c, B:220:0x059d, B:221:0x057c, B:223:0x0585, B:224:0x0598, B:225:0x058f, B:228:0x05b8, B:232:0x05dc, B:237:0x0602, B:238:0x0615, B:240:0x0618, B:242:0x0624, B:244:0x0645, B:248:0x067a, B:249:0x0692, B:251:0x0695, B:253:0x06a9, B:255:0x06c5, B:261:0x0700, B:265:0x071d, B:267:0x0738, B:269:0x074c, B:270:0x0766, B:277:0x0788, B:282:0x079d, B:284:0x07a3, B:296:0x07ef, B:301:0x080a, B:307:0x0828, B:309:0x0839, B:313:0x084a, B:315:0x084d, B:319:0x0864, B:321:0x0867, B:323:0x086d, B:333:0x094b, B:335:0x0953, B:366:0x2457, B:406:0x2467, B:408:0x2475, B:418:0x0970, B:420:0x0978, B:422:0x0997, B:424:0x099f, B:428:0x09c6, B:430:0x09ce, B:431:0x09e5, B:433:0x09ed, B:434:0x0a14, B:437:0x0a1e, B:441:0x0a39, B:442:0x0a58, B:443:0x0a71, B:445:0x0a79, B:446:0x0a92, B:448:0x0a98, B:450:0x0aa1, B:457:0x0aab, B:459:0x0ab3, B:460:0x0ae2, B:462:0x0aea, B:465:0x0b17, B:467:0x0b1f, B:468:0x0b32, B:470:0x0b3a, B:471:0x0b57, B:473:0x0b5f, B:474:0x0b7c, B:476:0x0b84, B:477:0x0b9b, B:479:0x0ba3, B:480:0x0bc0, B:482:0x0bc8, B:483:0x0be5, B:485:0x0bed, B:486:0x0c0a, B:488:0x0c12, B:489:0x0c39, B:491:0x0c41, B:492:0x0c68, B:495:0x0c72, B:497:0x0c7a, B:498:0x0c9d, B:500:0x0ca5, B:501:0x0cbd, B:503:0x0cc5, B:504:0x0cee, B:506:0x0cf6, B:507:0x0d1d, B:509:0x0d25, B:510:0x0d54, B:512:0x0d5c, B:513:0x0d73, B:515:0x0d7b, B:516:0x0d92, B:518:0x0d9a, B:519:0x0db1, B:521:0x0db9, B:522:0x0dd0, B:524:0x0dd8, B:525:0x0dfd, B:527:0x0e05, B:528:0x0e1c, B:530:0x0e24, B:531:0x0e53, B:533:0x0e5b, B:534:0x0e77, B:538:0x0e81, B:540:0x0e8b, B:543:0x0eab, B:545:0x0eb3, B:546:0x0ed0, B:548:0x0ed8, B:549:0x0ef1, B:552:0x0efb, B:554:0x0f16, B:555:0x0f2f, B:556:0x0f42, B:558:0x0f4a, B:559:0x0f65, B:562:0x1dc4, B:563:0x0f6f, B:565:0x0f77, B:566:0x0f95, B:568:0x0f9d, B:569:0x0fb8, B:571:0x0fc0, B:572:0x0fdd, B:574:0x0fe5, B:575:0x100e, B:577:0x1016, B:578:0x103d, B:580:0x1045, B:581:0x104e, B:583:0x1056, B:584:0x1077, B:586:0x107f, B:587:0x10a0, B:589:0x10a8, B:590:0x10ce, B:592:0x10d6, B:593:0x10f7, B:595:0x10ff, B:596:0x1122, B:598:0x112a, B:599:0x115b, B:601:0x1163, B:602:0x1192, B:606:0x119e, B:609:0x11a8, B:612:0x11c2, B:613:0x11d8, B:614:0x11e8, B:616:0x11f0, B:617:0x1214, B:619:0x121c, B:620:0x123b, B:624:0x1245, B:626:0x124f, B:629:0x1273, B:631:0x127b, B:632:0x1298, B:634:0x12a0, B:635:0x12bb, B:638:0x12c5, B:640:0x12e0, B:641:0x12f9, B:642:0x130c, B:645:0x1316, B:647:0x1331, B:648:0x134a, B:649:0x135d, B:652:0x1367, B:654:0x1382, B:655:0x139b, B:656:0x13ae, B:659:0x13b8, B:661:0x13d3, B:662:0x13ec, B:663:0x13ff, B:665:0x1407, B:666:0x141f, B:669:0x189b, B:671:0x18a9, B:678:0x18c6, B:685:0x1429, B:687:0x1431, B:688:0x144b, B:690:0x1453, B:691:0x146c, B:693:0x1474, B:694:0x149f, B:697:0x14a9, B:699:0x14b1, B:700:0x14c8, B:702:0x14d0, B:703:0x14e7, B:705:0x14ef, B:706:0x1506, B:708:0x150e, B:709:0x1525, B:711:0x152d, B:712:0x1546, B:714:0x154e, B:715:0x1565, B:717:0x156d, B:719:0x1571, B:721:0x1579, B:722:0x15b0, B:723:0x15e3, B:725:0x15eb, B:726:0x15fc, B:728:0x1604, B:729:0x1621, B:731:0x1629, B:732:0x1646, B:734:0x164e, B:735:0x166b, B:737:0x1673, B:738:0x1692, B:740:0x169a, B:741:0x16bc, B:744:0x16c6, B:746:0x16ce, B:747:0x16e7, B:749:0x16ef, B:750:0x1700, B:754:0x170c, B:757:0x1716, B:759:0x171e, B:760:0x173a, B:762:0x1742, B:766:0x1756, B:767:0x1753, B:768:0x176a, B:770:0x1772, B:771:0x1783, B:773:0x178b, B:774:0x179d, B:777:0x17a7, B:780:0x17b1, B:782:0x17b9, B:783:0x17dc, B:786:0x17e6, B:788:0x17ee, B:789:0x1805, B:791:0x180d, B:792:0x1827, B:794:0x182f, B:795:0x1846, B:797:0x184e, B:798:0x1867, B:801:0x1871, B:803:0x1879, B:804:0x1893, B:806:0x18e2, B:809:0x18ec, B:812:0x1906, B:813:0x191c, B:814:0x192c, B:817:0x1936, B:820:0x1950, B:821:0x1966, B:822:0x1976, B:825:0x1980, B:827:0x199b, B:828:0x19b4, B:829:0x19c7, B:832:0x19d1, B:835:0x19eb, B:836:0x1a01, B:837:0x1a11, B:839:0x1a1b, B:841:0x1a1f, B:843:0x1a27, B:844:0x1a56, B:845:0x1a6d, B:847:0x1a75, B:848:0x1a9c, B:850:0x1aa8, B:853:0x1ab2, B:855:0x1ab6, B:857:0x1abe, B:858:0x1ad5, B:860:0x1aea, B:862:0x1aee, B:864:0x1af6, B:865:0x1b13, B:866:0x1b2c, B:868:0x1b30, B:870:0x1b38, B:871:0x1b4f, B:872:0x1b62, B:874:0x1b68, B:875:0x1b84, B:877:0x1b8c, B:878:0x1ba3, B:881:0x1bad, B:884:0x1bc7, B:885:0x1be3, B:886:0x1bf9, B:889:0x1c03, B:891:0x1c1e, B:892:0x1c3d, B:893:0x1c56, B:896:0x1c60, B:899:0x1c7a, B:900:0x1c96, B:901:0x1cac, B:904:0x1cb6, B:907:0x1cd0, B:908:0x1cec, B:909:0x1d02, B:912:0x1d0c, B:915:0x1d26, B:916:0x1d3c, B:917:0x1d4c, B:919:0x1d54, B:920:0x1d77, B:922:0x1d7f, B:923:0x1d99, B:925:0x1da1, B:926:0x1dbc, B:928:0x1dde, B:930:0x1de6, B:931:0x1e05, B:933:0x1e0d, B:934:0x1e27, B:936:0x1e2f, B:937:0x1e56, B:939:0x1e5e, B:940:0x1e8b, B:942:0x1e93, B:943:0x1eba, B:946:0x1ec4, B:949:0x1edd, B:950:0x1ef2, B:951:0x1f01, B:953:0x1f09, B:954:0x1f36, B:956:0x1f3e, B:1059:0x0892, B:1082:0x07b1, B:1091:0x0773, B:1096:0x070b), top: B:1114:0x0498 }] */
    /* JADX WARN: Removed duplicated region for block: B:970:0x235d A[Catch: all -> 0x25d3, TryCatch #8 {all -> 0x25d3, blocks: (B:186:0x2564, B:188:0x2572, B:190:0x257f, B:192:0x2589, B:194:0x259a, B:196:0x259e, B:198:0x25a2, B:199:0x25a9, B:203:0x25c3, B:204:0x25c8, B:209:0x25bb, B:339:0x239e, B:341:0x23a2, B:343:0x23d0, B:345:0x23d8, B:348:0x23e3, B:352:0x23ed, B:355:0x23f7, B:357:0x2400, B:359:0x2409, B:360:0x2410, B:362:0x2418, B:373:0x24aa, B:374:0x24be, B:376:0x24c2, B:378:0x24ca, B:381:0x24d5, B:383:0x24dd, B:386:0x24e6, B:388:0x251e, B:390:0x2522, B:392:0x2526, B:394:0x252a, B:399:0x2534, B:400:0x253c, B:412:0x242e, B:413:0x243c, B:605:0x230c, B:753:0x22c2, B:961:0x1f6d, B:963:0x1f79, B:964:0x1f88, B:965:0x1f9e, B:968:0x2359, B:970:0x235d, B:972:0x1faa, B:974:0x1fb4, B:975:0x1fcb, B:977:0x1fd5, B:978:0x1fec, B:980:0x1ff6, B:981:0x200d, B:983:0x2017, B:984:0x202e, B:986:0x203a, B:988:0x2044, B:989:0x2059, B:991:0x2063, B:992:0x2080, B:994:0x208a, B:995:0x20a3, B:997:0x20ad, B:998:0x20cb, B:1000:0x20d5, B:1001:0x20ee, B:1003:0x20f8, B:1004:0x2111, B:1008:0x211d, B:1010:0x2127, B:1013:0x2153, B:1015:0x215d, B:1016:0x217a, B:1018:0x2184, B:1019:0x219d, B:1021:0x21a7, B:1022:0x21c6, B:1024:0x21d0, B:1025:0x21e7, B:1027:0x21f1, B:1028:0x2208, B:1030:0x2212, B:1031:0x2229, B:1033:0x2233, B:1034:0x225a, B:1036:0x2266, B:1038:0x226a, B:1040:0x2272, B:1041:0x22a1, B:1042:0x22b8, B:1044:0x22db, B:1046:0x22e5, B:1047:0x2302, B:1050:0x233b, B:1052:0x2346, B:1054:0x237d, B:1077:0x2548, B:1079:0x2554), top: B:175:0x0506 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void lambda$processRemoteMessage$6(String str, String str2, long j) {
        int i;
        String str3;
        String str4;
        int i2;
        byte[] decode;
        NativeByteBuffer nativeByteBuffer;
        byte[] bArr;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        long e;
        int intValue;
        boolean z;
        String str5;
        int i3;
        int i4;
        String str6;
        JSONObject jSONObject3;
        long j2;
        long j3;
        long j4;
        final int i5;
        long j5;
        long j6;
        JSONObject jSONObject4;
        String str7;
        long j7;
        String str8;
        String str9;
        String str10;
        boolean z2;
        long j8;
        long j9;
        String str11;
        String str12;
        String[] strArr;
        int i6;
        int i7;
        long j10;
        long j11;
        long j12;
        boolean z3;
        boolean z4;
        int i8;
        int i9;
        String str13;
        boolean z5;
        boolean z6;
        JSONObject jSONObject5;
        boolean z7;
        int i10;
        String[] strArr2;
        String str14;
        long j13;
        boolean z8;
        String str15;
        boolean z9;
        boolean z10;
        boolean z11;
        String str16;
        Object obj;
        String str17;
        String str18;
        long j14;
        boolean z12;
        boolean z13;
        boolean z14;
        String reactedText;
        boolean z15;
        final int i11;
        String str19;
        String str20;
        String str21;
        String str22;
        final long j15;
        long j16;
        TLRPC.Peer tL_peerUser;
        int i12;
        String Y;
        String L0;
        String Y2;
        int i13;
        String G;
        String str23;
        String Z;
        String L02;
        int i14;
        int i15;
        if (l21.a) {
            zf4.b(str + " START PROCESSING");
        }
        try {
            decode = Base64.decode(str2, 8);
            nativeByteBuffer = new NativeByteBuffer(decode.length);
            nativeByteBuffer.writeBytes(decode);
            nativeByteBuffer.position(0);
            if (hqa.l == null) {
                hqa.l = new byte[8];
                byte[] n = Utilities.n(hqa.k);
                System.arraycopy(n, n.length - 8, hqa.l, 0, 8);
            }
            bArr = new byte[8];
            nativeByteBuffer.readBytes(bArr, true);
        } catch (Throwable th) {
            th = th;
            i = -1;
            str3 = null;
            str4 = null;
        }
        if (!Arrays.equals(hqa.l, bArr)) {
            onDecryptError();
            if (l21.a) {
                zf4.b(String.format(Locale.US, str + " DECRYPT ERROR 2 k1=%s k2=%s, key=%s", Utilities.f(hqa.l), Utilities.f(bArr), Utilities.f(hqa.k)));
            }
            return;
        }
        byte[] bArr2 = new byte[16];
        nativeByteBuffer.readBytes(bArr2, true);
        xq4 d0 = xq4.d0(2, true, hqa.k, bArr2);
        Utilities.c(nativeByteBuffer.buffer, (byte[]) d0.b, (byte[]) d0.c, false, false, 24, decode.length - 24);
        byte[] bArr3 = hqa.k;
        ByteBuffer byteBuffer = nativeByteBuffer.buffer;
        if (!Utilities.d(bArr2, Utilities.p(bArr3, 96, byteBuffer, 24, byteBuffer.limit()), 8)) {
            onDecryptError();
            if (l21.a) {
                zf4.b(String.format(str + " DECRYPT ERROR 3, key = %s", Utilities.f(hqa.k)));
                return;
            }
            return;
        }
        byte[] bArr4 = new byte[nativeByteBuffer.readInt32(true)];
        nativeByteBuffer.readBytes(bArr4, true);
        str4 = new String(bArr4);
        try {
            jSONObject = new JSONObject(str4);
            a aVar = a.a;
            str3 = jSONObject.has("loc_key") ? jSONObject.getString("loc_key") : "";
            try {
                jSONObject2 = jSONObject.get(GroupCallEngine.NAME_CUSTOM) instanceof JSONObject ? jSONObject.getJSONObject(GroupCallEngine.NAME_CUSTOM) : new JSONObject();
                Object obj2 = jSONObject.has("user_id") ? jSONObject.get("user_id") : null;
                if (obj2 == null) {
                    e = znc.h(znc.t0).e();
                } else if (obj2 instanceof Long) {
                    e = ((Long) obj2).longValue();
                } else {
                    if (obj2 instanceof Integer) {
                        intValue = ((Integer) obj2).intValue();
                    } else if (obj2 instanceof String) {
                        intValue = Utilities.z((String) obj2).intValue();
                    } else {
                        e = znc.h(znc.t0).e();
                    }
                    e = intValue;
                }
                int i16 = znc.t0;
                i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        i2 = i16;
                        z = false;
                        break;
                    } else {
                        if (znc.h(i2).e() == e) {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                i = -1;
                i2 = -1;
                if (i2 != i) {
                }
                if (l21.a) {
                }
                zf4.f(th);
                return;
            }
        } catch (Throwable th3) {
            th = th3;
            i = -1;
            str3 = null;
        }
        if (!z) {
            if (l21.a) {
                zf4.b(str + " ACCOUNT NOT FOUND");
            }
            countDownLatch.countDown();
            return;
        }
        try {
            try {
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            str5 = str4;
        }
        if (!znc.h(i2).o()) {
            if (l21.a) {
                zf4.b(str + " ACCOUNT NOT ACTIVATED");
            }
            countDownLatch.countDown();
            return;
        }
        if (l21.a) {
            zf4.b(str + " " + str3);
        }
        if ("VERIFICATION".equals(str3) && jSONObject2.optInt("sim_bind", 0) == 1) {
            swa.n(i2).x();
            ConnectionsManager.onInternalPushReceived(i2);
            ConnectionsManager.getInstance(i2).resumeNetworkMaybe();
            countDownLatch.countDown();
            return;
        }
        try {
        } catch (Throwable th6) {
            th = th6;
            i2 = i3;
        }
        switch (str3.hashCode()) {
            case -1963663249:
                if (str3.equals("SESSION_REVOKE")) {
                    bm.g3(new kx0(i2, (byte) 12));
                    countDownLatch.countDown();
                    break;
                }
                if (swa.o(i2)) {
                    if (l21.a) {
                        zf4.b(str + " skipped: sim bind frozen");
                    }
                    countDownLatch.countDown();
                    break;
                } else {
                    JSONObject jSONObject6 = jSONObject2;
                    if (jSONObject2.has("channel_id")) {
                        jSONObject3 = jSONObject6;
                        j2 = 0;
                        j3 = jSONObject3.getLong("channel_id");
                        i4 = i2;
                        str6 = "";
                        j4 = -j3;
                    } else {
                        i4 = i2;
                        str6 = "";
                        jSONObject3 = jSONObject6;
                        j2 = 0;
                        j3 = 0;
                        j4 = 0;
                    }
                    try {
                        if (jSONObject3.has("from_id")) {
                            j6 = jSONObject3.getLong("from_id");
                            j5 = j6;
                        } else {
                            j5 = j4;
                            j6 = j2;
                        }
                        if (jSONObject3.has("chat_id")) {
                            str7 = " ";
                            j7 = jSONObject3.getLong("chat_id");
                            str5 = str4;
                            jSONObject4 = jSONObject;
                            j5 = -j7;
                        } else {
                            str5 = str4;
                            jSONObject4 = jSONObject;
                            str7 = " ";
                            j7 = j2;
                        }
                        try {
                            if (jSONObject3.has("topic_id")) {
                                try {
                                    i5 = jSONObject3.getInt("topic_id");
                                } catch (Throwable th7) {
                                    th = th7;
                                    i2 = i4;
                                }
                            } else {
                                i5 = 0;
                            }
                            StringBuilder sb = new StringBuilder();
                            str8 = str6;
                            sb.append("recived push notification {");
                            sb.append(str3);
                            sb.append("} chatId ");
                            sb.append(j7);
                            sb.append(" custom topicId ");
                            sb.append(i5);
                            zf4.b(sb.toString());
                            if (jSONObject3.has("encryption_id")) {
                                str9 = "loc_args";
                                str10 = "silent";
                                j5 = qi3.E(jSONObject3.getInt("encryption_id"));
                            } else {
                                str9 = "loc_args";
                                str10 = "silent";
                            }
                            z2 = jSONObject3.has("schedule") && jSONObject3.getInt("schedule") == 1;
                            if (j5 == j2 && "ENCRYPTED_MESSAGE".equals(str3)) {
                                j5 = vy7.o0;
                            }
                            j8 = j5;
                            try {
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i5 = i4;
                            i2 = i5;
                            str4 = str5;
                            i = -1;
                            if (i2 != i) {
                            }
                            if (l21.a) {
                            }
                            zf4.f(th);
                            return;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str5 = str4;
                    }
                    if (j8 != j2) {
                        String str24 = str9;
                        boolean z16 = z2;
                        if ("CONF_CALL_REQUEST".equals(str3)) {
                            j9 = j8;
                            str11 = "msg_id";
                            str12 = "call_id";
                        } else if ("CONF_VIDEOCALL_REQUEST".equals(str3)) {
                            j9 = j8;
                            str11 = "msg_id";
                            str12 = "call_id";
                        } else if ("READ_HISTORY".equals(str3)) {
                            int i17 = jSONObject3.getInt("max_id");
                            ArrayList arrayList = new ArrayList();
                            if (l21.a) {
                                zf4.b(str + " received read notification max_id = " + i17 + " for dialogId = " + j8);
                            }
                            if (j3 != j2) {
                                TL_update.TL_updateReadChannelInbox tL_updateReadChannelInbox = new TL_update.TL_updateReadChannelInbox();
                                tL_updateReadChannelInbox.channel_id = j3;
                                tL_updateReadChannelInbox.max_id = i17;
                                tL_updateReadChannelInbox.still_unread_count = 0;
                                arrayList.add(tL_updateReadChannelInbox);
                            } else {
                                TL_update.TL_updateReadHistoryInbox tL_updateReadHistoryInbox = new TL_update.TL_updateReadHistoryInbox();
                                if (j6 != j2) {
                                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                    tL_updateReadHistoryInbox.peer = tL_peerUser2;
                                    tL_peerUser2.user_id = j6;
                                } else {
                                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                                    tL_updateReadHistoryInbox.peer = tL_peerChat;
                                    tL_peerChat.chat_id = j7;
                                }
                                tL_updateReadHistoryInbox.max_id = i17;
                                arrayList.add(tL_updateReadHistoryInbox);
                            }
                            pk7.u1(i4).a4(arrayList, null, null, false, 0);
                        } else if ("READ_STORIES".equals(str3)) {
                            vy7.l0.b(new my7(vy7.n(i4), j8, jSONObject3.getInt("max_id"), (byte) 1));
                        } else if ("STORY_DELETED".equals(str3)) {
                            vy7.l0.b(new my7(vy7.n(i4), j8, jSONObject3.getInt("story_id"), (byte) 0));
                        } else if ("MESSAGE_DELETED".equals(str3)) {
                            String[] split = jSONObject3.getString("messages").split(",");
                            kp6 kp6Var = new kp6();
                            ArrayList arrayList2 = new ArrayList();
                            for (String str25 : split) {
                                arrayList2.add(Utilities.z(str25));
                            }
                            kp6Var.k(-j3, arrayList2);
                            vy7.n(i4).M(kp6Var, false);
                            pk7.u1(i4).a0(j8, j3, arrayList2);
                            if (l21.a) {
                                zf4.b(str + " received " + str3 + " for dialogId = " + j8 + " mids = " + TextUtils.join(",", arrayList2));
                            }
                        } else {
                            long j17 = j6;
                            if ("READ_REACTION".equals(str3)) {
                                String[] split2 = jSONObject3.getString("messages").split(",");
                                kp6 kp6Var2 = new kp6();
                                ArrayList arrayList3 = new ArrayList();
                                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                                for (String str26 : split2) {
                                    Integer z17 = Utilities.z(str26);
                                    int intValue2 = z17.intValue();
                                    arrayList3.add(z17);
                                    sparseBooleanArray.put(intValue2, false);
                                }
                                kp6Var2.k(-j3, arrayList3);
                                vy7.n(i4).M(kp6Var2, true);
                                pk7.u1(i4).N(j8, i5, sparseBooleanArray, true);
                                if (l21.a) {
                                    zf4.b(str + " received " + str3 + " for dialogId = " + j8 + " mids = " + TextUtils.join(",", arrayList3));
                                }
                            } else if (!TextUtils.isEmpty(str3)) {
                                if (jSONObject3.has("msg_id")) {
                                    i7 = jSONObject3.getInt("msg_id");
                                } else if (jSONObject3.has("story_id")) {
                                    i7 = jSONObject3.getInt("story_id");
                                } else {
                                    i6 = i5;
                                    i7 = 0;
                                    if (jSONObject3.has("random_id")) {
                                        j10 = j7;
                                        j11 = j2;
                                    } else {
                                        j10 = j7;
                                        j11 = Utilities.A(jSONObject3.getString("random_id")).longValue();
                                    }
                                    if (i7 != 0) {
                                        j12 = j3;
                                        if (j11 != j2) {
                                            break;
                                        }
                                    } else {
                                        j12 = j3;
                                        Integer num = (Integer) pk7.u1(i4).R.get(Long.valueOf(j8));
                                        if (num == null) {
                                            num = Integer.valueOf(en7.a0(i4).U(j8, false));
                                            pk7.u1(i4).R.put(Long.valueOf(j8), num);
                                        }
                                        z3 = i7 > num.intValue();
                                    }
                                    if (!str3.startsWith("REACT_") || str3.startsWith("CHAT_REACT_")) {
                                        z3 = true;
                                    }
                                    z4 = z3;
                                    if (!str3.equals("STORY_NOTEXT") || str3.equals("STORY_LIVE") || str3.equals("STORY_HIDDEN_AUTHOR")) {
                                        i8 = !jSONObject3.has("story_id") ? jSONObject3.getInt("story_id") : -1;
                                        z4 = i8 < 0;
                                    } else {
                                        i8 = -1;
                                    }
                                    if (z4) {
                                        i5 = i4;
                                        if ("CONF_CALL_MISSED".equalsIgnoreCase(str3)) {
                                            VoIPGroupNotification.hideByCallId(a.b, i5, jSONObject3.getLong("call_id"));
                                        }
                                    } else {
                                        int i18 = i8;
                                        long j18 = j11;
                                        long j19 = j2;
                                        long optLong = jSONObject3.optLong("chat_from_id", j19);
                                        long optLong2 = jSONObject3.optLong("chat_from_broadcast_id", j19);
                                        long optLong3 = jSONObject3.optLong("chat_from_group_id", j19);
                                        int i19 = (optLong > j19 ? 1 : (optLong == j19 ? 0 : -1));
                                        boolean z18 = (i19 == 0 && optLong3 == j19) ? false : true;
                                        if (!jSONObject3.has("mention") || jSONObject3.getInt("mention") == 0) {
                                            String str27 = str10;
                                            i9 = i19;
                                            str13 = str27;
                                            z5 = false;
                                        } else {
                                            String str28 = str10;
                                            i9 = i19;
                                            str13 = str28;
                                            z5 = true;
                                        }
                                        if (!jSONObject3.has(str13) || jSONObject3.getInt(str13) == 0) {
                                            JSONObject jSONObject7 = jSONObject4;
                                            z6 = z18;
                                            jSONObject5 = jSONObject7;
                                            z7 = false;
                                        } else {
                                            JSONObject jSONObject8 = jSONObject4;
                                            z6 = z18;
                                            jSONObject5 = jSONObject8;
                                            z7 = true;
                                        }
                                        boolean z19 = z5;
                                        if (jSONObject5.has(str24)) {
                                            JSONArray jSONArray = jSONObject5.getJSONArray(str24);
                                            int length = jSONArray.length();
                                            i10 = i7;
                                            String[] strArr3 = new String[length];
                                            for (int i20 = 0; i20 < length; i20++) {
                                                strArr3[i20] = jSONArray.getString(i20);
                                            }
                                            strArr2 = strArr3;
                                        } else {
                                            i10 = i7;
                                            strArr2 = null;
                                        }
                                        String str29 = (strArr2 == null || strArr2.length <= 0) ? null : strArr2[0];
                                        boolean has = jSONObject3.has("edit_date");
                                        if (!str3.startsWith("CHAT_") || strArr2 == null || strArr2.length <= 0) {
                                            if (str3.startsWith("PINNED_")) {
                                                str14 = str29;
                                                j13 = j10;
                                                z8 = true;
                                                z9 = j12 != 0;
                                                z10 = z16;
                                                str15 = null;
                                                z11 = false;
                                                if (str3.startsWith("REACT_") && !str3.startsWith("CHAT_REACT_")) {
                                                    z13 = z8;
                                                    String str30 = str15;
                                                    str18 = "CHAT_REACT_";
                                                    str17 = "REACT_";
                                                    z12 = z7;
                                                    j14 = optLong2;
                                                    str16 = " for dialogId = ";
                                                    JSONObject jSONObject9 = jSONObject3;
                                                    switch (str3.hashCode()) {
                                                        case -2104766184:
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (str3.equals(obj)) {
                                                                str22 = wi6.L0(2131744072);
                                                                z15 = false;
                                                                i11 = i18;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                break;
                                                            }
                                                            if (l21.a) {
                                                                zf4.l("unhandled loc_key = " + str3);
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -2100047043:
                                                            i5 = i4;
                                                            if (!str3.equals("MESSAGE_GAME_SCORE")) {
                                                                z14 = false;
                                                                obj = "STORY_NOTEXT";
                                                                if (l21.a) {
                                                                }
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            z14 = false;
                                                            Y2 = wi6.Y(2131747597, "NotificationMessageGameScored", strArr2[0], strArr2[1], strArr2[2]);
                                                            z15 = false;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = Y2;
                                                            obj = "STORY_NOTEXT";
                                                            break;
                                                        case -2091498420:
                                                            i5 = i4;
                                                            if (str3.equals("CHANNEL_MESSAGE_CONTACT")) {
                                                                Y = wi6.Y(2131752336, "ChannelMessageContact2", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753964);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -2053872415:
                                                            i5 = i4;
                                                            break;
                                                        case -2039746363:
                                                            String str31 = str7;
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_STICKER")) {
                                                                if (strArr2.length <= 1 || TextUtils.isEmpty(strArr2[1])) {
                                                                    Y = wi6.Y(2131747550, "NotificationMessageSticker", strArr2[0]);
                                                                    L0 = wi6.L0(2131753921);
                                                                } else {
                                                                    Y = wi6.Y(2131747549, "NotificationMessageStickerEmoji", strArr2[0], strArr2[1]);
                                                                    L0 = strArr2[1] + str31 + wi6.L0(2131753921);
                                                                }
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -2023218804:
                                                            i5 = i4;
                                                            if (str3.equals("CHANNEL_MESSAGE_VIDEOS")) {
                                                                Y2 = wi6.Y(2131752334, "ChannelMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Videos", new Object[0]));
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1979538588:
                                                            i5 = i4;
                                                            if (str3.equals("CHANNEL_MESSAGE_DOC")) {
                                                                Y = wi6.Y(2131752335, "ChannelMessageDocument", strArr2[0]);
                                                                L0 = wi6.L0(2131753960);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1979536003:
                                                            i5 = i4;
                                                            if (str3.equals("CHANNEL_MESSAGE_GEO")) {
                                                                Y = wi6.Y(2131752331, "ChannelMessageMap", strArr2[0]);
                                                                L0 = wi6.L0(2131753946);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1979535888:
                                                            i5 = i4;
                                                            if (str3.equals("CHANNEL_MESSAGE_GIF")) {
                                                                Y = wi6.Y(2131752333, "ChannelMessageGIF", strArr2[0]);
                                                                L0 = wi6.L0(2131753956);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1969004705:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_ADD_MEMBER")) {
                                                                Y2 = wi6.Y(2131747627, "NotificationGroupAddMember", strArr2[0], strArr2[1], strArr2[2]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1946699248:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_JOINED")) {
                                                                Y2 = wi6.Y(2131747625, "NotificationGroupAddSelfMega", strArr2[0], strArr2[1]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1891964556:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_MESSAGE_TODO_APPEND")) {
                                                                Y2 = wi6.Z(2131747574, strArr2[0], strArr2[1], strArr2[2]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1833440864:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_MESSAGE_GIVEAWAY_STARS")) {
                                                                try {
                                                                    i13 = Integer.parseInt(strArr2[2]);
                                                                } catch (Exception unused) {
                                                                    i13 = 1;
                                                                }
                                                                Y = wi6.Z(2131747603, strArr2[0], strArr2[1], wi6.G(i13, "AmongWinners", new Object[0]), strArr2[3]);
                                                                L0 = wi6.L0(2131753479);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1717283471:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_REQ_JOINED")) {
                                                                Y2 = wi6.Y(2131743246, "UserAcceptedToGroupPushWithGroup", strArr2[0], strArr2[1]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1646640058:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_VOICECHAT_START")) {
                                                                Y2 = wi6.Y(2131747623, "NotificationGroupCreatedCall", strArr2[0], strArr2[1]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1633328296:
                                                            i5 = i4;
                                                            if (str3.equals("PINNED_PAID_MEDIA")) {
                                                                int parseInt = Integer.parseInt(strArr2[1]);
                                                                reactedText = wi6.G(parseInt, "NotificationPinnedPaidMedia", strArr2[0]);
                                                                str21 = wi6.G(parseInt, "NotificationPinnedPaidMedia", strArr2[0]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1528047021:
                                                            i5 = i4;
                                                            if (str3.equals("CHAT_MESSAGES")) {
                                                                Y2 = wi6.Y(2131747624, "NotificationGroupAlbum", strArr2[0], strArr2[1]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1507149394:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_RECURRING_PAY")) {
                                                                Y = wi6.Y(2131747560, "NotificationMessageRecurringPay", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746991);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1493579426:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_AUDIO")) {
                                                                Y = wi6.Z(2131747607, strArr2[0]);
                                                                L0 = wi6.L0(2131753967);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1482481933:
                                                            i5 = i4;
                                                            break;
                                                        case -1480102982:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_PHOTO")) {
                                                                Y = wi6.Y(2131747563, "NotificationMessagePhoto", strArr2[0]);
                                                                L0 = wi6.L0(2131753933);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1478041834:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_ROUND")) {
                                                                Y = wi6.Y(2131747559, "NotificationMessageRound", strArr2[0]);
                                                                L0 = wi6.L0(2131753926);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1476974979:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_STORY")) {
                                                                Y = wi6.Y(2131747524, "NotificationStory", strArr2[0]);
                                                                L0 = wi6.L0(2131744216);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1474543101:
                                                            i5 = i4;
                                                            if (str3.equals("MESSAGE_VIDEO")) {
                                                                Y = wi6.Y(2131747539, "NotificationMessageVideo", strArr2[0]);
                                                                L0 = wi6.L0(2131753918);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1465695932:
                                                            i5 = i4;
                                                            if (str3.equals("ENCRYPTION_ACCEPT")) {
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1428026623:
                                                            if (str3.equals("CONF_CALL_MISSED")) {
                                                                i5 = i4;
                                                                VoIPGroupNotification.hideByCallId(a.b, i5, jSONObject9.getLong("call_id"));
                                                                int parseInt2 = Integer.parseInt(strArr2[1]);
                                                                Y2 = parseInt2 <= 0 ? wi6.Z(2131747713, strArr2[0]) : wi6.J(parseInt2, "NotificationActionMissedCallConferenceOther", strArr2[0]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1374906292:
                                                            if (str3.equals("ENCRYPTED_MESSAGE")) {
                                                                Y2 = wi6.L0(2131742211);
                                                                str14 = wi6.L0(2131745283);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1372940586:
                                                            if (str3.equals("CHAT_RETURNED")) {
                                                                Y2 = wi6.Y(2131747626, "NotificationGroupAddSelf", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1264245338:
                                                            if (str3.equals("PINNED_INVOICE")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747686, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747688, strArr2[0], strArr2[1]) : wi6.Z(2131747687, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1236154001:
                                                            if (str3.equals("CHANNEL_MESSAGE_DOCS")) {
                                                                Y2 = wi6.Y(2131752334, "ChannelMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Files", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1236086700:
                                                            if (str3.equals("CHANNEL_MESSAGE_FWDS")) {
                                                                Y2 = wi6.Y(2131752334, "ChannelMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "ForwardedMessageCount", new Object[0]).toLowerCase());
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1236077786:
                                                            if (str3.equals("CHANNEL_MESSAGE_GAME")) {
                                                                Y = wi6.Y(2131747598, "NotificationMessageGame", strArr2[0]);
                                                                L0 = wi6.L0(2131753957);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1235796237:
                                                            if (str3.equals("CHANNEL_MESSAGE_POLL")) {
                                                                Y = wi6.Z(2131752327, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746777);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1235760759:
                                                            if (str3.equals("CHANNEL_MESSAGE_QUIZ")) {
                                                                Y = wi6.Y(2131752326, "ChannelMessageQuiz2", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746037);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1235686303:
                                                            break;
                                                        case -1235677318:
                                                            if (str3.equals("CHANNEL_MESSAGE_TODO")) {
                                                                Y = wi6.Z(2131752322, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131743584);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1198046100:
                                                            if (str3.equals("MESSAGE_VIDEO_SECRET")) {
                                                                Y = wi6.Y(2131747557, "NotificationMessageSDVideo", strArr2[0]);
                                                                L0 = wi6.L0(2131753961);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1124254527:
                                                            if (str3.equals("CHAT_MESSAGE_CONTACT")) {
                                                                Y = wi6.Y(2131747592, "NotificationMessageGroupContact2", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131753964);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1085137927:
                                                            if (str3.equals("PINNED_GAME")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747698, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747703, strArr2[0], strArr2[1]) : wi6.Z(2131747702, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1084856378:
                                                            if (str3.equals("PINNED_POLL")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747674, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747676, strArr2[0], strArr2[2], strArr2[1]) : wi6.Z(2131747675, strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1084820900:
                                                            if (str3.equals("PINNED_QUIZ")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747671, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747673, strArr2[0], strArr2[2], strArr2[1]) : wi6.Z(2131747672, strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1084746444:
                                                            if (str3.equals("PINNED_TEXT")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747659, "NotificationActionPinnedTextUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747661, "NotificationActionPinnedText", strArr2[0], strArr2[1], strArr2[2]) : wi6.Y(2131747660, "NotificationActionPinnedTextChannel", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -1084737459:
                                                            if (str3.equals("PINNED_TODO")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747656, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747658, strArr2[0], strArr2[2], strArr2[1]) : wi6.Z(2131747657, strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -947756761:
                                                            if (str3.equals("CHANNEL_MESSAGE_TODO_DONE")) {
                                                                Y2 = wi6.Z(2131752320, strArr2[0], strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -891852842:
                                                            if (str3.equals("STORY_HIDDEN_AUTHOR")) {
                                                                G = wi6.G(1, "StoryNotificationHidden", new Object[0]);
                                                                str22 = G;
                                                                i5 = i4;
                                                                i11 = i18;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -819729482:
                                                            if (str3.equals("PINNED_STICKER")) {
                                                                Y2 = j8 > j2 ? (strArr2.length <= 1 || TextUtils.isEmpty(strArr2[1])) ? wi6.Y(2131747662, "NotificationActionPinnedStickerUser", strArr2[0]) : wi6.Y(2131747663, "NotificationActionPinnedStickerEmojiUser", strArr2[0], strArr2[1]) : z6 ? (strArr2.length <= 2 || TextUtils.isEmpty(strArr2[2])) ? wi6.Y(2131747667, "NotificationActionPinnedSticker", strArr2[0], strArr2[1]) : wi6.Y(2131747665, "NotificationActionPinnedStickerEmoji", strArr2[0], strArr2[2], strArr2[1]) : (strArr2.length <= 1 || TextUtils.isEmpty(strArr2[1])) ? wi6.Y(2131747666, "NotificationActionPinnedStickerChannel", strArr2[0]) : wi6.Y(2131747664, "NotificationActionPinnedStickerEmojiChannel", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -772141857:
                                                            break;
                                                        case -706345256:
                                                            if (str3.equals("MESSAGE_UNIQUE_STARGIFT")) {
                                                                str23 = strArr2[0];
                                                                Z = wi6.Z(2131747545, str23);
                                                                L02 = wi6.L0(2131749796);
                                                                str20 = str23;
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Z;
                                                                str21 = L02;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -638310039:
                                                            String str32 = str7;
                                                            if (str3.equals("CHANNEL_MESSAGE_STICKER")) {
                                                                if (strArr2.length <= 1 || TextUtils.isEmpty(strArr2[1])) {
                                                                    Y = wi6.Y(2131752324, "ChannelMessageSticker", strArr2[0]);
                                                                    L0 = wi6.L0(2131753921);
                                                                } else {
                                                                    Y = wi6.Y(2131752323, "ChannelMessageStickerEmoji", strArr2[0], strArr2[1]);
                                                                    L0 = strArr2[1] + str32 + wi6.L0(2131753921);
                                                                }
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -590403924:
                                                            if (str3.equals("PINNED_GAME_SCORE")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747699, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747701, strArr2[0], strArr2[1]) : wi6.Z(2131747700, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -589196239:
                                                            if (str3.equals("PINNED_DOC")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747704, "NotificationActionPinnedFileUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747706, "NotificationActionPinnedFile", strArr2[0], strArr2[1]) : wi6.Y(2131747705, "NotificationActionPinnedFileChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -589193654:
                                                            if (str3.equals("PINNED_GEO")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747692, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747697, strArr2[0], strArr2[1]) : wi6.Z(2131747696, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -589193539:
                                                            if (str3.equals("PINNED_GIF")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747689, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747691, strArr2[0], strArr2[1]) : wi6.Z(2131747690, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -573031834:
                                                            break;
                                                        case -455004278:
                                                            if (str3.equals("MESSAGE_WALLPAPER")) {
                                                                Y = wi6.Y(2131754557, "ActionSetWallpaperForThisChat", strArr2[0]);
                                                                L0 = wi6.L0(2131742327);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -440169325:
                                                            if (str3.equals("AUTH_UNKNOWN")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -412748110:
                                                            if (str3.equals("CHAT_DELETE_YOU")) {
                                                                Y2 = wi6.Y(2131747616, "NotificationGroupKickYou", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -346082433:
                                                            if (str3.equals("CHANNEL_MESSAGE_TODO_APPEND")) {
                                                                Y2 = wi6.Z(2131752321, strArr2[0], strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -242433887:
                                                            if (str3.equals("MESSAGE_SAME_WALLPAPER")) {
                                                                Y = wi6.Y(2131754560, "ActionSetSameWallpaperForThisChat", strArr2[0]);
                                                                L0 = wi6.L0(2131742325);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -228518075:
                                                            if (str3.equals("MESSAGE_GEOLIVE")) {
                                                                Y = wi6.Y(2131747570, "NotificationMessageLiveLocation", strArr2[0]);
                                                                L0 = wi6.L0(2131753951);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -213586509:
                                                            if (str3.equals("ENCRYPTION_REQUEST")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -115582002:
                                                            if (str3.equals("CHAT_MESSAGE_INVOICE")) {
                                                                Y = wi6.Y(2131747587, "NotificationMessageGroupInvoice", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131746991);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -112621464:
                                                            if (str3.equals("CONTACT_JOINED")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -108522133:
                                                            if (str3.equals("AUTH_REGION")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -107572034:
                                                            if (str3.equals("MESSAGE_SCREENSHOT")) {
                                                                Y2 = wi6.L0(2131754528).replace("un1", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -77243824:
                                                            if (str3.equals("MESSAGE_SUGGEST_BIRTHDAY")) {
                                                                Y2 = wi6.Z(2131747548, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -40534265:
                                                            if (str3.equals("CHAT_DELETE_MEMBER")) {
                                                                Y2 = wi6.Y(2131747617, "NotificationGroupKickMember", strArr2[0], strArr2[1], strArr2.length <= 2 ? str8 : strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case -35560251:
                                                            if (str3.equals("CHANNEL_MESSAGE_PAID_MEDIA")) {
                                                                int parseInt3 = Integer.parseInt(strArr2[1]);
                                                                Y = wi6.G(parseInt3, "NotificationChannelMessagePaidMedia", strArr2[0]);
                                                                L0 = wi6.G(parseInt3, "NotificationPaidMedia", new Object[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 52369421:
                                                            if (str3.equals("REACT_TEXT")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 65254746:
                                                            if (str3.equals("CHAT_ADD_YOU")) {
                                                                i5 = i4;
                                                                Y2 = wi6.Y(2131747610, "NotificationInvitedToGroup", strArr2[0], strArr2[1]);
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 120441350:
                                                            if (str3.equals("PINNED_GIVEAWAY")) {
                                                                Y2 = wi6.Z(2131747534, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 141040782:
                                                            if (str3.equals("CHAT_LEFT")) {
                                                                Y2 = wi6.Y(2131747615, "NotificationGroupLeftMember", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 172201318:
                                                            if (str3.equals("MESSAGE_GRAM_TRANSFER_UNKNOWN_COMMENT")) {
                                                                boolean startsWith = str3.startsWith("MESSAGE_GRAM_TRANSFER_UNKNOWN");
                                                                boolean endsWith = str3.endsWith("_COMMENT");
                                                                if (strArr2 != null) {
                                                                    if (strArr2.length >= (endsWith ? 3 : 2)) {
                                                                        str21 = wi6.Z(startsWith ? endsWith ? 2131747628 : 2131747629 : endsWith ? 2131747631 : 2131747632, strArr2);
                                                                        i5 = i4;
                                                                        i11 = i10;
                                                                        str19 = str14;
                                                                        str20 = str30;
                                                                        obj = "STORY_NOTEXT";
                                                                        z14 = false;
                                                                        z15 = false;
                                                                        str22 = str21;
                                                                        break;
                                                                    }
                                                                }
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 191667248:
                                                            if (str3.equals("CHAT_MESSAGE_PAID_MEDIA")) {
                                                                int parseInt4 = Integer.parseInt(strArr2[2]);
                                                                Y = wi6.G(parseInt4, "NotificationChatMessagePaidMedia", strArr2[0], strArr2[1]);
                                                                L0 = wi6.G(parseInt4, "NotificationPaidMedia", new Object[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 202550149:
                                                            if (str3.equals("CHAT_VOICECHAT_INVITE")) {
                                                                Y2 = wi6.Y(2131747619, "NotificationGroupInvitedToCall", strArr2[0], strArr2[1], strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 309993049:
                                                            if (str3.equals("CHAT_MESSAGE_DOC")) {
                                                                Y = wi6.Y(2131747591, "NotificationMessageGroupDocument", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753960);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 309995634:
                                                            if (str3.equals("CHAT_MESSAGE_GEO")) {
                                                                Y = wi6.Y(2131747585, "NotificationMessageGroupMap", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753946);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 309995749:
                                                            if (str3.equals("CHAT_MESSAGE_GIF")) {
                                                                Y = wi6.Y(2131747588, "NotificationMessageGroupGif", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753956);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 320532812:
                                                            if (str3.equals("MESSAGES")) {
                                                                Y2 = wi6.Z(2131747608, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 328933854:
                                                            if (str3.equals("CHAT_MESSAGE_STICKER")) {
                                                                if (strArr2.length <= 2 || TextUtils.isEmpty(strArr2[2])) {
                                                                    Y = wi6.Y(2131747578, "NotificationMessageGroupSticker", strArr2[0], strArr2[1]);
                                                                    L0 = strArr2[1] + str7 + wi6.L0(2131753921);
                                                                } else {
                                                                    Y = wi6.Y(2131747577, "NotificationMessageGroupStickerEmoji", strArr2[0], strArr2[1], strArr2[2]);
                                                                    L0 = strArr2[2] + str7 + wi6.L0(2131753921);
                                                                }
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 331340546:
                                                            if (str3.equals("CHANNEL_MESSAGE_AUDIO")) {
                                                                Y = wi6.Y(2131752337, "ChannelMessageAudio", strArr2[0]);
                                                                L0 = wi6.L0(2131753967);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 342406591:
                                                            if (str3.equals("CHAT_VOICECHAT_END")) {
                                                                Y2 = wi6.Y(2131747622, "NotificationGroupEndedCall", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 344816990:
                                                            if (str3.equals("CHANNEL_MESSAGE_PHOTO")) {
                                                                Y = wi6.Y(2131752328, "ChannelMessagePhoto", strArr2[0]);
                                                                L0 = wi6.L0(2131753933);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 346878138:
                                                            if (str3.equals("CHANNEL_MESSAGE_ROUND")) {
                                                                Y = wi6.Y(2131752325, "ChannelMessageRound", strArr2[0]);
                                                                L0 = wi6.L0(2131753926);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 347944993:
                                                            if (str3.equals("CHANNEL_MESSAGE_STORY")) {
                                                                Y = wi6.Y(2131747646, "NotificationChannelStory", strArr2[0]);
                                                                L0 = wi6.L0(2131744216);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 350376871:
                                                            if (str3.equals("CHANNEL_MESSAGE_VIDEO")) {
                                                                Y = wi6.Y(2131752319, "ChannelMessageVideo", strArr2[0]);
                                                                L0 = wi6.L0(2131753918);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 469501563:
                                                            if (str3.equals("MESSAGE_GRAM_TRANSFER")) {
                                                                boolean startsWith2 = str3.startsWith("MESSAGE_GRAM_TRANSFER_UNKNOWN");
                                                                boolean endsWith2 = str3.endsWith("_COMMENT");
                                                                if (strArr2 != null) {
                                                                }
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 510462069:
                                                            if (str3.equals("MESSAGE_GIFTCODE")) {
                                                                Y2 = wi6.Y(2131747595, "NotificationMessageGiftCode", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Months", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 608430149:
                                                            if (str3.equals("CHAT_VOICECHAT_INVITE_YOU")) {
                                                                Y2 = wi6.Y(2131747618, "NotificationGroupInvitedYouToCall", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 615714517:
                                                            if (str3.equals("MESSAGE_PHOTO_SECRET")) {
                                                                Y = wi6.Y(2131747558, "NotificationMessageSDPhoto", strArr2[0]);
                                                                L0 = wi6.L0(2131753962);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 662207611:
                                                            if (str3.equals("MESSAGE_GRAM_TRANSFER_COMMENT")) {
                                                                boolean startsWith22 = str3.startsWith("MESSAGE_GRAM_TRANSFER_UNKNOWN");
                                                                boolean endsWith22 = str3.endsWith("_COMMENT");
                                                                if (strArr2 != null) {
                                                                }
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 702966260:
                                                            if (str3.equals("MESSAGE_STARGIFT_UNPACK_UPGRADE")) {
                                                                str23 = strArr2[0];
                                                                Z = wi6.Z(2131747541, str23);
                                                                L02 = wi6.L0(2131749790);
                                                                str20 = str23;
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Z;
                                                                str21 = L02;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 715508879:
                                                            if (str3.equals("PINNED_AUDIO")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747650, "NotificationActionPinnedVoiceUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747652, "NotificationActionPinnedVoice", strArr2[0], strArr2[1]) : wi6.Y(2131747651, "NotificationActionPinnedVoiceChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 728985323:
                                                            if (str3.equals("PINNED_PHOTO")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747677, "NotificationActionPinnedPhotoUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747679, "NotificationActionPinnedPhoto", strArr2[0], strArr2[1]) : wi6.Y(2131747678, "NotificationActionPinnedPhotoChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 731046471:
                                                            if (str3.equals("PINNED_ROUND")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747668, "NotificationActionPinnedRoundUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747670, "NotificationActionPinnedRound", strArr2[0], strArr2[1]) : wi6.Y(2131747669, "NotificationActionPinnedRoundChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 734545204:
                                                            if (str3.equals("PINNED_VIDEO")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747653, "NotificationActionPinnedVideoUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747655, "NotificationActionPinnedVideo", strArr2[0], strArr2[1]) : wi6.Y(2131747654, "NotificationActionPinnedVideoChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 802032552:
                                                            if (str3.equals("MESSAGE_CONTACT")) {
                                                                Y = wi6.Z(2131747602, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753964);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 860688476:
                                                            if (str3.equals("CHAT_MESSAGE_TODO_DONE")) {
                                                                Y2 = wi6.Z(2131747573, strArr2[0], strArr2[1], strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 901537717:
                                                            if (str3.equals("CHANNEL_MESSAGE_GIVEAWAY_STARS")) {
                                                                try {
                                                                    i14 = Integer.parseInt(strArr2[1]);
                                                                } catch (Exception unused2) {
                                                                    i14 = 1;
                                                                }
                                                                Y = wi6.Z(2131747605, strArr2[0], wi6.G(i14, "AmongWinners", new Object[0]), strArr2[2]);
                                                                L0 = wi6.L0(2131753479);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 954623703:
                                                            if (str3.equals("MESSAGE_GIVEAWAY")) {
                                                                Y2 = wi6.Y(2131747594, "NotificationMessageGiveaway", strArr2[0], strArr2[1], strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 977076186:
                                                            if (str3.equals("MESSAGE_STARGIFT")) {
                                                                str23 = strArr2[0];
                                                                Z = wi6.J(Integer.parseInt(strArr2[1]), "NotificationMessageStarGift", strArr2[0]);
                                                                L02 = wi6.I(Integer.parseInt(strArr2[1]), "Gift2Notification");
                                                                str20 = str23;
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Z;
                                                                str21 = L02;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 991498806:
                                                            if (str3.equals("PINNED_GEOLIVE")) {
                                                                Y2 = j8 > j2 ? wi6.Z(2131747693, strArr2[0], strArr2[1]) : z6 ? wi6.Z(2131747695, strArr2[0], strArr2[1]) : wi6.Z(2131747694, strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1007364121:
                                                            if (str3.equals("CHANNEL_MESSAGE_GAME_SCORE")) {
                                                                i5 = i4;
                                                                z14 = false;
                                                                Y2 = wi6.Y(2131747597, "NotificationMessageGameScored", strArr2[0], strArr2[1], strArr2[2]);
                                                                z15 = false;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1019850010:
                                                            if (str3.equals("CHAT_MESSAGE_DOCS")) {
                                                                Y2 = wi6.Y(2131747621, "NotificationGroupFew", strArr2[0], strArr2[1], wi6.G(Utilities.z(strArr2[2]).intValue(), "Files", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1019917311:
                                                            if (str3.equals("CHAT_MESSAGE_FWDS")) {
                                                                Y2 = wi6.Y(2131747620, "NotificationGroupForwardedFew", strArr2[0], strArr2[1], wi6.G(Utilities.z(strArr2[2]).intValue(), "messages", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1019926225:
                                                            if (str3.equals("CHAT_MESSAGE_GAME")) {
                                                                Y = wi6.Y(2131747590, "NotificationMessageGroupGame", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131753957);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1020207774:
                                                            if (str3.equals("CHAT_MESSAGE_POLL")) {
                                                                Y = wi6.Z(2131747581, strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131746777);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1020243252:
                                                            if (str3.equals("CHAT_MESSAGE_QUIZ")) {
                                                                Y = wi6.Y(2131747580, "NotificationMessageGroupQuiz2", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131746756);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1020317708:
                                                            if (str3.equals("CHAT_MESSAGE_TEXT")) {
                                                                Y = wi6.Y(2131747576, "NotificationMessageGroupText", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = strArr2[2];
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1020326693:
                                                            if (str3.equals("CHAT_MESSAGE_TODO")) {
                                                                Y = wi6.Z(2131747575, strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131743584);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1054583304:
                                                            if (str3.equals("MESSAGE_STORY_MENTION")) {
                                                                Y2 = wi6.L0(2131744073);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060282259:
                                                            if (str3.equals("MESSAGE_DOCS")) {
                                                                Y2 = wi6.Y(2131747600, "NotificationMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Files", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060349560:
                                                            if (str3.equals("MESSAGE_FWDS")) {
                                                                Y2 = wi6.Y(2131747599, "NotificationMessageForwardFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "messages", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060358474:
                                                            if (str3.equals("MESSAGE_GAME")) {
                                                                Y = wi6.Y(2131747598, "NotificationMessageGame", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753957);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060640023:
                                                            if (str3.equals("MESSAGE_POLL")) {
                                                                Y = wi6.Z(2131747562, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746777);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060675501:
                                                            if (str3.equals("MESSAGE_QUIZ")) {
                                                                Y = wi6.Z(2131747561, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746037);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060749957:
                                                            if (str3.equals("MESSAGE_TEXT")) {
                                                                Y = wi6.Y(2131747547, "NotificationMessageText", strArr2[0], strArr2[1]);
                                                                L0 = strArr2[1];
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1060758942:
                                                            if (str3.equals("MESSAGE_TODO")) {
                                                                Y = wi6.Z(2131747546, strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131743584);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1073049781:
                                                            if (str3.equals("PINNED_NOTEXT")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747680, "NotificationActionPinnedNoTextUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747682, "NotificationActionPinnedNoText", strArr2[0], strArr2[1]) : wi6.Y(2131747681, "NotificationActionPinnedNoTextChannel", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1078101399:
                                                            if (str3.equals("CHAT_TITLE_EDITED")) {
                                                                Y2 = wi6.Y(2131747637, "NotificationEditedGroupName", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1110103437:
                                                            if (str3.equals("CHAT_MESSAGE_NOTEXT")) {
                                                                Y = wi6.Y(2131747583, "NotificationMessageGroupNoText", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131748272);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1144183001:
                                                            if (str3.equals("MESSAGE_GIVEAWAY_STARS")) {
                                                                try {
                                                                    i15 = Integer.parseInt(strArr2[1]);
                                                                } catch (Exception unused3) {
                                                                    i15 = 1;
                                                                }
                                                                Y2 = wi6.Z(2131747551, strArr2[0], wi6.G(i15, "AmongWinners", new Object[0]), strArr2[2]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1151995881:
                                                            if (str3.equals("MESSAGE_PAID_MEDIA")) {
                                                                int parseInt5 = Integer.parseInt(strArr2[1]);
                                                                Y = wi6.G(parseInt5, "NotificationMessagePaidMedia", strArr2[0]);
                                                                L0 = wi6.G(parseInt5, "NotificationPaidMedia", new Object[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1160762272:
                                                            if (str3.equals("CHAT_MESSAGE_PHOTOS")) {
                                                                Y2 = wi6.Y(2131747621, "NotificationGroupFew", strArr2[0], strArr2[1], wi6.G(Utilities.z(strArr2[2]).intValue(), "Photos", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1172918249:
                                                            if (str3.equals("CHANNEL_MESSAGE_GEOLIVE")) {
                                                                Y = wi6.Y(2131752332, "ChannelMessageLiveLocation", strArr2[0]);
                                                                L0 = wi6.L0(2131753951);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1234591620:
                                                            if (str3.equals("CHAT_MESSAGE_GAME_SCORE")) {
                                                                Y2 = wi6.Y(2131747589, "NotificationMessageGroupGameScored", strArr2[0], strArr2[1], strArr2[2], strArr2[3]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1281128640:
                                                            if (str3.equals("MESSAGE_DOC")) {
                                                                Y = wi6.Y(2131747601, "NotificationMessageDocument", strArr2[0]);
                                                                L0 = wi6.L0(2131753960);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1281131225:
                                                            if (str3.equals("MESSAGE_GEO")) {
                                                                Y = wi6.Y(2131747569, "NotificationMessageMap", strArr2[0]);
                                                                L0 = wi6.L0(2131753946);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1281131340:
                                                            if (str3.equals("MESSAGE_GIF")) {
                                                                Y = wi6.Y(2131747596, "NotificationMessageGif", strArr2[0]);
                                                                L0 = wi6.L0(2131753956);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1310789062:
                                                            if (str3.equals("MESSAGE_NOTEXT")) {
                                                                Y = wi6.Y(2131747567, "NotificationMessageNoText", strArr2[0]);
                                                                L0 = wi6.L0(2131748272);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1333118583:
                                                            if (str3.equals("CHAT_MESSAGE_VIDEOS")) {
                                                                Y2 = wi6.Y(2131747621, "NotificationGroupFew", strArr2[0], strArr2[1], wi6.G(Utilities.z(strArr2[2]).intValue(), "Videos", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1361447897:
                                                            if (str3.equals("MESSAGE_PHOTOS")) {
                                                                Y2 = wi6.Y(2131747600, "NotificationMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Photos", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1369266398:
                                                            if (str3.equals("CHAT_MESSAGE_GIVEAWAY")) {
                                                                Y = wi6.Y(2131747604, "NotificationMessageChatGiveaway", strArr2[0], strArr2[1], strArr2[2], strArr2[3]);
                                                                L0 = wi6.L0(2131753479);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1420317335:
                                                            if (str3.equals("MESSAGE_STARGIFT_UPGRADE")) {
                                                                str23 = strArr2[0];
                                                                Z = wi6.Z(2131747540, str23);
                                                                L02 = wi6.L0(2131749789);
                                                                str20 = str23;
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Z;
                                                                str21 = L02;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1449476787:
                                                            if (str3.equals("CHANNEL_MESSAGE_GIVEAWAY")) {
                                                                Y = wi6.Y(2131747606, "NotificationMessageChannelGiveaway", strArr2[0], strArr2[1], strArr2[2]);
                                                                L0 = wi6.L0(2131753479);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1498266155:
                                                            if (str3.equals("PHONE_CALL_MISSED")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1533804208:
                                                            if (str3.equals("MESSAGE_VIDEOS")) {
                                                                Y2 = wi6.Y(2131747600, "NotificationMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Videos", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1540131626:
                                                            if (str3.equals("MESSAGE_PLAYLIST")) {
                                                                Y2 = wi6.Y(2131747600, "NotificationMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "MusicFiles", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1547988151:
                                                            if (str3.equals("CHAT_MESSAGE_AUDIO")) {
                                                                Y = wi6.Y(2131747593, "NotificationMessageGroupAudio", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753967);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1561464595:
                                                            if (str3.equals("CHAT_MESSAGE_PHOTO")) {
                                                                Y = wi6.Y(2131747582, "NotificationMessageGroupPhoto", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753933);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1563525743:
                                                            if (str3.equals("CHAT_MESSAGE_ROUND")) {
                                                                Y = wi6.Y(2131747579, "NotificationMessageGroupRound", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753926);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1564592598:
                                                            if (str3.equals("CHAT_MESSAGE_STORY")) {
                                                                Y = wi6.Y(2131747641, "NotificationChatStory", strArr2[0]);
                                                                L0 = wi6.L0(2131744216);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1567024476:
                                                            if (str3.equals("CHAT_MESSAGE_VIDEO")) {
                                                                Y = wi6.Y(2131747572, "NotificationMessageGroupVideo", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753918);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1810705077:
                                                            if (str3.equals("MESSAGE_INVOICE")) {
                                                                Y = wi6.Y(2131747571, "NotificationMessageInvoice", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131746991);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1815177512:
                                                            if (str3.equals("CHANNEL_MESSAGES")) {
                                                                Y2 = wi6.Y(2131752338, "ChannelMessageAlbum", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1837240696:
                                                            if (str3.equals("CHAT_REACT_PAID_MEDIA")) {
                                                                int parseInt6 = Integer.parseInt(strArr2[1]);
                                                                reactedText = wi6.G(parseInt6, "NotificationPinnedPaidMedia", strArr2[0]);
                                                                str21 = wi6.G(parseInt6, "NotificationPinnedPaidMedia", strArr2[0]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1954774321:
                                                            if (str3.equals("CHAT_MESSAGE_PLAYLIST")) {
                                                                Y2 = wi6.Y(2131747621, "NotificationGroupFew", strArr2[0], strArr2[1], wi6.G(Utilities.z(strArr2[2]).intValue(), "MusicFiles", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 1963241394:
                                                            if (str3.equals("LOCKED_MESSAGE")) {
                                                                i5 = i4;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = z14;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                str21 = null;
                                                                str22 = null;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2008915478:
                                                            if (str3.equals("STORY_LIVE")) {
                                                                G = wi6.L0(2131744100);
                                                                str22 = G;
                                                                i5 = i4;
                                                                i11 = i18;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2014789757:
                                                            if (str3.equals("CHAT_PHOTO_EDITED")) {
                                                                Y2 = wi6.Y(2131747636, "NotificationEditedGroupPhoto", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2022049433:
                                                            if (str3.equals("PINNED_CONTACT")) {
                                                                Y2 = j8 > j2 ? wi6.Y(2131747707, "NotificationActionPinnedContactUser", strArr2[0], strArr2[1]) : z6 ? wi6.Y(2131747709, "NotificationActionPinnedContact2", strArr2[0], strArr2[2], strArr2[1]) : wi6.Y(2131747708, "NotificationActionPinnedContactChannel2", strArr2[0], strArr2[1]);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = false;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2034984710:
                                                            if (str3.equals("CHANNEL_MESSAGE_PLAYLIST")) {
                                                                Y2 = wi6.Y(2131752334, "ChannelMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "MusicFiles", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2048733346:
                                                            if (str3.equals("CHANNEL_MESSAGE_NOTEXT")) {
                                                                Y = wi6.Y(2131752329, "ChannelMessageNoText", strArr2[0]);
                                                                L0 = wi6.L0(2131748272);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2099392181:
                                                            if (str3.equals("CHANNEL_MESSAGE_PHOTOS")) {
                                                                Y2 = wi6.Y(2131752334, "ChannelMessageFew", strArr2[0], wi6.G(Utilities.z(strArr2[1]).intValue(), "Photos", new Object[0]));
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                str21 = null;
                                                                z15 = true;
                                                                str22 = Y2;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2103150375:
                                                            if (str3.equals("MESSAGE_STARGIFT_PREPAID_UPGRADE")) {
                                                                str23 = strArr2[0];
                                                                Z = wi6.J(Integer.parseInt(strArr2[1]), "NotificationMessageUniqueStarGiftPrepaidUpgrade", strArr2[0]);
                                                                L02 = wi6.L0(2131749795);
                                                                str20 = str23;
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                obj = "STORY_NOTEXT";
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Z;
                                                                str21 = L02;
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        case 2140162142:
                                                            if (str3.equals("CHAT_MESSAGE_GEOLIVE")) {
                                                                Y = wi6.Y(2131747586, "NotificationMessageGroupLiveLocation", strArr2[0], strArr2[1]);
                                                                L0 = wi6.L0(2131753951);
                                                                i5 = i4;
                                                                i11 = i10;
                                                                str19 = str14;
                                                                str20 = str30;
                                                                z14 = false;
                                                                z15 = false;
                                                                str22 = Y;
                                                                str21 = L0;
                                                                obj = "STORY_NOTEXT";
                                                                break;
                                                            }
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                        default:
                                                            i5 = i4;
                                                            obj = "STORY_NOTEXT";
                                                            z14 = false;
                                                            if (l21.a) {
                                                            }
                                                            z15 = z14;
                                                            i11 = i10;
                                                            str19 = str14;
                                                            str20 = str30;
                                                            str21 = null;
                                                            str22 = null;
                                                            break;
                                                    }
                                                    if (l21.a) {
                                                        j15 = j8;
                                                    } else {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(str);
                                                        sb2.append(" received message notification ");
                                                        sb2.append(str3);
                                                        sb2.append(str16);
                                                        j15 = j8;
                                                        sb2.append(j15);
                                                        sb2.append(" mid = ");
                                                        sb2.append(i11);
                                                        zf4.b(sb2.toString());
                                                    }
                                                    if (str22 != null) {
                                                        boolean z20 = (str3.equals("REACT_STORY") || str3.equals("REACT_STORY_HIDDEN")) ? true : z14;
                                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                        if (z20 && i11 > 0) {
                                                            i11 = -i11;
                                                        }
                                                        tL_message.id = i11;
                                                        tL_message.random_id = j18;
                                                        if (str21 == null) {
                                                            str21 = str22;
                                                        }
                                                        tL_message.message = str21;
                                                        tL_message.date = (int) (j / 1000);
                                                        if (z13) {
                                                            tL_message.action = new TLRPC.TL_messageActionPinMessage();
                                                        }
                                                        if (z9) {
                                                            tL_message.flags |= TLObject.FLAG_31;
                                                        }
                                                        tL_message.dialog_id = j15;
                                                        if (j12 != 0) {
                                                            tL_peerUser = new TLRPC.TL_peerChannel();
                                                            tL_message.peer_id = tL_peerUser;
                                                            tL_peerUser.channel_id = j12;
                                                            i12 = i5;
                                                            j16 = j13;
                                                        } else if (j13 != 0) {
                                                            tL_peerUser = new TLRPC.TL_peerChat();
                                                            tL_message.peer_id = tL_peerUser;
                                                            j16 = j13;
                                                            tL_peerUser.chat_id = j16;
                                                            i12 = i5;
                                                        } else {
                                                            j16 = j13;
                                                            tL_peerUser = new TLRPC.TL_peerUser();
                                                            tL_message.peer_id = tL_peerUser;
                                                            i12 = i5;
                                                            tL_peerUser.user_id = j17;
                                                        }
                                                        tL_message.flags |= 256;
                                                        if (optLong3 != 0) {
                                                            TLRPC.TL_peerChat tL_peerChat2 = new TLRPC.TL_peerChat();
                                                            tL_message.from_id = tL_peerChat2;
                                                            tL_peerChat2.chat_id = j16;
                                                        } else if (j14 != 0) {
                                                            TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                                            tL_message.from_id = tL_peerChannel;
                                                            tL_peerChannel.channel_id = j14;
                                                        } else if (i9 != 0) {
                                                            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                                                            tL_message.from_id = tL_peerUser3;
                                                            tL_peerUser3.user_id = optLong;
                                                        } else {
                                                            tL_message.from_id = tL_peerUser;
                                                        }
                                                        tL_message.mentioned = z19 || z13;
                                                        tL_message.silent = z12;
                                                        tL_message.from_scheduled = z10;
                                                        fc7 fc7Var = new fc7(i12, tL_message, str22, str19, str20, z15, z11, z9, has);
                                                        i5 = i12;
                                                        if (i6 != 0) {
                                                            fc7Var.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                                            TLRPC.MessageReplyHeader messageReplyHeader = fc7Var.k.reply_to;
                                                            messageReplyHeader.forum_topic = true;
                                                            messageReplyHeader.reply_to_top_id = i6;
                                                        }
                                                        fc7Var.J = z20;
                                                        fc7Var.I = !z20 && (str3.startsWith(str17) || str3.startsWith(str18));
                                                        fc7Var.K = str3.equals(obj) || str3.equals("STORY_HIDDEN_AUTHOR");
                                                        fc7Var.N = str3.equals("STORY_LIVE");
                                                        fc7Var.L = str3.equals("MESSAGE_STORY_MENTION");
                                                        fc7Var.M = str3.equals("STORY_HIDDEN_AUTHOR");
                                                        ArrayList arrayList4 = new ArrayList();
                                                        arrayList4.add(fc7Var);
                                                        zf4.b("PushListenerController push notification to NotificationsController of " + tL_message.dialog_id);
                                                        if (!fc7Var.J && !fc7Var.I && !fc7Var.L && !fc7Var.K && !fc7Var.M && !z19 && !z13 && i11 > 0) {
                                                            bm.g3(new Runnable() { // from class: j99
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    PushListenerController.lambda$processRemoteMessage$5(i5, j15, i11);
                                                                }
                                                            });
                                                        }
                                                        vy7.n(i5).K(arrayList4, true, true, countDownLatch);
                                                        ConnectionsManager.onInternalPushReceived(i5);
                                                        ConnectionsManager.getInstance(i5).resumeNetworkMaybe();
                                                        break;
                                                    }
                                                } else {
                                                    str16 = " for dialogId = ";
                                                    obj = "STORY_NOTEXT";
                                                    str17 = "REACT_";
                                                    str18 = "CHAT_REACT_";
                                                    j14 = optLong2;
                                                    z12 = z7;
                                                    z13 = z8;
                                                    i5 = i4;
                                                    z14 = false;
                                                    reactedText = getReactedText(str3, strArr2);
                                                    z15 = false;
                                                    i11 = i10;
                                                    str19 = str14;
                                                    str20 = str15;
                                                    str21 = null;
                                                }
                                                str22 = reactedText;
                                                if (l21.a) {
                                                }
                                                if (str22 != null) {
                                                }
                                            } else {
                                                if (str3.startsWith("CHANNEL_")) {
                                                    str14 = str29;
                                                    j13 = j10;
                                                    z8 = false;
                                                    str15 = null;
                                                    z9 = false;
                                                    z10 = z16;
                                                    z11 = true;
                                                    if (str3.startsWith("REACT_")) {
                                                    }
                                                    str16 = " for dialogId = ";
                                                    obj = "STORY_NOTEXT";
                                                    str17 = "REACT_";
                                                    str18 = "CHAT_REACT_";
                                                    j14 = optLong2;
                                                    z12 = z7;
                                                    z13 = z8;
                                                    i5 = i4;
                                                    z14 = false;
                                                    reactedText = getReactedText(str3, strArr2);
                                                    z15 = false;
                                                    i11 = i10;
                                                    str19 = str14;
                                                    str20 = str15;
                                                    str21 = null;
                                                    str22 = reactedText;
                                                    if (l21.a) {
                                                    }
                                                    if (str22 != null) {
                                                    }
                                                }
                                                str14 = str29;
                                                j13 = j10;
                                                z8 = false;
                                                str15 = null;
                                                z9 = false;
                                                z10 = z16;
                                                z11 = false;
                                                if (str3.startsWith("REACT_")) {
                                                }
                                                str16 = " for dialogId = ";
                                                obj = "STORY_NOTEXT";
                                                str17 = "REACT_";
                                                str18 = "CHAT_REACT_";
                                                j14 = optLong2;
                                                z12 = z7;
                                                z13 = z8;
                                                i5 = i4;
                                                z14 = false;
                                                reactedText = getReactedText(str3, strArr2);
                                                z15 = false;
                                                i11 = i10;
                                                str19 = str14;
                                                str20 = str15;
                                                str21 = null;
                                                str22 = reactedText;
                                                if (l21.a) {
                                                }
                                                if (str22 != null) {
                                                }
                                            }
                                        } else if (moc.A(j8)) {
                                            str29 = str29 + " @ " + strArr2[1];
                                            str14 = str29;
                                            j13 = j10;
                                            z8 = false;
                                            str15 = null;
                                            z9 = false;
                                            z10 = z16;
                                            z11 = false;
                                            if (str3.startsWith("REACT_")) {
                                            }
                                            str16 = " for dialogId = ";
                                            obj = "STORY_NOTEXT";
                                            str17 = "REACT_";
                                            str18 = "CHAT_REACT_";
                                            j14 = optLong2;
                                            z12 = z7;
                                            z13 = z8;
                                            i5 = i4;
                                            z14 = false;
                                            reactedText = getReactedText(str3, strArr2);
                                            z15 = false;
                                            i11 = i10;
                                            str19 = str14;
                                            str20 = str15;
                                            str21 = null;
                                            str22 = reactedText;
                                            if (l21.a) {
                                            }
                                            if (str22 != null) {
                                            }
                                        } else {
                                            boolean z21 = j12 != 0;
                                            str14 = strArr2[1];
                                            j13 = j10;
                                            z9 = z21;
                                            z10 = z16;
                                            z11 = false;
                                            str15 = str29;
                                            z8 = false;
                                            if (str3.startsWith("REACT_")) {
                                            }
                                            str16 = " for dialogId = ";
                                            obj = "STORY_NOTEXT";
                                            str17 = "REACT_";
                                            str18 = "CHAT_REACT_";
                                            j14 = optLong2;
                                            z12 = z7;
                                            z13 = z8;
                                            i5 = i4;
                                            z14 = false;
                                            reactedText = getReactedText(str3, strArr2);
                                            z15 = false;
                                            i11 = i10;
                                            str19 = str14;
                                            str20 = str15;
                                            str21 = null;
                                            str22 = reactedText;
                                            if (l21.a) {
                                            }
                                            if (str22 != null) {
                                            }
                                        }
                                        th = th8;
                                        i2 = i5;
                                        str4 = str5;
                                        i = -1;
                                        if (i2 != i) {
                                            ConnectionsManager.onInternalPushReceived(i2);
                                            ConnectionsManager.getInstance(i2).resumeNetworkMaybe();
                                            countDownLatch.countDown();
                                        } else {
                                            onDecryptError();
                                        }
                                        if (l21.a) {
                                            zf4.d("error in loc_key = " + str3 + " json " + str4);
                                        }
                                        zf4.f(th);
                                    }
                                    countDownLatch.countDown();
                                    ConnectionsManager.onInternalPushReceived(i5);
                                    ConnectionsManager.getInstance(i5).resumeNetworkMaybe();
                                }
                                i6 = i5;
                                if (jSONObject3.has("random_id")) {
                                }
                                if (i7 != 0) {
                                }
                                if (!str3.startsWith("REACT_")) {
                                }
                                z3 = true;
                                z4 = z3;
                                if (str3.equals("STORY_NOTEXT")) {
                                }
                                if (!jSONObject3.has("story_id")) {
                                }
                                if (i8 < 0) {
                                }
                                if (z4) {
                                }
                                countDownLatch.countDown();
                                ConnectionsManager.onInternalPushReceived(i5);
                                ConnectionsManager.getInstance(i5).resumeNetworkMaybe();
                            }
                        }
                        JSONObject jSONObject10 = jSONObject4;
                        i5 = i4;
                        long j20 = jSONObject3.getLong(str12);
                        int i21 = jSONObject3.getInt(str11);
                        if (jSONObject10.has(str24)) {
                            JSONArray jSONArray2 = jSONObject10.getJSONArray(str24);
                            int length2 = jSONArray2.length();
                            strArr = new String[length2];
                            for (int i22 = 0; i22 < length2; i22++) {
                                strArr[i22] = jSONArray2.getString(i22);
                            }
                        } else {
                            strArr = null;
                        }
                        if (System.currentTimeMillis() - j < pk7.u1(i5).c3) {
                            VoIPGroupNotification.request(a.b, i5, j9, (strArr == null || strArr.length <= 2) ? null : strArr[2], j20, i21, "CONF_VIDEOCALL_REQUEST".equals(str3));
                            i5 = i5;
                        } else {
                            VoIPGroupNotification.hide(a.b, i5, i21);
                        }
                        countDownLatch.countDown();
                        ConnectionsManager.onInternalPushReceived(i5);
                        ConnectionsManager.getInstance(i5).resumeNetworkMaybe();
                    }
                    i5 = i4;
                    countDownLatch.countDown();
                    ConnectionsManager.onInternalPushReceived(i5);
                    ConnectionsManager.getInstance(i5).resumeNetworkMaybe();
                }
                break;
            case -1702432235:
                break;
            case -920689527:
                if (str3.equals("DC_UPDATE")) {
                    int i23 = jSONObject2.getInt("dc");
                    String[] split3 = jSONObject2.getString("addr").split(":");
                    if (split3.length != 2) {
                        countDownLatch.countDown();
                        break;
                    } else {
                        ConnectionsManager.getInstance(i2).applyDatacenterAddress(i23, split3[0], Integer.parseInt(split3[1]));
                        ConnectionsManager.getInstance(i2).resumeNetworkMaybe();
                        countDownLatch.countDown();
                        break;
                    }
                }
                if (swa.o(i2)) {
                }
                break;
            case -763636569:
                if (str3.equals("OAUTH_REQUEST")) {
                    if (jSONObject.has("loc_args")) {
                        JSONArray jSONArray3 = jSONObject.getJSONArray("loc_args");
                        int length3 = jSONArray3.length();
                        String[] strArr4 = new String[length3];
                        for (int i24 = 0; i24 < length3; i24++) {
                            strArr4[i24] = jSONArray3.getString(i24);
                        }
                        if (length3 >= 2) {
                            String optString = jSONObject2.optString("url");
                            if (!TextUtils.isEmpty(optString)) {
                                String Z2 = wi6.Z(2131753109, strArr4[0], strArr4[1]);
                                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                                tL_message2.id = 2147483637;
                                tL_message2.random_id = 9223372036854775797L;
                                tL_message2.message = Z2;
                                tL_message2.date = (int) (j / 1000);
                                tL_message2.dialog_id = 489001L;
                                TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
                                tL_message2.peer_id = tL_peerUser4;
                                tL_peerUser4.user_id = 489001L;
                                tL_message2.flags |= 256;
                                tL_message2.from_id = tL_peerUser4;
                                tL_message2.silent = jSONObject2.has("silent") && jSONObject2.getInt("silent") != 0;
                                fc7 fc7Var2 = new fc7(i2, tL_message2, Z2, optString, null, true, false, false, false);
                                fc7Var2.O = true;
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(fc7Var2);
                                zf4.b("PushListenerController push OAUTH notification to NotificationsController of " + tL_message2.dialog_id);
                                vy7.n(i2).K(arrayList5, true, true, countDownLatch);
                                break;
                            }
                        }
                    }
                }
                if (swa.o(i2)) {
                }
                break;
            case 633004703:
                if (str3.equals("MESSAGE_ANNOUNCEMENT")) {
                    TL_update.TL_updateServiceNotification tL_updateServiceNotification = new TL_update.TL_updateServiceNotification();
                    tL_updateServiceNotification.popup = false;
                    tL_updateServiceNotification.flags = 2;
                    tL_updateServiceNotification.inbox_date = (int) (j / 1000);
                    tL_updateServiceNotification.message = jSONObject.getString("message");
                    tL_updateServiceNotification.type = "announcement";
                    tL_updateServiceNotification.media = new TLRPC.TL_messageMediaEmpty();
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateServiceNotification);
                    Utilities.d.b(new cm7(i2, (Object) tL_updates, (byte) 15));
                    ConnectionsManager.getInstance(i2).resumeNetworkMaybe();
                    countDownLatch.countDown();
                    break;
                }
                if (swa.o(i2)) {
                }
                break;
            case 657503015:
                if (str3.equals("MESSAGE_WALLET_TONCONNECT_REQUEST_DAPP")) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("loc_args");
                    vy7.n(i2).a0(j, (!"MESSAGE_WALLET_TONCONNECT_REQUEST_DAPP".equals(str3) || optJSONArray == null) ? null : optJSONArray.optString(1, null));
                    ConnectionsManager.onInternalPushReceived(i2);
                    ConnectionsManager.getInstance(i2).resumeNetworkMaybe();
                    countDownLatch.countDown();
                    break;
                }
                if (swa.o(i2)) {
                }
                break;
            case 1365673842:
                if (str3.equals("GEO_LIVE_PENDING")) {
                    Utilities.d.b(new kx0(i2, (byte) 13));
                    countDownLatch.countDown();
                    break;
                }
                if (swa.o(i2)) {
                }
                break;
            default:
                if (swa.o(i2)) {
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$7(String str, String str2, long j) {
        if (l21.a) {
            zf4.b(str + " PRE INIT APP");
        }
        a.v();
        if (l21.a) {
            zf4.b(str + " POST INIT APP");
        }
        Utilities.d.b(new k99(str, str2, j, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        pk7.u1(i).n4(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(String str, int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, hqa.g);
        if (str != null) {
            if (hqa.h == 0 || hqa.i == 0 || (hqa.j && TextUtils.equals(hqa.f, str))) {
                z = false;
            } else {
                hqa.j = false;
                z = true;
            }
            hqa.f = str;
            hqa.e = i;
            for (int i2 = 0; i2 < 4; i2++) {
                znc h = znc.h(i2);
                h.d = false;
                h.u(false);
                if (h.e() != 0) {
                    if (z) {
                        String str2 = i == 2 ? "fcm" : "hcm";
                        TLMethod_help_saveAppLog tLMethod_help_saveAppLog = new TLMethod_help_saveAppLog();
                        TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent.time = hqa.h;
                        tL_inputAppEvent.type = str2.concat("_token_request");
                        tL_inputAppEvent.peer = 0L;
                        tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent);
                        TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                        tL_inputAppEvent2.time = hqa.i;
                        tL_inputAppEvent2.type = str2.concat("_token_response");
                        tL_inputAppEvent2.peer = hqa.i - hqa.h;
                        tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                        tLMethod_help_saveAppLog.events.add(tL_inputAppEvent2);
                        hqa.j = true;
                        hqa.z();
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_help_saveAppLog, null);
                        z = false;
                    }
                    bm.g3(new au(i2, i, (Object) str, (byte) 13));
                }
            }
        }
    }

    private static void onDecryptError() {
        for (int i = 0; i < 4; i++) {
            if (znc.h(i).o()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static void processRemoteMessage(int i, String str, long j) {
        String str2 = i == 2 ? "FCM" : "HCM";
        if (l21.a) {
            zf4.b(str2.concat(" PRE START PROCESSING"));
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bm.g3(new k99(str2, str, j, (byte) 1));
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        boolean z = l21.a;
        StringBuilder p = vu8.p("finished ", str2, " service, time = ");
        p.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        zf4.b(p.toString());
    }

    public static void sendRegistrationToServer(int i, String str) {
        Utilities.d.b(new m28(str, i));
    }
}
