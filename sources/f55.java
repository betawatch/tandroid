// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f55 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLObject tLObject2;
        boolean z;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        byte b3 = this.a;
        byte b4 = 12;
        byte b5 = 21;
        byte b6 = 28;
        byte b7 = 10;
        String str2 = null;
        byte b8 = 24;
        byte b9 = 29;
        byte b10 = 2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        byte b11 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                ol.d3(new ii4((h55) obj, tLObject, b4));
                break;
            case 1:
                ol.d3(new oh4((i95) obj, tL_error, tLObject, b5));
                break;
            case 2:
                ec5 ec5Var = (ec5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    yg7.s1(ec5Var.b.j1.a).X3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                ol.d3(new ii4((gh5) obj, tL_error, (byte) 25));
                break;
            case 4:
                ol.d3(new nk5((ww5) obj, tLObject, b7));
                break;
            case 5:
                ol.d3(new ow5((gx5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                ol.d3(new w96((ba6) obj, tLObject, (byte) 0));
                break;
            case 7:
                ol.d3(new w96((ek6) obj, tL_error, (byte) 17));
                break;
            case 8:
                ol.d3(new ow5((uk6) obj, tL_error, tLObject, (byte) 26));
                break;
            case 9:
                ol.d3(new ow5((zk6) obj, tLObject, tL_error, false, (byte) 28));
                break;
            case 10:
                ol.d3(new il6((byte) 16, obj, (Object) tL_error, tLObject));
                break;
            case 11:
                ol.d3(new zu2((Runnable) obj, b10));
                break;
            case 12:
                mg7 mg7Var = (mg7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                mg7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                ol.d3(new vc7((sg7) obj, tLObject, b4));
                break;
            case 14:
                tg7 tg7Var = (tg7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(tg7Var.d(document));
                    }
                }
                ol.d3(new il6(tg7Var, tLObject, arrayList, b6));
                break;
            case 15:
                ol.d3(new nf7((NotificationsSettingsActivity) obj, (byte) 15));
                break;
            case 16:
                ol.d3(new th7((sy7) obj, tL_error, tLObject, b5));
                break;
            case 17:
                v58 v58Var = (v58) obj;
                if (tL_error != null && tL_error.text != null) {
                    ol.d3(new rp7(v58Var, tL_error, b6));
                    break;
                }
                break;
            case 18:
                ol.d3(new c78((ro8) obj, tLObject, b8));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                ol.d3(new ab8(premiumPreviewFragment, tL_error, tLObject, b7));
                break;
            case 20:
                ol.d3(new c78((PrivacyControlActivity) obj, tLObject, b9));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    ol.d3(new ms8(privacySettingsActivity, (TL_account.Password) tLObject, c2 == true ? 1 : 0));
                    break;
                }
                break;
            case 22:
                ox8 ox8Var = (ox8) obj;
                int i3 = ox8Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    yg7.s1(i3).i4(tL_messages_webPage.users, false);
                    yg7.s1(i3).b4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
                } else {
                    tLObject2 = tLObject;
                }
                if (tLObject2 instanceof TLRPC.WebPage) {
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.WebPage webPage = (TLRPC.WebPage) tLObject2;
                    TL_iv.Page page = webPage.cached_page;
                    if (page != null) {
                        int size3 = page.blocks.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size3) {
                                TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i4);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i4 != 0) {
                                        TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(i4 - 1);
                                        if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                            str = o.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                            TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                            size = pageblocklist.items.size();
                                            i = b11;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b11;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = of6.M0(2131745183, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = of6.M0(2131745183, null);
                                                        }
                                                        arrayList3.add(new lg7(charSequence, strArr, C));
                                                        i++;
                                                        b11 = b2;
                                                    }
                                                }
                                                b2 = b11;
                                                i++;
                                                b11 = b2;
                                            }
                                            b = b11;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b11;
                                    while (i < size) {
                                    }
                                    b = b11;
                                } else {
                                    b = b11;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i4++;
                                b11 = b;
                            } else {
                                b = b11;
                            }
                        }
                        ox8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    ol.d3(new ms8(ox8Var, arrayList3, (byte) 19));
                    z = b;
                } else {
                    z = 0;
                }
                ox8Var.G = z;
                break;
            case 23:
                ol.d3(new r49((k69) obj, tLObject, (byte) 8));
                break;
            case 24:
                k89 k89Var = (k89) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    k89Var.post(new p49((Object) k89Var, i5, (Object) tL_messages_messageReactionsList, (byte) (c3 == true ? 1 : 0)));
                    break;
                }
                break;
            case 25:
                ol.d3(new n89((x89) obj, tLObject, b11));
                break;
            case 26:
                ol.d3(new r49((fk9) obj, tLObject, b8));
                break;
            case 27:
                ol.d3(new r49((bp9) obj, tLObject, b9));
                break;
            case 28:
                ol.d3(new zo9((gs9) obj, tLObject, b10));
                break;
            default:
                ol.d3(new hs9((is9) obj, tLObject, tL_error, b11));
                break;
        }
    }
}
