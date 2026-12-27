// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jk5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z;
        ?? r16;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 4;
        byte b5 = 23;
        byte b6 = 21;
        String str2 = null;
        byte b7 = 3;
        byte b8 = 13;
        byte b9 = 2;
        boolean z2 = true;
        boolean z3 = true;
        byte b10 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                pk5 pk5Var = (pk5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    wp7.w1(pk5Var.b.m1.a).f4((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 1:
                an.h3(new xe5((np5) obj, tL_error, (byte) 8));
                break;
            case 2:
                an.h3(new xe5((q56) obj, tLObject2, b5));
                break;
            case 3:
                an.h3(new a56((a66) obj, tL_error, tLObject2, b9));
                break;
            case 4:
                an.h3(new fc6((cj6) obj, tLObject2, b8));
                break;
            case 5:
                an.h3(new bt6(obj, (Object) tL_error, (byte) (z2 ? 1 : 0)));
                break;
            case 6:
                an.h3(new pt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 7:
                an.h3(new pt6(obj, tLObject2, (Object) tL_error, b4));
                break;
            case 8:
                an.h3(new pt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 22));
                break;
            case 9:
                ((ConnectionsManager) obj).cleanup(false);
                an.h3(new im7(tLObject2, (byte) 0));
                break;
            case 10:
                an.h3(new sx2((Runnable) obj, b9));
                break;
            case 11:
                kp7 kp7Var = (kp7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z4 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                kp7Var.a(z4, tL_chatAdminRights, str2);
                break;
            case 12:
                an.h3(new md7((qp7) obj, tLObject2, (byte) 27));
                break;
            case 13:
                rp7 rp7Var = (rp7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof cpc) {
                    ArrayList<TLRPC.Document> arrayList2 = ((cpc) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(rp7Var.d(document));
                    }
                }
                an.h3(new cn7(rp7Var, tLObject2, arrayList, b4));
                break;
            case 14:
                an.h3(new e28((NotificationsSettingsActivity) obj, z3 ? 1 : 0));
                break;
            case 15:
                an.h3(new h98(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 16:
                mg8 mg8Var = (mg8) obj;
                if (tL_error != null && tL_error.text != null) {
                    an.h3(new n18(mg8Var, tL_error, b5));
                    break;
                }
                break;
            case 17:
                an.h3(new qk8((kz8) obj, tLObject2, b6));
                break;
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                an.h3(new h98(premiumPreviewFragment, tL_error, tLObject2, b6));
                break;
            case 19:
                an.h3(new qk8((PrivacyControlActivity) obj, tLObject2, (byte) 26));
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    an.h3(new qk8(privacySettingsActivity, (TL_account.Password) tLObject2, (byte) 28));
                    break;
                }
                break;
            case 21:
                n89 n89Var = (n89) obj;
                int i4 = n89Var.f;
                if (tLObject2 instanceof lmc) {
                    lmc lmcVar = (lmc) tLObject2;
                    wp7.w1(i4).q4(lmcVar.users, false);
                    wp7.w1(i4).j4(lmcVar.chats, false);
                    tLObject2 = lmcVar.webpage;
                }
                if (tLObject2 instanceof TLRPC.WebPage) {
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.WebPage webPage = (TLRPC.WebPage) tLObject2;
                    TL_iv.Page page = webPage.cached_page;
                    if (page != null) {
                        int size3 = page.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i5);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i5 != 0) {
                                        TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(i5 - 1);
                                        if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                            str = o.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                            size = pageblocklist.items.size();
                                            i = b10;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b10;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = oo6.M0(2131745024, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = oo6.M0(2131745024, null);
                                                        }
                                                        arrayList3.add(new jp7(charSequence, strArr, C));
                                                        i++;
                                                        b10 = b2;
                                                    }
                                                }
                                                b2 = b10;
                                                i++;
                                                b10 = b2;
                                            }
                                            b = b10;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b10;
                                    while (i < size) {
                                    }
                                    b = b10;
                                } else {
                                    b = b10;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i5++;
                                b10 = b;
                            } else {
                                b = b10;
                            }
                        }
                        n89Var.I = webPage;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    an.h3(new s39(n89Var, arrayList3, (byte) 17));
                    z = r16;
                } else {
                    z = false;
                }
                n89Var.J = z;
                break;
            case 22:
                an.h3(new eg9((qh9) obj, tLObject2, (byte) 6));
                break;
            case 23:
                rj9 rj9Var = (rj9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i6 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    rj9Var.post(new q79(rj9Var, i6, tL_messages_messageReactionsList, b7));
                    break;
                }
                break;
            case 24:
                an.h3(new vj9((ek9) obj, tLObject2, b10));
                break;
            case 25:
                an.h3(new eg9((dv9) obj, tLObject2, (byte) 25));
                break;
            case 26:
                an.h3(new wz9((yz9) obj, tLObject2, b10));
                break;
            case 27:
                an.h3(new wz9((d3a) obj, tLObject2, b7));
                break;
            case 28:
                an.h3(new dg9(obj, (Object) tLObject2, (Object) tL_error, (byte) 11));
                break;
            default:
                y6a y6aVar = (y6a) obj;
                int i7 = y6aVar.e;
                if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    wp7.w1(i7).q4(groupcall.users, false);
                    wp7.w1(i7).j4(groupcall.chats, false);
                    if (y6aVar.S != null && !y6aVar.w) {
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (cm3.n(groupcall.participants.get(i2).peer) == y6aVar.b) {
                                    y6aVar.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = y6aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = y6aVar.S;
                            String str3 = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = y6a.J(tL_groupCallParticipantVideo);
                            y6aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, y6aVar.T, cm3.n(y6aVar.y.peer));
                            an.h3(new wz9(y6aVar, y6aVar.y.video.endpoint, b8));
                            break;
                        } else {
                            an.h3(new t6a(y6aVar, b9));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
