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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o35 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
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
        byte b4 = 13;
        byte b5 = 29;
        byte b6 = 2;
        String str2 = null;
        byte b7 = 23;
        byte b8 = 28;
        char c = 1;
        char c2 = 1;
        byte b9 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                hl.d3(new vf4((q35) obj, tLObject2, b4));
                break;
            case 1:
                hl.d3(new uf4(obj, (Object) tL_error, (Object) tLObject2, (byte) 22));
                break;
            case 2:
                na5 na5Var = (na5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    ef7.s1(na5Var.b.n1.a).Y3((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 3:
                hl.d3(new vf4((pf5) obj, tL_error, (byte) 26));
                break;
            case 4:
                hl.d3(new qi5((ev5) obj, tLObject2, (byte) 11));
                break;
            case 5:
                hl.d3(new ou5((ov5) obj, tL_error, tLObject2, b6));
                break;
            case 6:
                hl.d3(new f66((k86) obj, tLObject2, c == true ? 1 : 0));
                break;
            case 7:
                hl.d3(new f66((ni6) obj, tL_error, (byte) 18));
                break;
            case 8:
                hl.d3(new ou5(obj, (Object) tL_error, (Object) tLObject2, (byte) 27));
                break;
            case 9:
                hl.d3(new ou5((jj6) obj, tLObject2, tL_error, b5));
                break;
            case 10:
                hl.d3(new ij6((d87) obj, tL_error, tLObject2, (byte) 17));
                break;
            case 11:
                hl.d3(new nt2((Runnable) obj, (byte) 3));
                break;
            case 12:
                se7 se7Var = (se7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                se7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                hl.d3(new ya7((ye7) obj, tLObject2, b4));
                break;
            case 14:
                ze7 ze7Var = (ze7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(ze7Var.d(document));
                    }
                }
                hl.d3(new ij6(ze7Var, tLObject2, arrayList, b5));
                break;
            case 15:
                hl.d3(new qg7((NotificationsSettingsActivity) obj, (byte) 12));
                break;
            case 16:
                hl.d3(new qf7(obj, (Object) tL_error, (Object) tLObject2, (byte) 21));
                break;
            case 17:
                b48 b48Var = (b48) obj;
                if (tL_error != null && tL_error.text != null) {
                    hl.d3(new co7(b48Var, tL_error, b8));
                    break;
                }
                break;
            case 18:
                hl.d3(new i58((xm8) obj, tLObject2, b7));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                hl.d3(new h98((Object) premiumPreviewFragment, (Object) tL_error, (Object) tLObject2, (byte) 10));
                break;
            case 20:
                hl.d3(new i58((PrivacyControlActivity) obj, tLObject2, b8));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    hl.d3(new er8(privacySettingsActivity, (TL_account.Password) tLObject2, b9));
                    break;
                }
                break;
            case 22:
                uv8 uv8Var = (uv8) obj;
                int i3 = uv8Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    ef7.s1(i3).j4(tL_messages_webPage.users, false);
                    ef7.s1(i3).c4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = xd6.M0(2131745188, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = xd6.M0(2131745188, null);
                                                        }
                                                        arrayList3.add(new re7(charSequence, strArr, C));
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
                        uv8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    hl.d3(new er8(uv8Var, arrayList3, (byte) 18));
                    z = b;
                } else {
                    z = 0;
                }
                uv8Var.G = z;
                break;
            case 23:
                hl.d3(new c39((p49) obj, tLObject2, (byte) 7));
                break;
            case 24:
                q69 q69Var = (q69) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    q69Var.post(new o69(q69Var, i5, tL_messages_messageReactionsList, b9));
                    break;
                }
                break;
            case 25:
                hl.d3(new t69((c79) obj, tLObject2, b9));
                break;
            case 26:
                hl.d3(new c39((mi9) obj, tLObject2, b7));
                break;
            case 27:
                hl.d3(new c39((hn9) obj, tLObject2, b8));
                break;
            case 28:
                hl.d3(new fp9((nq9) obj, tLObject2, c2 == true ? 1 : 0));
                break;
            default:
                hl.d3(new oq9((pq9) obj, tLObject2, tL_error, b9));
                break;
        }
    }
}
