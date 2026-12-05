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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class th implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th(int i, ax1 ax1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ax1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x011f, code lost:
    
        if (r2.restricted == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0156, code lost:
    
        if (r2.restricted == false) goto L63;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        long j;
        boolean z;
        long j2;
        long j3;
        String str2;
        String str3;
        byte b = this.a;
        int i = this.b;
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
                    pl.e3(new zb7((Object) sharedPreferences, tLObject, (Object) qdVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                pl.e3(new bf(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                pl.e3(new bf((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                pl.e3(new zb7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.C1;
                pl.f3(new zb7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                sw6 sw6Var = (sw6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    pl.e3(new iu6(sw6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        sw6Var.getMessagesStorage().a.b(new iu6(sw6Var, str6, (byte) 1));
                        break;
                    } else {
                        sw6Var.getMessagesStorage().a.b(new ll6(sw6Var, tL_emojiKeywordsDifference, str6, (byte) 8));
                        pl.e3(new rt6(sw6Var, (byte) 10));
                        break;
                    }
                }
            case 6:
                kh7 kh7Var = (kh7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = kh7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        kh7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        pl.e3(new wc7(kh7Var, (byte) 21));
                        z = true;
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str2 = "proxy_dialog";
                            z = false;
                            str3 = str8;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                                z = false;
                                str3 = str8;
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str2 = str9;
                                            str3 = str8;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str3 = str8;
                                            str2 = str9;
                                            if (chat.id != tL_help_promoData.peer.chat_id) {
                                                i4++;
                                                str9 = str2;
                                                str8 = str3;
                                            } else if (!chat.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = true;
                                } else {
                                    str2 = "proxy_dialog";
                                    str3 = str8;
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= tL_help_promoData.chats.size()) {
                                            break;
                                        } else {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                            } else if (!chat2.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = true;
                                }
                            }
                        }
                        kh7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            kh7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            kh7Var.v2 = 2;
                        } else {
                            kh7Var.v2 = 1;
                            kh7Var.x2 = tL_help_promoData.psa_type;
                        }
                        kh7Var.y2 = tg4.p(str7, str3);
                        kh7Var.w2 = tL_help_promoData.psa_message;
                        kh7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = kh7.e1().edit();
                        str = str2;
                        edit.putLong(str, kh7Var.u2);
                        edit.putString("proxyDialogAddress", kh7Var.y2);
                        edit.putInt("promo_dialog_type", kh7Var.v2);
                        String str10 = kh7Var.w2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = kh7Var.x2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", kh7Var.o2);
                        edit.commit();
                        pl.e3(new fd7(kh7Var, tL_help_promoData, (byte) 4));
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            pl.e3(new fc7((Object) kh7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        kh7Var.o2 = kh7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        kh7Var.u2 = j;
                        kh7.e1().edit().putLong(str, kh7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", kh7Var.o2).commit();
                        kh7Var.q2 = 0;
                        kh7Var.p2 = false;
                        pl.e3(new ye7(kh7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 7:
                ax1 ax1Var = (ax1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        pl.e3(new g86(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    kh7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(ax1Var);
                    break;
                }
                break;
            case 8:
                pl.e3(new zb7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                bqa bqaVar = (bqa) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                pl.e3(new vi0((qd[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    pl.e3(new ama((Object) bqaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 0));
                    break;
                } else {
                    kh7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                dv0 dv0Var = (dv0) obj;
                if (tL_error != null && ag4.r(tL_error.text) && obj3 != null) {
                    ag4.n(i).u(new Object[]{tL_messages_getAttachedStickers, dv0Var}, obj3);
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
