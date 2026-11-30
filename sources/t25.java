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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t25 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t25(Object obj, byte b) {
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
        byte b4 = 10;
        byte b5 = 2;
        String str2 = null;
        byte b6 = 29;
        byte b7 = 22;
        byte b8 = 27;
        byte b9 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                gl.d3(new pf4((v25) obj, tLObject2, (byte) 13));
                break;
            case 1:
                gl.d3(new of4((o65) obj, tL_error, tLObject2, b7));
                break;
            case 2:
                j95 j95Var = (j95) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    ce7.s1(j95Var.b.n1.a).Y3((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 3:
                gl.d3(new pf4((le5) obj, tL_error, (byte) 25));
                break;
            case 4:
                gl.d3(new sh5((bu5) obj, tLObject2, b4));
                break;
            case 5:
                gl.d3(new lt5((lu5) obj, tL_error, tLObject2, b5));
                break;
            case 6:
                gl.d3(new c76((h76) obj, tLObject2, (byte) 0));
                break;
            case 7:
                gl.d3(new c76((ih6) obj, tL_error, (byte) 17));
                break;
            case 8:
                gl.d3(new lt5((yh6) obj, tL_error, tLObject2, b8));
                break;
            case 9:
                gl.d3(new lt5((ei6) obj, tLObject2, tL_error, b6));
                break;
            case 10:
                gl.d3(new di6((b77) obj, tL_error, tLObject2, (byte) 17));
                break;
            case 11:
                gl.d3(new mt2((Runnable) obj, (byte) 3));
                break;
            case 12:
                qd7 qd7Var = (qd7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                qd7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 13:
                gl.d3(new aa7((wd7) obj, tLObject2, (byte) 12));
                break;
            case 14:
                xd7 xd7Var = (xd7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(xd7Var.d(document));
                    }
                }
                gl.d3(new di6(xd7Var, tLObject2, arrayList, b6));
                break;
            case 15:
                gl.d3(new vi7((NotificationsSettingsActivity) obj, (byte) 11));
                break;
            case 16:
                gl.d3(new oe7(obj, (Object) tL_error, (Object) tLObject2, (byte) 21));
                break;
            case 17:
                u28 u28Var = (u28) obj;
                if (tL_error != null && tL_error.text != null) {
                    gl.d3(new an7(u28Var, tL_error, b8));
                    break;
                }
                break;
            case 18:
                gl.d3(new b48((ol8) obj, tLObject2, b7));
                break;
            case 19:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                gl.d3(new a88(premiumPreviewFragment, tL_error, tLObject2, b4));
                break;
            case 20:
                gl.d3(new b48((PrivacyControlActivity) obj, tLObject2, b8));
                break;
            case 21:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    gl.d3(new b48(privacySettingsActivity, (TL_account.Password) tLObject2, b6));
                    break;
                }
                break;
            case 22:
                lu8 lu8Var = (lu8) obj;
                int i3 = lu8Var.f;
                if (tLObject2 instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject2;
                    ce7.s1(i3).j4(tL_messages_webPage.users, false);
                    ce7.s1(i3).c4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = sc6.M0(2131745188, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = sc6.M0(2131745188, null);
                                                        }
                                                        arrayList3.add(new pd7(charSequence, strArr, C));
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
                        lu8Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    gl.d3(new wp8(lu8Var, arrayList3, (byte) 17));
                    z = b;
                } else {
                    z = 0;
                }
                lu8Var.G = z;
                break;
            case 23:
                gl.d3(new v19((j39) obj, tLObject2, (byte) 6));
                break;
            case 24:
                k59 k59Var = (k59) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    k59Var.post(new i59(k59Var, i5, tL_messages_messageReactionsList, b9));
                    break;
                }
                break;
            case 25:
                gl.d3(new n59((w59) obj, tLObject2, b9));
                break;
            case 26:
                gl.d3(new v19((fh9) obj, tLObject2, b7));
                break;
            case 27:
                gl.d3(new v19((am9) obj, tLObject2, b8));
                break;
            case 28:
                gl.d3(new ep9((gp9) obj, tLObject2, b9));
                break;
            default:
                gl.d3(new hp9((ip9) obj, tLObject2, tL_error, b9));
                break;
        }
    }
}
