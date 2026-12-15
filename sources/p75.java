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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p75 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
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
        byte b4 = 29;
        String str2 = null;
        byte b5 = 12;
        byte b6 = 17;
        byte b7 = 14;
        byte b8 = 2;
        byte b9 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                bm.f3(new pi4((r75) obj, tLObject, (byte) 16));
                break;
            case 1:
                bm.f3(new mj4(obj, (Object) tL_error, (Object) tLObject, (byte) 19));
                break;
            case 2:
                ue5 ue5Var = (ue5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ij7.s1(ue5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                bm.f3(new pi4((uj5) obj, tL_error, b4));
                break;
            case 4:
                bm.f3(new pj5((jz5) obj, tLObject, b7));
                break;
            case 5:
                bm.f3(new mj4((uz5) obj, tL_error, tLObject, b4));
                break;
            case 6:
                bm.f3(new x76((sc6) obj, tLObject, (byte) 4));
                break;
            case 7:
                bm.f3(new x76((wm6) obj, tL_error, (byte) 22));
                break;
            case 8:
                bm.f3(new pz5((mn6) obj, tL_error, tLObject, (byte) 28));
                break;
            case 9:
                bm.f3(new rn6((sn6) obj, tLObject, tL_error, b9));
                break;
            case 10:
                bm.f3(new rn6((byte) 18, obj, (Object) tL_error, tLObject));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                bm.f3(new ve7(tLObject, (byte) 0));
                break;
            case 12:
                bm.f3(new uv2((Runnable) obj, b8));
                break;
            case 13:
                vi7 vi7Var = (vi7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                vi7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                bm.f3(new xe7((bj7) obj, tLObject, b6));
                break;
            case 15:
                dj7 dj7Var = (dj7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(dj7Var.d(document));
                    }
                }
                bm.f3(new cj7(dj7Var, tLObject, arrayList, (byte) 0));
                break;
            case 16:
                bm.f3(new z97((NotificationsSettingsActivity) obj, (byte) 23));
                break;
            case 17:
                bm.f3(new cj7((e28) obj, tL_error, tLObject, false, (byte) 25));
                break;
            case 18:
                j98 j98Var = (j98) obj;
                if (tL_error != null && tL_error.text != null) {
                    bm.f3(new p48(j98Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 19:
                bm.f3(new bl8((ds8) obj, tLObject, (byte) 7));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                bm.f3(new ra8(premiumPreviewFragment, tL_error, tLObject, b7));
                break;
            case 21:
                bm.f3(new bl8((PrivacyControlActivity) obj, tLObject, b5));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    bm.f3(new bl8(privacySettingsActivity, (TL_account.Password) tLObject, b7));
                    break;
                }
                break;
            case 23:
                g19 g19Var = (g19) obj;
                int i3 = g19Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    ij7.s1(i3).k4(tL_messages_webPage.users, false);
                    ij7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = fi6.M0(2131745102, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = fi6.M0(2131745102, null);
                                                        }
                                                        arrayList3.add(new ui7(charSequence, strArr, C));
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
                                i4++;
                                b9 = b;
                            } else {
                                b = b9;
                            }
                        }
                        g19Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    bm.f3(new j09(g19Var, arrayList3, b8));
                    z = b;
                } else {
                    z = 0;
                }
                g19Var.G = z;
                break;
            case 24:
                bm.f3(new j09((aa9) obj, tLObject, (byte) 21));
                break;
            case 25:
                ac9 ac9Var = (ac9) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    ac9Var.post(new i09((Object) ac9Var, i5, (Object) tL_messages_messageReactionsList, (byte) 3));
                    break;
                }
                break;
            case 26:
                bm.f3(new ec9((nc9) obj, tLObject, b9));
                break;
            case 27:
                bm.f3(new ak9((nn9) obj, tLObject, b5));
                break;
            case 28:
                bm.f3(new ak9((js9) obj, tLObject, b6));
                break;
            default:
                bm.f3(new ak9((qv9) obj, tLObject, (byte) 20));
                break;
        }
    }
}
