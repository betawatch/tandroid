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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gi(int i, sh0 sh0Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = sh0Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01af  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        ep7 ep7Var;
        long j;
        String str2;
        long j2;
        long j3;
        boolean z;
        long j4;
        String str3;
        String str4;
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 10;
        boolean z2 = true;
        int i = this.b;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                ee eeVar = (ee) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    cm.f3(new fd(eeVar, (byte) 3));
                    break;
                } else {
                    cm.f3(new tj7((Object) sharedPreferences, tLObject, (Object) eeVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                cm.f3(new pf(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                cm.f3(new pf((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                cm.f3(new tj7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.G1;
                cm.g3(new tj7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                l47 l47Var = (l47) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (tLObject == null) {
                    cm.f3(new b27(l47Var, str7, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str6)) {
                        l47Var.getMessagesStorage().a.b(new b27(l47Var, str7, (byte) 1));
                        break;
                    } else {
                        l47Var.getMessagesStorage().a.b(new qs6((Object) l47Var, (Object) tL_emojiKeywordsDifference, (Object) str7, b3));
                        cm.f3(new k17(l47Var, b3));
                        break;
                    }
                }
                break;
            case 6:
                ep7 ep7Var2 = (ep7) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                int i2 = ep7Var2.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        ep7Var2.r2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        cm.f3(new qk7(ep7Var2, b3));
                        str = "nextPromoInfoCheckTime";
                        ep7Var = ep7Var2;
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str2 = str9;
                            j2 = 0;
                        } else {
                            long j5 = peer.user_id;
                            if (j5 != 0) {
                                j2 = j5;
                            } else {
                                long j6 = peer.chat_id;
                                if (j6 != 0) {
                                    long j7 = -j6;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            j3 = j7;
                                            if (chat.id != tL_help_promoData.peer.chat_id) {
                                                i4++;
                                                j7 = j3;
                                            } else if (chat.kicked || chat.restricted) {
                                                z = true;
                                            }
                                        } else {
                                            j3 = j7;
                                        }
                                    }
                                    z = false;
                                    z3 = z;
                                    j2 = j3;
                                } else {
                                    long j8 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            str2 = str9;
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                                str9 = str2;
                                            } else if (chat2.kicked || chat2.restricted) {
                                                j2 = j8;
                                                z3 = true;
                                            }
                                        } else {
                                            str2 = str9;
                                        }
                                    }
                                    j2 = j8;
                                    z3 = false;
                                }
                            }
                            str2 = str9;
                        }
                        ep7Var2.x2 = j2;
                        if (tL_help_promoData.proxy) {
                            ep7Var2.y2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            j4 = j2;
                            ep7Var2.y2 = 2;
                            ep7Var2.B2 = nk4.q(str8, str2);
                            ep7Var2.z2 = tL_help_promoData.psa_message;
                            ep7Var2.r2 = tL_help_promoData.expires;
                            SharedPreferences.Editor edit = ep7.e1().edit();
                            edit.putLong("proxy_dialog", ep7Var2.x2);
                            edit.putString("proxyDialogAddress", ep7Var2.B2);
                            edit.putInt("promo_dialog_type", ep7Var2.y2);
                            str3 = ep7Var2.z2;
                            if (str3 == null) {
                                edit.putString("promo_psa_message", str3);
                            } else {
                                edit.remove("promo_psa_message");
                            }
                            str4 = ep7Var2.A2;
                            if (str4 == null) {
                                edit.putString("promo_psa_type", str4);
                            } else {
                                edit.remove("promo_psa_type");
                            }
                            str = "nextPromoInfoCheckTime";
                            edit.putInt(str, ep7Var2.r2);
                            edit.commit();
                            cm.f3(new kg7(ep7Var2, tL_help_promoData, (byte) 9));
                            if (z3) {
                                ep7Var = ep7Var2;
                                j = 0;
                                cm.f3(new zj7((Object) ep7Var, j4, (Object) tL_help_promoData, i3, (byte) 9));
                            } else {
                                ep7Var = ep7Var2;
                                j = 0;
                            }
                            z2 = z3;
                        } else {
                            ep7Var2.y2 = 1;
                            ep7Var2.A2 = tL_help_promoData.psa_type;
                        }
                        j4 = j2;
                        ep7Var2.B2 = nk4.q(str8, str2);
                        ep7Var2.z2 = tL_help_promoData.psa_message;
                        ep7Var2.r2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit2 = ep7.e1().edit();
                        edit2.putLong("proxy_dialog", ep7Var2.x2);
                        edit2.putString("proxyDialogAddress", ep7Var2.B2);
                        edit2.putInt("promo_dialog_type", ep7Var2.y2);
                        str3 = ep7Var2.z2;
                        if (str3 == null) {
                        }
                        str4 = ep7Var2.A2;
                        if (str4 == null) {
                        }
                        str = "nextPromoInfoCheckTime";
                        edit2.putInt(str, ep7Var2.r2);
                        edit2.commit();
                        cm.f3(new kg7(ep7Var2, tL_help_promoData, (byte) 9));
                        if (z3) {
                        }
                        z2 = z3;
                    } else {
                        str = "nextPromoInfoCheckTime";
                        ep7Var = ep7Var2;
                        j = 0;
                        ep7Var.r2 = ep7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z2 = true;
                    }
                    if (z2) {
                        ep7Var.x2 = j;
                        ep7.e1().edit().putLong("proxy_dialog", ep7Var.x2).remove("proxyDialogAddress").putInt(str, ep7Var.r2).commit();
                        ep7Var.t2 = 0;
                        ep7Var.s2 = false;
                        cm.f3(new pm7(ep7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                sh0 sh0Var = (sh0) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        cm.f3(new uf6(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    ep7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(sh0Var);
                    break;
                }
                break;
            case 8:
                cm.f3(new tj7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                m0b m0bVar = (m0b) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                cm.f3(new sj0((ee[]) obj2, b2));
                int i6 = this.b;
                if (tL_error != null) {
                    cm.f3(new qta((Object) m0bVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 3));
                    break;
                } else {
                    ep7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                bw0 bw0Var = (bw0) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj3 != null) {
                    mk4.n(i).u(new Object[]{tL_messages_getAttachedStickers, bw0Var}, obj3);
                    break;
                } else {
                    bw0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ gi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ gi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ gi(LaunchActivity launchActivity, Uri uri, int i, ee eeVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = eeVar;
    }
}
