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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 29;
        byte b5 = 19;
        byte b6 = 23;
        byte b7 = 21;
        byte b8 = 2;
        String str2 = null;
        byte b9 = 4;
        byte b10 = 26;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        byte b11 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                cm.f3(new hm4((kc5) obj, tLObject2, b6));
                break;
            case 1:
                cm.f3(new dn4((qg5) obj, tL_error, tLObject2, b5));
                break;
            case 2:
                sj5 sj5Var = (sj5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    ep7.s1(sj5Var.b.m1.a).Z3((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 3:
                cm.f3(new dg5((ro5) obj, tL_error, (byte) 6));
                break;
            case 4:
                cm.f3(new dg5((r46) obj, tLObject2, b7));
                break;
            case 5:
                cm.f3(new t46((c56) obj, tL_error, tLObject2, (byte) 0));
                break;
            case 6:
                cm.f3(new xb6((bi6) obj, tLObject2, (byte) 11));
                break;
            case 7:
                cm.f3(new xb6((gs6) obj, tL_error, b4));
                break;
            case 8:
                cm.f3(new t46((ys6) obj, tL_error, tLObject2, b4));
                break;
            case 9:
                cm.f3(new qs6(obj, tLObject2, (Object) tL_error, (byte) (c == true ? 1 : 0)));
                break;
            case 10:
                cm.f3(new qs6(obj, (Object) tL_error, (Object) tLObject2, b5));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                cm.f3(new rk7(tLObject2, (byte) 0));
                break;
            case 12:
                cm.f3(new zw2((Runnable) obj, b8));
                break;
            case 13:
                so7 so7Var = (so7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                so7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                cm.f3(new kg7((yo7) obj, tLObject2, b10));
                break;
            case 15:
                zo7 zo7Var = (zo7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(zo7Var.d(document));
                    }
                }
                cm.f3(new ln7((Object) zo7Var, (Object) tLObject2, (Object) arrayList, (byte) (c2 == true ? 1 : 0)));
                break;
            case 16:
                cm.f3(new vf7((NotificationsSettingsActivity) obj, (byte) 25));
                break;
            case 17:
                cm.f3(new ln7(obj, (Object) tL_error, (Object) tLObject2, (byte) 27));
                break;
            case 18:
                gg8 gg8Var = (gg8) obj;
                if (tL_error != null && tL_error.text != null) {
                    cm.f3(new j18(gg8Var, tL_error, b6));
                    break;
                }
                break;
            case 19:
                cm.f3(new ik8((az8) obj, tLObject2, b7));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                cm.f3(new yf8((Object) premiumPreviewFragment, (Object) tL_error, (Object) tLObject2, (byte) 17));
                break;
            case 21:
                cm.f3(new ik8((PrivacyControlActivity) obj, tLObject2, b10));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    cm.f3(new ik8(privacySettingsActivity, (TL_account.Password) tLObject2, (byte) 28));
                    break;
                }
                break;
            case 23:
                e89 e89Var = (e89) obj;
                int i3 = e89Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    ep7.s1(i3).k4(tL_messages_webPage.users, false);
                    ep7.s1(i3).d4(tL_messages_webPage.chats, false);
                    tLObject2 = tL_messages_webPage.webpage;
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
                                                            strArr[b2] = on6.M0(2131745066, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = on6.M0(2131745066, null);
                                                        }
                                                        arrayList3.add(new ro7(charSequence, strArr, C));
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
                        e89Var.I = webPage;
                    } else {
                        b = 0;
                    }
                    cm.f3(new k39(e89Var, arrayList3, (byte) 16));
                    z = b;
                } else {
                    z = 0;
                }
                e89Var.J = z;
                break;
            case 24:
                cm.f3(new of9((bh9) obj, tLObject2, (byte) 5));
                break;
            case 25:
                cj9 cj9Var = (cj9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    cj9Var.post(new e59(cj9Var, i5, tL_messages_messageReactionsList, b9));
                    break;
                }
                break;
            case 26:
                cm.f3(new gj9((pj9) obj, tLObject2, b11));
                break;
            case 27:
                cm.f3(new of9((ru9) obj, tLObject2, b10));
                break;
            case 28:
                cm.f3(new ay9((nz9) obj, tLObject2, c3 == true ? 1 : 0));
                break;
            default:
                cm.f3(new ay9((t2a) obj, tLObject2, b9));
                break;
        }
    }
}
