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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h55 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h55(Object obj, byte b) {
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
                pl.e3(new ji4((j55) obj, tLObject, b4));
                break;
            case 1:
                pl.e3(new ph4((k95) obj, tL_error, tLObject, b5));
                break;
            case 2:
                gc5 gc5Var = (gc5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ah7.s1(gc5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                pl.e3(new ji4((ih5) obj, tL_error, (byte) 25));
                break;
            case 4:
                pl.e3(new pk5((yw5) obj, tLObject, b7));
                break;
            case 5:
                pl.e3(new qw5((ix5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                pl.e3(new y96((da6) obj, tLObject, (byte) 0));
                break;
            case 7:
                pl.e3(new y96((gk6) obj, tL_error, (byte) 17));
                break;
            case 8:
                pl.e3(new qw5((wk6) obj, tL_error, tLObject, (byte) 26));
                break;
            case 9:
                pl.e3(new qw5((bl6) obj, tLObject, tL_error, false, (byte) 28));
                break;
            case 10:
                pl.e3(new kl6((byte) 16, obj, (Object) tL_error, tLObject));
                break;
            case 11:
                pl.e3(new av2((Runnable) obj, b10));
                break;
            case 12:
                og7 og7Var = (og7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                og7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                pl.e3(new hd7((ug7) obj, tLObject, b4));
                break;
            case 14:
                vg7 vg7Var = (vg7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(vg7Var.d(document));
                    }
                }
                pl.e3(new kl6(vg7Var, tLObject, arrayList, b6));
                break;
            case 15:
                pl.e3(new pf7((NotificationsSettingsActivity) obj, (byte) 15));
                break;
            case 16:
                pl.e3(new vh7((ty7) obj, tL_error, tLObject, b5));
                break;
            case 17:
                w58 w58Var = (w58) obj;
                if (tL_error != null && tL_error.text != null) {
                    pl.e3(new sp7(w58Var, tL_error, b6));
                    break;
                }
                break;
            case 18:
                pl.e3(new d78((so8) obj, tLObject, b8));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                pl.e3(new bb8(premiumPreviewFragment, tL_error, tLObject, b7));
                break;
            case 20:
                pl.e3(new d78((PrivacyControlActivity) obj, tLObject, b9));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    pl.e3(new ns8(privacySettingsActivity, (TL_account.Password) tLObject, c2 == true ? 1 : 0));
                    break;
                }
                break;
            case 22:
                qx8 qx8Var = (qx8) obj;
                int i3 = qx8Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ah7.s1(i3).k4(tL_messages_webPage.users, false);
                    ah7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = qf6.M0(2131745181, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = qf6.M0(2131745181, null);
                                                        }
                                                        arrayList3.add(new ng7(charSequence, strArr, C));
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
                        qx8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    pl.e3(new ns8(qx8Var, arrayList3, (byte) 19));
                    z = b;
                } else {
                    z = 0;
                }
                qx8Var.G = z;
                break;
            case 23:
                pl.e3(new s49((l69) obj, tLObject, (byte) 8));
                break;
            case 24:
                l89 l89Var = (l89) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    l89Var.post(new q49((Object) l89Var, i5, (Object) tL_messages_messageReactionsList, (byte) (c3 == true ? 1 : 0)));
                    break;
                }
                break;
            case 25:
                pl.e3(new o89((y89) obj, tLObject, b11));
                break;
            case 26:
                pl.e3(new s49((gk9) obj, tLObject, b8));
                break;
            case 27:
                pl.e3(new s49((bp9) obj, tLObject, b9));
                break;
            case 28:
                pl.e3(new zo9((hs9) obj, tLObject, b10));
                break;
            default:
                pl.e3(new is9((js9) obj, tLObject, tL_error, b11));
                break;
        }
    }
}
