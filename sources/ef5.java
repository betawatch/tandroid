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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ef5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f  */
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
        byte b4 = 20;
        String str2 = null;
        byte b5 = 3;
        byte b6 = 18;
        byte b7 = 23;
        byte b8 = 2;
        boolean z2 = true;
        byte b9 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                kf5 kf5Var = (kf5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    pk7.u1(kf5Var.b.j1.a).b4((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 1:
                bm.g3(new ek5((kk5) obj, tL_error, (byte) 0));
                break;
            case 2:
                bm.g3(new ek5((a06) obj, tLObject2, (byte) 15));
                break;
            case 3:
                bm.g3(new sz5((k06) obj, tL_error, tLObject2, z2 ? 1 : 0));
                break;
            case 4:
                bm.g3(new n86((jd6) obj, tLObject2, (byte) 5));
                break;
            case 5:
                bm.g3(new n86((on6) obj, tL_error, b7));
                break;
            case 6:
                bm.g3(new sz5((fo6) obj, tL_error, tLObject2, (byte) 29));
                break;
            case 7:
                bm.g3(new vn6((ko6) obj, tLObject2, tL_error));
                break;
            case 8:
                bm.g3(new vn6((jd7) obj, tL_error, tLObject2, (byte) 21));
                break;
            case 9:
                bm.g3(new vv2((Runnable) obj, b8));
                break;
            case 10:
                dk7 dk7Var = (dk7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z3 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                dk7Var.a(z3, tL_chatAdminRights, str2);
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                bm.g3(new wg7(tLObject2, (byte) 0));
                break;
            case 12:
                bm.g3(new uf7((jk7) obj, tLObject2, (byte) 19));
                break;
            case 13:
                kk7 kk7Var = (kk7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(kk7Var.d(document));
                    }
                }
                bm.g3(new ki7((Object) kk7Var, (Object) tLObject2, arrayList, b5));
                break;
            case 14:
                bm.g3(new hb7((NotificationsSettingsActivity) obj, b7));
                break;
            case 15:
                bm.g3(new w38(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 16:
                eb8 eb8Var = (eb8) obj;
                if (tL_error != null && tL_error.text != null) {
                    bm.g3(new b08(eb8Var, tL_error, (byte) 16));
                    break;
                }
                break;
            case 17:
                bm.g3(new vk8((zt8) obj, tLObject2, (byte) 13));
                break;
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                bm.g3(new w38(premiumPreviewFragment, tL_error, tLObject2, b4));
                break;
            case 19:
                bm.g3(new vk8((PrivacyControlActivity) obj, tLObject2, b6));
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    bm.g3(new vk8(privacySettingsActivity, (TL_account.Password) tLObject2, b4));
                    break;
                }
                break;
            case 21:
                y29 y29Var = (y29) obj;
                int i4 = y29Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    pk7.u1(i4).m4(tL_messages_webPage.users, false);
                    pk7.u1(i4).f4(tL_messages_webPage.chats, false);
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
                                            i = b9;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b9;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = wi6.M0(2131745052, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = wi6.M0(2131745052, null);
                                                        }
                                                        arrayList3.add(new ck7(charSequence, strArr, C));
                                                        i++;
                                                        b9 = b2;
                                                    }
                                                }
                                                b2 = b9;
                                                i++;
                                                b9 = b2;
                                            }
                                            b = b9;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b9;
                                    while (i < size) {
                                    }
                                    b = b9;
                                } else {
                                    b = b9;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i5++;
                                b9 = b;
                            } else {
                                b = b9;
                            }
                        }
                        y29Var.F = webPage;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    bm.g3(new d09(y29Var, arrayList3, (byte) 8));
                    z = r16;
                } else {
                    z = false;
                }
                y29Var.G = z;
                break;
            case 22:
                bm.g3(new d09((bc9) obj, tLObject2, (byte) 27));
                break;
            case 23:
                ce9 ce9Var = (ce9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i6 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    ce9Var.post(new b29(ce9Var, i6, tL_messages_messageReactionsList, b5));
                    break;
                }
                break;
            case 24:
                bm.g3(new ge9((pe9) obj, tLObject2, b9));
                break;
            case 25:
                bm.g3(new yc9((pp9) obj, tLObject2, b6));
                break;
            case 26:
                bm.g3(new yc9((ku9) obj, tLObject2, b7));
                break;
            case 27:
                bm.g3(new yc9((rx9) obj, tLObject2, (byte) 26));
                break;
            case 28:
                bm.g3(new za9((sx9) obj, tLObject2, tL_error, (byte) 10));
                break;
            default:
                x0a x0aVar = (x0a) obj;
                int i7 = x0aVar.e;
                if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    pk7.u1(i7).m4(groupcall.users, false);
                    pk7.u1(i7).f4(groupcall.chats, false);
                    if (x0aVar.P != null && !x0aVar.w) {
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (qi3.n(groupcall.participants.get(i2).peer) == x0aVar.b) {
                                    x0aVar.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = x0aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = x0aVar.P;
                            String str3 = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = x0a.J(tL_groupCallParticipantVideo);
                            x0aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, x0aVar.Q, qi3.n(x0aVar.y.peer));
                            bm.g3(new ay9(x0aVar, x0aVar.y.video.endpoint, (byte) 6));
                            break;
                        } else {
                            bm.g3(new s0a(x0aVar, b8));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
