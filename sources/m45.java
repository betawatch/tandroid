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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m45 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLObject tLObject2;
        String str;
        int size;
        int i;
        byte b = this.a;
        byte b2 = 12;
        String str2 = null;
        byte b3 = 23;
        byte b4 = 28;
        char c = 1;
        char c2 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.d3(new oh4((o45) obj, tLObject, b2));
                break;
            case 1:
                gl.d3(new ug4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                break;
            case 2:
                lb5 lb5Var = (lb5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(lb5Var.b.j1.a).Y3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                gl.d3(new oh4((ng5) obj, tL_error, (byte) 25));
                break;
            case 4:
                gl.d3(new uj5((dw5) obj, tLObject, (byte) 10));
                break;
            case 5:
                gl.d3(new vv5((nw5) obj, tL_error, tLObject, c == true ? 1 : 0));
                break;
            case 6:
                gl.d3(new d96((i96) obj, tLObject, objArr == true ? 1 : 0));
                break;
            case 7:
                gl.d3(new d96((lj6) obj, tL_error, (byte) 17));
                break;
            case 8:
                gl.d3(new vv5((bk6) obj, tL_error, tLObject, (byte) 26));
                break;
            case 9:
                gl.d3(new vv5((gk6) obj, tLObject, tL_error, false, (byte) 28));
                break;
            case 10:
                gl.d3(new pk6((byte) 16, obj, (Object) tL_error, tLObject));
                break;
            case 11:
                gl.d3(new gu2((Runnable) obj, (byte) 3));
                break;
            case 12:
                tf7 tf7Var = (tf7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                tf7Var.a(z, tL_chatAdminRights, str2);
                break;
            case 13:
                gl.d3(new dc7((zf7) obj, tLObject, b2));
                break;
            case 14:
                ag7 ag7Var = (ag7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(ag7Var.d(document));
                    }
                }
                gl.d3(new pk6(ag7Var, tLObject, arrayList, b4));
                break;
            case 15:
                gl.d3(new gg7((NotificationsSettingsActivity) obj, (byte) 13));
                break;
            case 16:
                gl.d3(new zg7((cy7) obj, tL_error, tLObject, (byte) 20));
                break;
            case 17:
                e58 e58Var = (e58) obj;
                if (tL_error != null && tL_error.text != null) {
                    gl.d3(new cp7(e58Var, tL_error, (byte) 27));
                    break;
                }
                break;
            case 18:
                gl.d3(new l68((co8) obj, tLObject, b3));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                gl.d3(new pa8((Object) premiumPreviewFragment, (Object) tL_error, (Object) tLObject, (byte) 9));
                break;
            case 20:
                gl.d3(new l68((PrivacyControlActivity) obj, tLObject, b4));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    gl.d3(new is8(privacySettingsActivity, (TL_account.Password) tLObject, objArr2 == true ? 1 : 0));
                    break;
                }
                break;
            case 22:
                xw8 xw8Var = (xw8) obj;
                int i3 = xw8Var.f;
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
                        for (int i4 = 0; i4 < size3; i4++) {
                            TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i4);
                            if (pageBlock instanceof TL_iv.pageBlockList) {
                                if (i4 != 0) {
                                    TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(i4 - 1);
                                    if (pageBlock2 instanceof TL_iv.pageBlockParagraph) {
                                        str = o.y(((TL_iv.pageBlockParagraph) pageBlock2).text).toString();
                                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                                        size = pageblocklist.items.size();
                                        for (i = 0; i < size; i++) {
                                            TL_iv.PageListItem pageListItem = pageblocklist.items.get(i);
                                            if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                                TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                                String C = o.C(tL_pageListItemText.text);
                                                String charSequence = o.y(tL_pageListItemText.text).toString();
                                                if (!TextUtils.isEmpty(C) && !TextUtils.isEmpty(charSequence)) {
                                                    arrayList3.add(new sf7(charSequence, str != null ? new String[]{ve6.M0(2131745188, null), str} : new String[]{ve6.M0(2131745188, null)}, C));
                                                }
                                            }
                                        }
                                    }
                                }
                                str = null;
                                TL_iv.pageBlockList pageblocklist2 = (TL_iv.pageBlockList) pageBlock;
                                size = pageblocklist2.items.size();
                                while (i < size) {
                                }
                            } else if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                                xw8Var.F = webPage;
                            }
                        }
                        xw8Var.F = webPage;
                    }
                    gl.d3(new is8(xw8Var, arrayList3, (byte) 18));
                }
                xw8Var.G = false;
                break;
            case 23:
                gl.d3(new f49((r59) obj, tLObject, (byte) 7));
                break;
            case 24:
                s79 s79Var = (s79) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    s79Var.post(new q79((Object) s79Var, i5, (Object) tL_messages_messageReactionsList, (byte) (objArr3 == true ? 1 : 0)));
                    break;
                }
                break;
            case 25:
                gl.d3(new v79((f89) obj, tLObject, objArr4 == true ? 1 : 0));
                break;
            case 26:
                gl.d3(new f49((qj9) obj, tLObject, b3));
                break;
            case 27:
                gl.d3(new f49((ko9) obj, tLObject, b4));
                break;
            case 28:
                gl.d3(new iq9((qr9) obj, tLObject, c2 == true ? 1 : 0));
                break;
            default:
                gl.d3(new pa8(obj, (Object) tLObject, (Object) tL_error, (byte) 29));
                break;
        }
    }
}
