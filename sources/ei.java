// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ei implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ei(int i, hh0 hh0Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = hh0Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        long j;
        long j2;
        long j3;
        String str2;
        boolean z;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 9;
        int i = this.b;
        boolean z2 = true;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                ce ceVar = (ce) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    am.f3(new ed(ceVar, (byte) 3));
                    break;
                } else {
                    am.f3(new ad7((Object) sharedPreferences, tLObject, (Object) ceVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                am.f3(new nf(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                am.f3(new nf((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                am.f3(new ad7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str3 = LaunchActivity.D1;
                am.g3(new ad7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                rx6 rx6Var = (rx6) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                if (tLObject == null) {
                    am.f3(new hv6(rx6Var, str5, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str4)) {
                        rx6Var.getMessagesStorage().a.b(new hv6(rx6Var, str5, (byte) 1));
                        break;
                    } else {
                        rx6Var.getMessagesStorage().a.b(new vm6(rx6Var, tL_emojiKeywordsDifference, str5, b3));
                        am.f3(new qu6(rx6Var, b2));
                        break;
                    }
                }
                break;
            case 6:
                li7 li7Var = (li7) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                int i2 = li7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str8 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        li7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        am.f3(new xd7(li7Var, b2));
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str2 = "proxy_dialog";
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str2 = str8;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str2 = str8;
                                            if (chat.id == tL_help_promoData.peer.chat_id) {
                                                z = chat.kicked || chat.restricted;
                                            } else {
                                                i4++;
                                                str8 = str2;
                                            }
                                        }
                                    }
                                    z3 = z;
                                } else {
                                    str2 = "proxy_dialog";
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                            } else if (chat2.kicked || chat2.restricted) {
                                                z3 = true;
                                            }
                                        }
                                    }
                                    z3 = false;
                                }
                            }
                        }
                        li7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            li7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            li7Var.v2 = 2;
                        } else {
                            li7Var.v2 = 1;
                            li7Var.x2 = tL_help_promoData.psa_type;
                        }
                        li7Var.y2 = ah4.o(str6, str7);
                        li7Var.w2 = tL_help_promoData.psa_message;
                        li7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = li7.e1().edit();
                        str = str2;
                        edit.putLong(str, li7Var.u2);
                        edit.putString("proxyDialogAddress", li7Var.y2);
                        edit.putInt("promo_dialog_type", li7Var.v2);
                        String str9 = li7Var.w2;
                        if (str9 != null) {
                            edit.putString("promo_psa_message", str9);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str10 = li7Var.x2;
                        if (str10 != null) {
                            edit.putString("promo_psa_type", str10);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", li7Var.o2);
                        edit.commit();
                        am.f3(new zd7(li7Var, tL_help_promoData, (byte) 1));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            am.f3(new gd7((Object) li7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z2 = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        li7Var.o2 = li7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z2 = true;
                    }
                    if (z2) {
                        li7Var.u2 = j;
                        li7.e1().edit().putLong(str, li7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", li7Var.o2).commit();
                        li7Var.q2 = 0;
                        li7Var.p2 = false;
                        am.f3(new xf7(li7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                hh0 hh0Var = (hh0) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        am.f3(new p96(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    li7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    am.f3(hh0Var);
                    break;
                }
                break;
            case 8:
                am.f3(new ad7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                era eraVar = (era) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                am.f3(new gj0((ce[]) obj2, b3));
                int i6 = this.b;
                if (tL_error != null) {
                    am.f3(new cka((Object) eraVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 3));
                    break;
                } else {
                    li7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                nv0 nv0Var = (nv0) obj;
                if (tL_error != null && hg4.r(tL_error.text) && obj3 != null) {
                    hg4.n(i).u(new Object[]{tL_messages_getAttachedStickers, nv0Var}, obj3);
                    break;
                } else {
                    nv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ ei(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ei(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ei(LaunchActivity launchActivity, Uri uri, int i, ce ceVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = ceVar;
    }
}
