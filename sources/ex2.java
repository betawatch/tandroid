// default package

import android.accounts.Account;
import android.accounts.AccountManager;
import android.provider.ContactsContract;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx2 b;

    public /* synthetic */ ex2(yx2 yx2Var, byte b) {
        this.a = b;
        this.b = yx2Var;
    }

    private final void a() {
        yx2 yx2Var = this.b;
        if (yx2Var.f0.isEmpty() && !yx2Var.h) {
            yx2Var.A(0L, true);
            return;
        }
        synchronized (yx2Var.c) {
            yx2Var.b = false;
        }
    }

    private final void b() {
        yx2 yx2Var = this.b;
        synchronized (yx2Var.c) {
            yx2Var.b = false;
        }
        yx2Var.getNotificationCenter().k(xw7.N, new Object[0]);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        byte b = 0;
        switch (this.a) {
            case 0:
                yx2 yx2Var = this.b;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    for (int i = 0; i < accountsByType.length; i++) {
                        Account account = accountsByType[i];
                        int i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                TLRPC.User f = znc.h(i2).f();
                                if (f != null) {
                                    if (account.name.equals("" + f.id)) {
                                        if (i2 == yx2Var.currentAccount) {
                                            yx2Var.a = account;
                                        }
                                    }
                                }
                                i2++;
                            } else {
                                try {
                                    accountManager.removeAccount(accountsByType[i], null, null);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                if (yx2Var.getUserConfig().o()) {
                    synchronized (yx2Var.c) {
                        if (!yx2Var.b) {
                            yx2Var.b = true;
                            Utilities.d.b(new ex2(yx2Var, (byte) 5));
                        }
                    }
                    if (yx2Var.a == null) {
                        try {
                            Account account2 = new Account("" + yx2Var.getUserConfig().e(), "org.telegram.messenger");
                            yx2Var.a = account2;
                            accountManager.addAccountExplicitly(account2, "", null);
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                yx2 yx2Var2 = this.b;
                if (l21.a) {
                    zf4.b("force import contacts");
                }
                yx2Var2.F(new HashMap(), true, true, true, true, false, false);
                return;
            case 2:
                this.b.A(0L, false);
                return;
            case 3:
                yx2 yx2Var3 = this.b;
                if (yx2Var3.e()) {
                    if (l21.a) {
                        zf4.b("detected contacts change");
                    }
                    yx2Var3.F(yx2.q(yx2Var3.Z), true, false, true, false, true, false);
                    return;
                }
                return;
            case 4:
                yx2 yx2Var4 = this.b;
                yx2Var4.s = false;
                yx2Var4.n0 = 0;
                return;
            case 5:
                a();
                return;
            case 6:
                yx2 yx2Var5 = this.b;
                try {
                    if (yx2.w()) {
                        a.b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, new wx2(yx2Var5));
                        return;
                    }
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                en7 messagesStorage = this.b.getMessagesStorage();
                messagesStorage.a.b(new em7(messagesStorage, z, b));
                return;
            default:
                yx2 yx2Var6 = this.b;
                yx2Var6.n = true;
                yx2Var6.getNotificationCenter().k(25, new Object[0]);
                return;
        }
    }
}
