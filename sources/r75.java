// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r75 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r75(Object obj, byte b) {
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
        byte b5 = 14;
        byte b6 = 2;
        String str2 = null;
        byte b7 = 22;
        byte b8 = 4;
        byte b9 = 13;
        byte b10 = 18;
        byte b11 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                bm.f3(new ri4((t75) obj, tLObject, (byte) 16));
                break;
            case 1:
                bm.f3(new oj4(obj, (Object) tL_error, (Object) tLObject, (byte) 19));
                break;
            case 2:
                we5 we5Var = (we5) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    lj7.s1(we5Var.b.j1.a).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            case 3:
                bm.f3(new ri4((wj5) obj, tL_error, b4));
                break;
            case 4:
                bm.f3(new rj5((lz5) obj, tLObject, b5));
                break;
            case 5:
                bm.f3(new oj4((wz5) obj, tL_error, tLObject, b4));
                break;
            case 6:
                bm.f3(new z76((uc6) obj, tLObject, b8));
                break;
            case 7:
                bm.f3(new z76((ym6) obj, tL_error, b7));
                break;
            case 8:
                bm.f3(new rz5((on6) obj, tL_error, tLObject, (byte) 28));
                break;
            case 9:
                bm.f3(new tn6((un6) obj, tLObject, tL_error, b11));
                break;
            case 10:
                bm.f3(new tn6(b10, (fc7) obj, tL_error, tLObject));
                break;
            case 11:
                ((ConnectionsManager) obj).cleanup(false);
                bm.f3(new ye7(tLObject, (byte) 0));
                break;
            case 12:
                bm.f3(new uv2((Runnable) obj, b6));
                break;
            case 13:
                yi7 yi7Var = (yi7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject).participant : null;
                boolean z2 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                yi7Var.a(z2, tL_chatAdminRights, str2);
                break;
            case 14:
                bm.f3(new af7((ej7) obj, tLObject, (byte) 17));
                break;
            case 15:
                gj7 gj7Var = (gj7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject instanceof TLRPC.TL_savedMusic) {
                    ArrayList<TLRPC.Document> arrayList2 = ((TLRPC.TL_savedMusic) tLObject).documents;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        TLRPC.Document document = arrayList2.get(i2);
                        i2++;
                        arrayList.add(gj7Var.d(document));
                    }
                }
                bm.f3(new fj7(gj7Var, tLObject, arrayList, (byte) 0));
                break;
            case 16:
                bm.f3(new ca7((NotificationsSettingsActivity) obj, (byte) 23));
                break;
            case 17:
                bm.f3(new fj7((i28) obj, tL_error, tLObject, false, (byte) 25));
                break;
            case 18:
                m98 m98Var = (m98) obj;
                if (tL_error != null && tL_error.text != null) {
                    bm.f3(new g28(m98Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 19:
                bm.f3(new el8(obj, (Object) tLObject, (byte) 8));
                break;
            case 20:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                bm.f3(new ua8(premiumPreviewFragment, tL_error, tLObject, b5));
                break;
            case 21:
                bm.f3(new el8((PrivacyControlActivity) obj, tLObject, b9));
                break;
            case 22:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject != null) {
                    bm.f3(new el8((Object) privacySettingsActivity, tLObject, (byte) 15));
                    break;
                }
                break;
            case 23:
                j19 j19Var = (j19) obj;
                int i3 = j19Var.f;
                if (tLObject instanceof TLRPC.TL_messages_webPage) {
                    TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                    lj7.s1(i3).k4(tL_messages_webPage.users, false);
                    lj7.s1(i3).d4(tL_messages_webPage.chats, false);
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
                                                            strArr[b2] = hi6.M0(2131745102, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = hi6.M0(2131745102, null);
                                                        }
                                                        arrayList3.add(new xi7(charSequence, strArr, C));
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
                        j19Var.F = webPage;
                    } else {
                        b = 0;
                    }
                    bm.f3(new wz8((Object) j19Var, (Object) arrayList3, (byte) 3));
                    z = b;
                } else {
                    z = 0;
                }
                j19Var.G = z;
                break;
            case 24:
                bm.f3(new wz8((da9) obj, tLObject, b7));
                break;
            case 25:
                dc9 dc9Var = (dc9) obj;
                if (tLObject instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject;
                    int i5 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    dc9Var.post(new iy8(dc9Var, i5, tL_messages_messageReactionsList, b8));
                    break;
                }
                break;
            case 26:
                bm.f3(new hc9((qc9) obj, tLObject, b11));
                break;
            case 27:
                bm.f3(new dk9((qn9) obj, tLObject, b9));
                break;
            case 28:
                bm.f3(new dk9((ms9) obj, tLObject, b10));
                break;
            default:
                bm.f3(new dk9((tv9) obj, tLObject, (byte) 21));
                break;
        }
    }
}
