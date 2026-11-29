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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o35 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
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
        byte b5 = 13;
        byte b6 = 26;
        byte b7 = 2;
        String str2 = null;
        byte b8 = 24;
        char c = 1;
        byte b9 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                hm.c3(new vf4((q35) obj, tLObject2, (byte) 14));
                break;
            case 1:
                hm.c3(new wf4(obj, (Object) tL_error, (Object) tLObject2, (byte) 22));
                break;
            case 2:
                ea5 ea5Var = (ea5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    ye7.t1(ea5Var.b.n1.a).Z3((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 3:
                hm.c3(new vf4((gf5) obj, tL_error, b6));
                break;
            case 4:
                hm.c3(new hi5((wu5) obj, tLObject2, (byte) 11));
                break;
            case 5:
                hm.c3(new gu5((gv5) obj, tL_error, tLObject2, b7));
                break;
            case 6:
                hm.c3(new x56((c86) obj, tLObject2, c == true ? 1 : 0));
                break;
            case 7:
                hm.c3(new x56((ei6) obj, tL_error, (byte) 18));
                break;
            case 8:
                hm.c3(new gu5(obj, (Object) tL_error, (Object) tLObject2, (byte) 27));
                break;
            case 9:
                hm.c3(new gu5((bj6) obj, tLObject2, tL_error, b4));
                break;
            case 10:
                hm.c3(new aj6((v77) obj, tL_error, tLObject2, (byte) 17));
                break;
            case 11:
                hm.c3(new ju2((Runnable) obj, (byte) 3));
                break;
            case 12:
                me7 me7Var = (me7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                me7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                hm.c3(new sa7((se7) obj, tLObject2, b5));
                break;
            case 14:
                te7 te7Var = (te7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(te7Var.d(document));
                    }
                }
                hm.c3(new aj6(te7Var, tLObject2, arrayList, b4));
                break;
            case 15:
                hm.c3(new c97((NotificationsSettingsActivity) obj, b5));
                break;
            case 16:
                hm.c3(new kf7(obj, (Object) tL_error, (Object) tLObject2, (byte) 16));
                break;
            case 17:
                e38 e38Var = (e38) obj;
                if (tL_error != null && tL_error.text != null) {
                    hm.c3(new vn7(e38Var, tL_error, b8));
                    break;
                }
                break;
            case 18:
                hm.c3(new h78((yl8) obj, tLObject2, (byte) 19));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                hm.c3(new bd8(premiumPreviewFragment, tL_error, tLObject2, (byte) 5));
                break;
            case 20:
                hm.c3(new h78((PrivacyControlActivity) obj, tLObject2, b8));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    hm.c3(new h78(privacySettingsActivity, (TL_account.Password) tLObject2, b6));
                    break;
                }
                break;
            case 22:
                uu8 uu8Var = (uu8) obj;
                int i3 = uu8Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    ye7.t1(i3).k4(tL_messages_webPage.users, false);
                    ye7.t1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = nd6.M0(2131745164, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = nd6.M0(2131745164, null);
                                                        }
                                                        arrayList3.add(new le7(charSequence, strArr, C));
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
                        uu8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    hm.c3(new lr8(uu8Var, arrayList3, (byte) 15));
                    z = b;
                } else {
                    z = 0;
                }
                uu8Var.G = z;
                break;
            case 23:
                hm.c3(new d29((q39) obj, tLObject2, (byte) 4));
                break;
            case 24:
                r59 r59Var = (r59) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    r59Var.post(new p59(r59Var, i5, tL_messages_messageReactionsList, b9));
                    break;
                }
                break;
            case 25:
                hm.c3(new v59((e69) obj, tLObject2, b9));
                break;
            case 26:
                hm.c3(new d29((oh9) obj, tLObject2, (byte) 20));
                break;
            case 27:
                hm.c3(new d29((km9) obj, tLObject2, (byte) 25));
                break;
            case 28:
                hm.c3(new d29((qp9) obj, tLObject2, (byte) 28));
                break;
            default:
                hm.c3(new bd8((rp9) obj, tLObject2, tL_error, b8));
                break;
        }
    }
}
