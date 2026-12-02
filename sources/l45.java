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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l45 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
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
        byte b5 = 16;
        byte b6 = 21;
        byte b7 = 28;
        byte b8 = 10;
        String str2 = null;
        byte b9 = 24;
        byte b10 = 29;
        byte b11 = 2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        byte b12 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                gl.d3(new nh4((n45) obj, tLObject, b4));
                break;
            case 1:
                gl.d3(new tg4((o85) obj, tL_error, tLObject, b6));
                break;
            case 2:
                kb5 kb5Var = (kb5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(kb5Var.b.j1.a).Y3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                gl.d3(new nh4((mg5) obj, tL_error, (byte) 25));
                break;
            case 4:
                gl.d3(new tj5((cw5) obj, tLObject, b8));
                break;
            case 5:
                gl.d3(new uv5((mw5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                gl.d3(new c96((i96) obj, tLObject, (byte) 0));
                break;
            case 7:
                gl.d3(new c96((kj6) obj, tL_error, (byte) 17));
                break;
            case 8:
                gl.d3(new uv5((ak6) obj, tL_error, tLObject, (byte) 26));
                break;
            case 9:
                gl.d3(new uv5((fk6) obj, tLObject, tL_error, false, (byte) 28));
                break;
            case 10:
                gl.d3(new ok6(b5, (d97) obj, tL_error, tLObject));
                break;
            case 11:
                gl.d3(new gu2((Runnable) obj, (byte) 3));
                break;
            case 12:
                tf7 tf7Var = (tf7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                tf7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                gl.d3(new dc7((zf7) obj, tLObject, b4));
                break;
            case 14:
                ag7 ag7Var = (ag7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(ag7Var.d(document));
                    }
                }
                gl.d3(new ok6(ag7Var, tLObject, arrayList, b7));
                break;
            case 15:
                gl.d3(new ja7((NotificationsSettingsActivity) obj, b5));
                break;
            case 16:
                gl.d3(new ah7((dy7) obj, tL_error, tLObject, b6));
                break;
            case 17:
                g58 g58Var = (g58) obj;
                if (tL_error != null && tL_error.text != null) {
                    gl.d3(new cp7(g58Var, tL_error, b7));
                    break;
                }
                break;
            case 18:
                gl.d3(new n68((do8) obj, tLObject, b9));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                gl.d3(new la8(premiumPreviewFragment, tL_error, tLObject, b8));
                break;
            case 20:
                gl.d3(new n68((PrivacyControlActivity) obj, tLObject, b10));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    gl.d3(new yr8(privacySettingsActivity, (TL_account.Password) tLObject, c2 == true ? 1 : 0));
                    break;
                }
                break;
            case 22:
                yw8 yw8Var = (yw8) obj;
                int i3 = yw8Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    fg7.s1(i3).j4(tL_messages_webPage.users, false);
                    fg7.s1(i3).c4(tL_messages_webPage.chats, false);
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
                                            i = b12;
                                            while (i < size) {
                                                TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                                if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                    TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                    String C = o.C(tL_pageListItemText.text);
                                                    String charSequence = o.y(tL_pageListItemText.text).toString();
                                                    if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                        b2 = b12;
                                                        if (str != null) {
                                                            strArr = new String[2];
                                                            strArr[b2] = ue6.M0(2131745183, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = ue6.M0(2131745183, null);
                                                        }
                                                        arrayList3.add(new sf7(charSequence, strArr, C));
                                                        i++;
                                                        b12 = b2;
                                                    }
                                                }
                                                b2 = b12;
                                                i++;
                                                b12 = b2;
                                            }
                                            b = b12;
                                        }
                                    }
                                    str = null;
                                    TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                    size = pageblocklist2.items.size();
                                    i = b12;
                                    while (i < size) {
                                    }
                                    b = b12;
                                } else {
                                    b = b12;
                                    if (!(pageBlock instanceof TL_iv.pageBlockAnchor)) {
                                    }
                                }
                                i4++;
                                b12 = b;
                            } else {
                                b = b12;
                            }
                        }
                        yw8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    gl.d3(new yr8(yw8Var, arrayList3, (byte) 19));
                    z = b;
                } else {
                    z = 0;
                }
                yw8Var.G = z;
                break;
            case 23:
                gl.d3(new b49((t59) obj, tLObject, (byte) 8));
                break;
            case 24:
                t79 t79Var = (t79) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    t79Var.post(new z39((Object) t79Var, i5, (Object) tL_messages_messageReactionsList, (byte) (c3 == true ? 1 : 0)));
                    break;
                }
                break;
            case 25:
                gl.d3(new w79((g89) obj, tLObject, b12));
                break;
            case 26:
                gl.d3(new b49((qj9) obj, tLObject, b9));
                break;
            case 27:
                gl.d3(new b49((mo9) obj, tLObject, b10));
                break;
            case 28:
                gl.d3(new ko9((rr9) obj, tLObject, b11));
                break;
            default:
                gl.d3(new sr9((tr9) obj, tLObject, tL_error, b12));
                break;
        }
    }
}
