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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uk5(Object obj, byte b) {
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
        byte b5 = 22;
        String str2 = null;
        byte b6 = 8;
        byte b7 = 2;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        byte b8 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                al5 al5Var = (al5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    pq7.v1(al5Var.b.m1.a).d4((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 1:
                cn.g3(new ef5((yp5) obj, tL_error, b6));
                break;
            case 2:
                cn.g3(new ef5((a66) obj, tLObject2, (byte) 23));
                break;
            case 3:
                cn.g3(new k56((k66) obj, tL_error, tLObject2, b7));
                break;
            case 4:
                cn.g3(new pc6((kj6) obj, tLObject2, (byte) 13));
                break;
            case 5:
                cn.g3(new kt6(obj, (Object) tL_error, (byte) (z2 ? 1 : 0)));
                break;
            case 6:
                cn.g3(new yt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 7:
                cn.g3(new yt6(b4, (nu6) obj, tL_error, tLObject2));
                break;
            case 8:
                cn.g3(new yt6((ij7) obj, tL_error, tLObject2, b5));
                break;
            case 9:
                cn.g3(new fy2((Runnable) obj, b7));
                break;
            case 10:
                dq7 dq7Var = (dq7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z6 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                dq7Var.a(z6, tL_chatAdminRights, str2);
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                cn.g3(new wm7(tLObject2, (byte) 0));
                break;
            case 12:
                cn.g3(new fe7((jq7) obj, tLObject2, (byte) 28));
                break;
            case 13:
                kq7 kq7Var = (kq7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(kq7Var.d(document));
                    }
                }
                cn.g3(new vn7(kq7Var, tLObject2, arrayList, b4));
                break;
            case 14:
                cn.g3(new x28((NotificationsSettingsActivity) obj, z3 ? 1 : 0));
                break;
            case 15:
                cn.g3(new r98(obj, (Object) tL_error, (Object) tLObject2, (byte) (z4 ? 1 : 0)));
                break;
            case 16:
                rh8 rh8Var = (rh8) obj;
                if (tL_error != null && tL_error.text != null) {
                    cn.g3(new d28(rh8Var, tL_error, (byte) 26));
                    break;
                }
                break;
            case 17:
                cn.g3(new bj8((n09) obj, tLObject2, (byte) 24));
                break;
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                cn.g3(new r98(premiumPreviewFragment, tL_error, tLObject2, b5));
                break;
            case 19:
                cn.g3(new bj8((PrivacyControlActivity) obj, tLObject2, (byte) 29));
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    cn.g3(new l49(privacySettingsActivity, (TL_account.Password) tLObject2, z5 ? 1 : 0));
                    break;
                }
                break;
            case 21:
                q99 q99Var = (q99) obj;
                int i4 = q99Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    pq7.v1(i4).o4(tL_messages_webPage.users, false);
                    pq7.v1(i4).h4(tL_messages_webPage.chats, false);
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
                                            i = b8;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b8;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = xo6.M0(2131745021, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = xo6.M0(2131745021, null);
                                                        }
                                                        arrayList3.add(new cq7(charSequence, strArr, C));
                                                        i++;
                                                        b8 = b2;
                                                    }
                                                }
                                                b2 = b8;
                                                i++;
                                                b8 = b2;
                                            }
                                            b = b8;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b8;
                                    while (i < size) {
                                    }
                                    b = b8;
                                } else {
                                    b = b8;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i5++;
                                b8 = b;
                            } else {
                                b = b8;
                            }
                        }
                        q99Var.I = webPage;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    cn.g3(new l49(q99Var, arrayList3, (byte) 20));
                    z = r16;
                } else {
                    z = false;
                }
                q99Var.J = z;
                break;
            case 22:
                cn.g3(new bh9((vi9) obj, tLObject2, (byte) 9));
                break;
            case 23:
                xk9 xk9Var = (xk9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i6 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    xk9Var.post(new s89((Object) xk9Var, i6, (Object) tL_messages_messageReactionsList, (byte) 3));
                    break;
                }
                break;
            case 24:
                cn.g3(new al9((jl9) obj, tLObject2, b8));
                break;
            case 25:
                cn.g3(new hw9((jw9) obj, tLObject2, b8));
                break;
            case 26:
                cn.g3(new hw9((e1a) obj, tLObject2, (byte) 5));
                break;
            case 27:
                cn.g3(new hw9((j4a) obj, tLObject2, b6));
                break;
            case 28:
                cn.g3(new dd9((k4a) obj, tLObject2, tL_error, (byte) 12));
                break;
            default:
                e8a e8aVar = (e8a) obj;
                int i7 = e8aVar.e;
                if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    pq7.v1(i7).o4(groupcall.users, false);
                    pq7.v1(i7).h4(groupcall.chats, false);
                    if (e8aVar.S != null && !e8aVar.w) {
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (km3.n(groupcall.participants.get(i2).peer) == e8aVar.b) {
                                    e8aVar.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = e8aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = e8aVar.S;
                            String str3 = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = e8a.J(tL_groupCallParticipantVideo);
                            e8aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, e8aVar.T, km3.n(e8aVar.y.peer));
                            cn.g3(new hw9(e8aVar, e8aVar.y.video.endpoint, (byte) 18));
                            break;
                        } else {
                            cn.g3(new z7a(e8aVar, b7));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
