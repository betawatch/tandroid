// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fi(int i, jx1 jx1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = jx1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        long j;
        long j2;
        long j3;
        String str3;
        boolean z;
        byte b = this.a;
        byte b2 = 10;
        int i = this.b;
        boolean z2 = true;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                de deVar = (de) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    bm.f3(new fd(deVar, (byte) 3));
                    break;
                } else {
                    bm.f3(new md7((Object) sharedPreferences, tLObject, (Object) deVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                bm.f3(new of(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                bm.f3(new of((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                bm.f3(new md7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.C1;
                bm.g3(new md7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                dy6 dy6Var = (dy6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    bm.f3(new tv6(dy6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        dy6Var.getMessagesStorage().a.b(new tv6(dy6Var, str6, (byte) 1));
                        break;
                    } else {
                        dy6Var.getMessagesStorage().a.b(new fn6((Object) dy6Var, (Object) tL_emojiKeywordsDifference, (Object) str6, (byte) 7));
                        bm.f3(new cv6(dy6Var, b2));
                        break;
                    }
                }
                break;
            case 6:
                xi7 xi7Var = (xi7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = xi7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxyDialogAddress";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        xi7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        bm.f3(new je7(xi7Var, b2));
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str3 = "proxyDialogAddress";
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str3 = "proxyDialogAddress";
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str3 = str9;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str3 = str9;
                                            if (chat.id == tL_help_promoData.peer.chat_id) {
                                                z = chat.kicked || chat.restricted;
                                            } else {
                                                i4++;
                                                str9 = str3;
                                            }
                                        }
                                    }
                                    z3 = z;
                                } else {
                                    str3 = "proxyDialogAddress";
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
                        xi7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            xi7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            xi7Var.v2 = 2;
                        } else {
                            xi7Var.v2 = 1;
                            xi7Var.x2 = tL_help_promoData.psa_type;
                        }
                        xi7Var.y2 = bh4.o(str7, str8);
                        xi7Var.w2 = tL_help_promoData.psa_message;
                        xi7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = xi7.e1().edit();
                        edit.putLong("proxy_dialog", xi7Var.u2);
                        str = str3;
                        edit.putString(str, xi7Var.y2);
                        edit.putInt("promo_dialog_type", xi7Var.v2);
                        String str10 = xi7Var.w2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = xi7Var.x2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", xi7Var.o2);
                        edit.commit();
                        bm.f3(new le7(xi7Var, tL_help_promoData, (byte) 1));
                        str2 = "proxy_dialog";
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            bm.f3(new sd7((Object) xi7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z2 = z3;
                    } else {
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                        xi7Var.o2 = xi7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z2 = true;
                    }
                    if (z2) {
                        xi7Var.u2 = j;
                        xi7.e1().edit().putLong(str2, xi7Var.u2).remove(str).putInt("nextPromoInfoCheckTime", xi7Var.o2).commit();
                        xi7Var.q2 = 0;
                        xi7Var.p2 = false;
                        bm.f3(new kg7(xi7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                jx1 jx1Var = (jx1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        bm.f3(new r96(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    xi7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(jx1Var);
                    break;
                }
                break;
            case 8:
                bm.f3(new md7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                kra kraVar = (kra) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new fj0((de[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    bm.f3(new wka((FrameLayout) kraVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 2));
                    break;
                } else {
                    xi7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                nv0 nv0Var = (nv0) obj;
                if (tL_error != null && ig4.r(tL_error.text) && obj3 != null) {
                    ig4.n(i).u(new Object[]{tL_messages_getAttachedStickers, nv0Var}, obj3);
                    break;
                } else {
                    nv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ fi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ fi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ fi(LaunchActivity launchActivity, Uri uri, int i, de deVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = deVar;
    }
}
