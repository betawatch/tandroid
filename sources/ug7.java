// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug7 implements cqc {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ug7(int i, String str, boolean[] zArr, h95 h95Var, TLRPC.User user, String str2) {
        this.c = i;
        this.b = str;
        this.d = zArr;
        this.e = h95Var;
        this.f = user;
        this.g = str2;
    }

    @Override // cqc
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                int i = this.c;
                tg7 tg7Var = (tg7) this.g;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                if (!zArr[0]) {
                    botInfoArr[0] = botInfo;
                    if (botInfo != null) {
                        tg7Var.run();
                        break;
                    } else {
                        TLRPC.UserFull a2 = pk7Var.a2(user.id);
                        if (a2 != null) {
                            botInfoArr[0] = a2.bot_info;
                            tg7Var.run();
                            break;
                        } else if (!zArr[0]) {
                            pk7Var.h3(user, i, true, new rd(zArr, botInfoArr, tg7Var, (byte) 29));
                            break;
                        }
                    }
                }
                break;
            case 1:
                pk7 pk7Var2 = (pk7) this.b;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                int[] iArr = (int[]) this.e;
                int i2 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                w38 w38Var = (w38) this.g;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers2 = (TLRPC.TL_messages_invitedUsers) obj;
                pk7Var2.getClass();
                if (tL_messages_invitedUsers2 != null) {
                    tL_messages_invitedUsers.missing_invitees.addAll(tL_messages_invitedUsers2.missing_invitees);
                }
                int i3 = iArr[0] + 1;
                iArr[0] = i3;
                if (i3 >= i2) {
                    if (!tL_messages_invitedUsers.missing_invitees.isEmpty()) {
                        bm.g3(new lz6((Object) pk7Var2, (Object) chat, (Object) tL_messages_invitedUsers, (byte) 2));
                    }
                    if (w38Var != null) {
                        w38Var.run();
                        break;
                    }
                }
                break;
            default:
                int i4 = this.c;
                String str = (String) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                h95 h95Var = (h95) this.e;
                TLRPC.User user2 = (TLRPC.User) this.f;
                String str2 = (String) this.g;
                if (!((Boolean) obj).booleanValue()) {
                    if (!zArr2[0] && h95Var.m) {
                        fpc.h(i4, str, user2.id);
                        epc.j(epc.k(), "WALLET_SEND_UNCERTAIN");
                        break;
                    } else {
                        fpc.a(i4, str);
                        o40.w(wi6.a0(null, null, 2131750458, str2), epc.k(), R.raw.error, 36);
                        break;
                    }
                } else {
                    fpc.g().edit().putBoolean(fpc.d(i4, str).concat("_accepted"), true).apply();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ug7(pk7 pk7Var, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers, int[] iArr, int i, TLRPC.Chat chat, w38 w38Var) {
        this.b = pk7Var;
        this.d = tL_messages_invitedUsers;
        this.e = iArr;
        this.c = i;
        this.f = chat;
        this.g = w38Var;
    }

    public /* synthetic */ ug7(pk7 pk7Var, boolean[] zArr, TL_bots.BotInfo[] botInfoArr, TLRPC.User user, int i, tg7 tg7Var) {
        this.b = pk7Var;
        this.d = zArr;
        this.e = botInfoArr;
        this.f = user;
        this.c = i;
        this.g = tg7Var;
    }
}
