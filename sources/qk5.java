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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qk5(Object obj, byte b) {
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
        byte b4 = 23;
        byte b5 = 21;
        String str2 = null;
        byte b6 = 3;
        byte b7 = 26;
        byte b8 = 4;
        byte b9 = 2;
        boolean z2 = true;
        boolean z3 = true;
        byte b10 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                wk5 wk5Var = (wk5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    cq7.w1(wk5Var.b.m1.a).e4((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 1:
                cn.g3(new af5((up5) obj, tL_error, (byte) 8));
                break;
            case 2:
                cn.g3(new af5((x56) obj, tLObject2, b4));
                break;
            case 3:
                cn.g3(new h56((h66) obj, tL_error, tLObject2, b9));
                break;
            case 4:
                cn.g3(new mc6((ij6) obj, tLObject2, (byte) 13));
                break;
            case 5:
                cn.g3(new ht6(obj, (Object) tL_error, (byte) (z2 ? 1 : 0)));
                break;
            case 6:
                cn.g3(new vt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 7:
                cn.g3(new vt6(obj, tLObject2, (Object) tL_error, b8));
                break;
            case 8:
                cn.g3(new vt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 22));
                break;
            case 9:
                cn.g3(new dy2((Runnable) obj, b9));
                break;
            case 10:
                qp7 qp7Var = (qp7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z4 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                qp7Var.a(z4, tL_chatAdminRights, str2);
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                cn.g3(new hm7(tLObject2, (byte) 0));
                break;
            case 12:
                cn.g3(new td7((wp7) obj, tLObject2, (byte) 27));
                break;
            case 13:
                xp7 xp7Var = (xp7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(xp7Var.d(document));
                    }
                }
                cn.g3(new gn7(xp7Var, tLObject2, arrayList, b8));
                break;
            case 14:
                cn.g3(new p18((NotificationsSettingsActivity) obj, b6));
                break;
            case 15:
                cn.g3(new m98(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 16:
                rg8 rg8Var = (rg8) obj;
                if (tL_error != null && tL_error.text != null) {
                    cn.g3(new t18(rg8Var, tL_error, b4));
                    break;
                }
                break;
            case 17:
                cn.g3(new vk8((oz8) obj, tLObject2, b5));
                break;
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                cn.g3(new m98(premiumPreviewFragment, tL_error, tLObject2, b5));
                break;
            case 19:
                cn.g3(new vk8((PrivacyControlActivity) obj, tLObject2, b7));
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    cn.g3(new vk8(privacySettingsActivity, (TL_account.Password) tLObject2, (byte) 28));
                    break;
                }
                break;
            case 21:
                r89 r89Var = (r89) obj;
                int i4 = r89Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    cq7.w1(i4).p4(tL_messages_webPage.users, false);
                    cq7.w1(i4).i4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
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
                                                            strArr[b2] = uo6.M0(2131745024, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = uo6.M0(2131745024, null);
                                                        }
                                                        arrayList3.add(new pp7(charSequence, strArr, C));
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
                        r89Var.I = webPage;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    cn.g3(new x39(r89Var, arrayList3, (byte) 17));
                    z = r16;
                } else {
                    z = false;
                }
                r89Var.J = z;
                break;
            case 22:
                cn.g3(new jg9((vh9) obj, tLObject2, (byte) 6));
                break;
            case 23:
                wj9 wj9Var = (wj9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i6 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    wj9Var.post(new v79(wj9Var, i6, tL_messages_messageReactionsList, b6));
                    break;
                }
                break;
            case 24:
                cn.g3(new ak9((jk9) obj, tLObject2, b10));
                break;
            case 25:
                cn.g3(new jg9((iv9) obj, tLObject2, b7));
                break;
            case 26:
                cn.g3(new qy9((d0a) obj, tLObject2, z3 ? 1 : 0));
                break;
            case 27:
                cn.g3(new qy9((i3a) obj, tLObject2, b8));
                break;
            case 28:
                cn.g3(new ig9(obj, (Object) tLObject2, (Object) tL_error, (byte) 11));
                break;
            default:
                e7a e7aVar = (e7a) obj;
                int i7 = e7aVar.e;
                if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    cq7.w1(i7).p4(groupcall.users, false);
                    cq7.w1(i7).i4(groupcall.chats, false);
                    if (e7aVar.S != null && !e7aVar.w) {
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (im3.n(groupcall.participants.get(i2).peer) == e7aVar.b) {
                                    e7aVar.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = e7aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = e7aVar.S;
                            String str3 = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = e7a.J(tL_groupCallParticipantVideo);
                            e7aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, e7aVar.T, im3.n(e7aVar.y.peer));
                            cn.g3(new qy9(e7aVar, e7aVar.y.video.endpoint, (byte) 14));
                            break;
                        } else {
                            cn.g3(new z6a(e7aVar, b9));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
