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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class th implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th(int i, bx1 bx1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = bx1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        long j2;
        long j3;
        String str;
        boolean z;
        byte b = this.a;
        int i = this.b;
        boolean z2 = true;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                qd qdVar = (qd) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    pl.e3(new cd(qdVar, (byte) 2));
                    break;
                } else {
                    pl.e3(new ob7((Object) sharedPreferences, tLObject, (Object) qdVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                pl.e3(new bf(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                pl.e3(new bf((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                pl.e3(new ob7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str2 = LaunchActivity.C1;
                pl.f3(new ob7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                iw6 iw6Var = (iw6) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (tLObject == null) {
                    pl.e3(new yt6(iw6Var, str4, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str3)) {
                        iw6Var.getMessagesStorage().a.b(new yt6(iw6Var, str4, (byte) 1));
                        break;
                    } else {
                        iw6Var.getMessagesStorage().a.b(new kl6((Object) iw6Var, (Object) tL_emojiKeywordsDifference, (Object) str4, (byte) 7));
                        pl.e3(new ht6(iw6Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                ah7 ah7Var = (ah7) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                int i2 = ah7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        ah7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        pl.e3(new oc7(ah7Var, (byte) 20));
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str = str6;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str = str6;
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str = str6;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str = str6;
                                            if (chat.id == tL_help_promoData.peer.chat_id) {
                                                z = chat.kicked || chat.restricted;
                                            } else {
                                                i4++;
                                                str6 = str;
                                            }
                                        }
                                    }
                                    z3 = z;
                                } else {
                                    str = str6;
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
                        ah7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            ah7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            ah7Var.v2 = 2;
                        } else {
                            ah7Var.v2 = 1;
                            ah7Var.x2 = tL_help_promoData.psa_type;
                        }
                        ah7Var.y2 = en4.o(str5, str);
                        ah7Var.w2 = tL_help_promoData.psa_message;
                        ah7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = ah7.e1().edit();
                        edit.putLong("proxy_dialog", ah7Var.u2);
                        edit.putString("proxyDialogAddress", ah7Var.y2);
                        edit.putInt("promo_dialog_type", ah7Var.v2);
                        String str7 = ah7Var.w2;
                        if (str7 != null) {
                            edit.putString("promo_psa_message", str7);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str8 = ah7Var.x2;
                        if (str8 != null) {
                            edit.putString("promo_psa_type", str8);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", ah7Var.o2);
                        edit.commit();
                        pl.e3(new hd7(ah7Var, tL_help_promoData, (byte) 1));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            pl.e3(new ub7((Object) ah7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z2 = z3;
                    } else {
                        j = 0;
                        ah7Var.o2 = ah7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z2 = true;
                    }
                    if (z2) {
                        ah7Var.u2 = j;
                        ah7.e1().edit().putLong("proxy_dialog", ah7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ah7Var.o2).commit();
                        ah7Var.q2 = 0;
                        ah7Var.p2 = false;
                        pl.e3(new oe7(ah7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                bx1 bx1Var = (bx1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        pl.e3(new w76(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    ah7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(bx1Var);
                    break;
                }
                break;
            case 8:
                pl.e3(new ob7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                uoa uoaVar = (uoa) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                pl.e3(new vi0((qd[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    pl.e3(new tka((Object) uoaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 0));
                    break;
                } else {
                    ah7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                dv0 dv0Var = (dv0) obj;
                if (tL_error != null && rf4.r(tL_error.text) && obj3 != null) {
                    rf4.n(i).u(new Object[]{tL_messages_getAttachedStickers, dv0Var}, obj3);
                    break;
                } else {
                    dv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ th(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ th(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ th(LaunchActivity launchActivity, Uri uri, int i, qd qdVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = qdVar;
    }
}
