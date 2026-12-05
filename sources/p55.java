// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p55 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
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
        byte b4 = 27;
        byte b5 = 14;
        byte b6 = 19;
        byte b7 = 11;
        String str2 = null;
        byte b8 = 4;
        byte b9 = 9;
        byte b10 = 2;
        char c = 1;
        char c2 = 1;
        byte b11 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                pl.e3(new vh4((r55) obj, tLObject, b5));
                break;
            case 1:
                pl.e3(new ai4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                break;
            case 2:
                oc5 oc5Var = (oc5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    kh7.s1(oc5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                pl.e3(new vh4((qh5) obj, tL_error, b4));
                break;
            case 4:
                pl.e3(new oh5((gx5) obj, tLObject, (byte) 12));
                break;
            case 5:
                pl.e3(new yw5((qx5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                pl.e3(new e86((na6) obj, tLObject, b10));
                break;
            case 7:
                pl.e3(new e86((qk6) obj, tL_error, b6));
                break;
            case 8:
                pl.e3(new yw5((gl6) obj, tL_error, tLObject, b4));
                break;
            case 9:
                pl.e3(new yw5((ml6) obj, tLObject, tL_error, false, (byte) 29));
                break;
            case 10:
                pl.e3(new ll6((ia7) obj, tL_error, tLObject, (byte) 17));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                pl.e3(new md7(tLObject, (byte) 0));
                break;
            case 12:
                pl.e3(new zu2((Runnable) obj, b10));
                break;
            case 13:
                yg7 yg7Var = (yg7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                yg7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                pl.e3(new fd7((eh7) obj, tLObject, (byte) 15));
                break;
            case 15:
                fh7 fh7Var = (fh7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(fh7Var.d(document));
                    }
                }
                pl.e3(new ll6(fh7Var, tLObject, arrayList, (byte) 29));
                break;
            case 16:
                pl.e3(new mj7((js7) obj, tLObject, b5));
                break;
            case 17:
                pl.e3(new ob7((NotificationsSettingsActivity) obj, b6));
                break;
            case 18:
                pl.e3(new wh7(obj, (Object) tL_error, (Object) tLObject, (byte) 22));
                break;
            case 19:
                f78 f78Var = (f78) obj;
                if (tL_error != null && tL_error.text != null) {
                    pl.e3(new s38(f78Var, tL_error, (byte) 8));
                    break;
                }
                break;
            case 20:
                pl.e3(new ro8((bq8) obj, tLObject, b8));
                break;
            case 21:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                pl.e3(new bc8(premiumPreviewFragment, tL_error, tLObject, b7));
                break;
            case 22:
                pl.e3(new ro8((PrivacyControlActivity) obj, tLObject, b9));
                break;
            case 23:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    pl.e3(new ro8(privacySettingsActivity, (TL_account.Password) tLObject, b7));
                    break;
                }
                break;
            case 24:
                xy8 xy8Var = (xy8) obj;
                int i3 = xy8Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    kh7.s1(i3).k4(tL_messages_webPage.users, false);
                    kh7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = ag6.M0(2131745140, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = ag6.M0(2131745140, null);
                                                        }
                                                        arrayList3.add(new xg7(charSequence, strArr, C));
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
                        xy8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    pl.e3(new ro8(xy8Var, arrayList3, (byte) 29));
                    z = b;
                } else {
                    z = 0;
                }
                xy8Var.G = z;
                break;
            case 25:
                pl.e3(new qy8((u79) obj, tLObject, (byte) 18));
                break;
            case 26:
                u99 u99Var = (u99) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    u99Var.post(new a69((Object) u99Var, i5, (Object) tL_messages_messageReactionsList, (byte) (c2 == true ? 1 : 0)));
                    break;
                }
                break;
            case 27:
                pl.e3(new x99((ga9) obj, tLObject, b11));
                break;
            case 28:
                pl.e3(new hi9((ml9) obj, tLObject, b8));
                break;
            default:
                pl.e3(new hi9((gq9) obj, tLObject, b9));
                break;
        }
    }
}
