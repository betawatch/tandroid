// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lk5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        boolean z;
        ?? r16;
        byte b;
        String str;
        int size;
        int i;
        byte b2;
        String[] strArr;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        TLObject tLObject2 = tLObject;
        byte b3 = this.a;
        byte b4 = 4;
        byte b5 = 22;
        String str2 = null;
        byte b6 = 28;
        byte b7 = 3;
        byte b8 = 2;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        byte b9 = 0;
        int i2 = 0;
        Object obj = this.b;
        switch (b3) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                if (tLObject2 instanceof TLRPC.TL_updates) {
                    kq7.w1(rk5Var.b.m1.a).f4((TLRPC.TL_updates) tLObject2, false);
                    break;
                }
                break;
            case 1:
                an.h3(new xe5((pp5) obj, tL_error, (byte) 8));
                break;
            case 2:
                an.h3(new xe5((s56) obj, tLObject2, (byte) 23));
                break;
            case 3:
                an.h3(new c56((c66) obj, tL_error, tLObject2, b8));
                break;
            case 4:
                an.h3(new hc6((ej6) obj, tLObject2, (byte) 13));
                break;
            case 5:
                an.h3(new dt6(obj, (Object) tL_error, (byte) (z2 ? 1 : 0)));
                break;
            case 6:
                an.h3(new rt6(obj, (Object) tL_error, (Object) tLObject2, (byte) 0));
                break;
            case 7:
                an.h3(new rt6(b4, (hu6) obj, tL_error, tLObject2));
                break;
            case 8:
                an.h3(new rt6((zi7) obj, tL_error, tLObject2, b5));
                break;
            case 9:
                ((ConnectionsManager) obj).cleanup(false);
                an.h3(new xm7(tLObject2, (byte) 0));
                break;
            case 10:
                an.h3(new tx2((Runnable) obj, b8));
                break;
            case 11:
                yp7 yp7Var = (yp7) obj;
                TLRPC.ChannelParticipant channelParticipant = tLObject2 instanceof TLRPC.TL_channels_channelParticipant ? ((TLRPC.TL_channels_channelParticipant) tLObject2).participant : null;
                boolean z6 = (tL_error != null || channelParticipant == null || channelParticipant.left) ? false : true;
                if (channelParticipant != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant.admin_rights;
                    str2 = channelParticipant.rank;
                    tL_chatAdminRights = tL_chatAdminRights2;
                } else {
                    tL_chatAdminRights = null;
                }
                yp7Var.a(z6, tL_chatAdminRights, str2);
                break;
            case 12:
                an.h3(new xd7((eq7) obj, tLObject2, b6));
                break;
            case 13:
                fq7 fq7Var = (fq7) obj;
                ArrayList arrayList = new ArrayList();
                if (tLObject2 instanceof kqc) {
                    ArrayList<TLRPC.Document> arrayList2 = ((kqc) tLObject2).documents;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Document document = arrayList2.get(i3);
                        i3++;
                        arrayList.add(fq7Var.d(document));
                    }
                }
                an.h3(new rn7(fq7Var, tLObject2, arrayList, b4));
                break;
            case 14:
                an.h3(new s28((NotificationsSettingsActivity) obj, z3 ? 1 : 0));
                break;
            case 15:
                an.h3(new m98(obj, (Object) tL_error, (Object) tLObject2, (byte) (z4 ? 1 : 0)));
                break;
            case 16:
                mh8 mh8Var = (mh8) obj;
                if (tL_error != null && tL_error.text != null) {
                    an.h3(new y18(mh8Var, tL_error, (byte) 26));
                    break;
                }
                break;
            case 17:
                an.h3(new wi8((k09) obj, tLObject2, (byte) 24));
                break;
            case 18:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.getClass();
                an.h3(new m98(premiumPreviewFragment, tL_error, tLObject2, b5));
                break;
            case 19:
                an.h3(new wi8((PrivacyControlActivity) obj, tLObject2, (byte) 29));
                break;
            case 20:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (tLObject2 != null) {
                    an.h3(new g49(privacySettingsActivity, (TL_account.Password) tLObject2, z5 ? 1 : 0));
                    break;
                }
                break;
            case 21:
                m99 m99Var = (m99) obj;
                int i4 = m99Var.f;
                if (tLObject2 instanceof tnc) {
                    tnc tncVar = (tnc) tLObject2;
                    kq7.w1(i4).q4(tncVar.users, false);
                    kq7.w1(i4).j4(tncVar.chats, false);
                    tLObject2 = tncVar.webpage;
                }
                if (tLObject2 instanceof TLRPC.WebPage) {
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.WebPage webPage = (TLRPC.WebPage) tLObject2;
                    TL_iv.Page page = webPage.cached_page;
                    if (page != null) {
                        int size3 = page.blocks.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size3) {
                                TL_iv.PageBlock pageBlock = webPage.cached_page.blocks.get(i5);
                                if (pageBlock instanceof TL_iv.pageBlockList) {
                                    if (i5 != 0) {
                                        TL_iv.PageBlock pageBlock2 = webPage.cached_page.blocks.get(i5 - 1);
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
                                                            strArr[b2] = qo6.M0(2131745024, null);
                                                            strArr[1] = str;
                                                        } else {
                                                            strArr = new String[1];
                                                            strArr[b2] = qo6.M0(2131745024, null);
                                                        }
                                                        arrayList3.add(new xp7(charSequence, strArr, C));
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
                                i5++;
                                b9 = b;
                            } else {
                                b = b9;
                            }
                        }
                        m99Var.I = webPage;
                        r16 = b;
                    } else {
                        r16 = false;
                    }
                    an.h3(new g49(m99Var, arrayList3, (byte) 20));
                    z = r16;
                } else {
                    z = false;
                }
                m99Var.J = z;
                break;
            case 22:
                an.h3(new wg9((pi9) obj, tLObject2, (byte) 9));
                break;
            case 23:
                rk9 rk9Var = (rk9) obj;
                if (tLObject2 instanceof TLRPC.TL_messages_messageReactionsList) {
                    TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) tLObject2;
                    int i6 = tL_messages_messageReactionsList.count;
                    tL_messages_messageReactionsList.users.size();
                    rk9Var.post(new p89(rk9Var, i6, tL_messages_messageReactionsList, b7));
                    break;
                }
                break;
            case 24:
                an.h3(new uk9((dl9) obj, tLObject2, b9));
                break;
            case 25:
                an.h3(new wg9((cw9) obj, tLObject2, b6));
                break;
            case 26:
                an.h3(new wy9((x0a) obj, tLObject2, b7));
                break;
            case 27:
                an.h3(new wy9((c4a) obj, tLObject2, (byte) 6));
                break;
            case 28:
                an.h3(new zc9((d4a) obj, tLObject2, tL_error, (byte) 12));
                break;
            default:
                x7a x7aVar = (x7a) obj;
                int i7 = x7aVar.e;
                if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    kq7.w1(i7).q4(groupcall.users, false);
                    kq7.w1(i7).j4(groupcall.chats, false);
                    if (x7aVar.S != null && !x7aVar.w) {
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (dm3.n(groupcall.participants.get(i2).peer) == x7aVar.b) {
                                    x7aVar.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = x7aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = x7aVar.S;
                            String str3 = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = x7a.J(tL_groupCallParticipantVideo);
                            x7aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str3, J, x7aVar.T, dm3.n(x7aVar.y.peer));
                            an.h3(new wy9(x7aVar, x7aVar.y.video.endpoint, (byte) 16));
                            break;
                        } else {
                            an.h3(new s7a(x7aVar, b8));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
