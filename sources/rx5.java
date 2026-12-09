// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rx5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rx5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04ce  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z3;
        boolean z4;
        mb6 mb6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = this.a;
        final byte b2 = 0;
        boolean z6 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((wx5) obj2).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((LanguageSelectActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 2:
                final pb6 pb6Var = (pb6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = pb6Var.b;
                        ArrayList arrayList = pb6Var.R;
                        ArrayList arrayList2 = pb6Var.P;
                        if (!pb6Var.V) {
                            int selectedIndex = pb6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.C3(pb6Var.x);
                                Vibrator vibrator = (Vibrator) pb6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                ktb ktbVar = pb6Var.n;
                                if (ktbVar != null && ktbVar.e.h) {
                                    try {
                                        j = Long.parseLong(pb6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                    }
                                    z = pb6Var.a;
                                    if (z) {
                                        de deVar = pb6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        pb6Var.V = true;
                                        de deVar2 = new de(3, null, pb6Var.getParentActivity());
                                        pb6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = pb6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = pb6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = pb6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = pb6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        mb6 mb6Var2 = pb6Var.f;
                                        boolean z7 = mb6Var2 != null && mb6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = pb6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = pb6Var.getConnectionsManager().isTestBackend() ? dv7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        pb6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: gb6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final pb6 pb6Var2 = pb6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        bm.f3(new Runnable() { // from class: hb6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                pb6 pb6Var3 = pb6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        pb6Var3.V = false;
                                                                        de deVar3 = pb6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ob6 ob6Var = pb6Var3.T;
                                                                            if (ob6Var != null) {
                                                                                ob6Var.c(tLObject2);
                                                                            }
                                                                            pb6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        pb6Var3.V = false;
                                                                        de deVar4 = pb6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                pb6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ob6 ob6Var2 = pb6Var3.T;
                                                                            if (ob6Var2 != null) {
                                                                                ob6Var2.b(pb6Var3.e, tLObject2);
                                                                            }
                                                                            pb6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        bm.f3(new Runnable() { // from class: hb6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                pb6 pb6Var3 = pb6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        pb6Var3.V = false;
                                                                        de deVar3 = pb6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ob6 ob6Var = pb6Var3.T;
                                                                            if (ob6Var != null) {
                                                                                ob6Var.c(tLObject2);
                                                                            }
                                                                            pb6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        pb6Var3.V = false;
                                                                        de deVar4 = pb6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                pb6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ob6 ob6Var2 = pb6Var3.T;
                                                                            if (ob6Var2 != null) {
                                                                                ob6Var2.b(pb6Var3.e, tLObject2);
                                                                            }
                                                                            pb6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    } else if (z) {
                                        de deVar3 = pb6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = pb6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = pb6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = pb6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = pb6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = pb6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = pb6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = pb6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            mb6Var = pb6Var.f;
                                            if (z4 != (mb6Var == null && mb6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = mb6Var != null && mb6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = pb6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(pb6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                pb6Var.V = true;
                                                de deVar4 = new de(3, null, pb6Var.getParentActivity());
                                                pb6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = pb6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: gb6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final pb6 pb6Var2 = pb6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                bm.f3(new Runnable() { // from class: hb6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        pb6 pb6Var3 = pb6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                pb6Var3.V = false;
                                                                                de deVar32 = pb6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ob6 ob6Var = pb6Var3.T;
                                                                                    if (ob6Var != null) {
                                                                                        ob6Var.c(tLObject2);
                                                                                    }
                                                                                    pb6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                pb6Var3.V = false;
                                                                                de deVar42 = pb6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        pb6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ob6 ob6Var2 = pb6Var3.T;
                                                                                    if (ob6Var2 != null) {
                                                                                        ob6Var2.b(pb6Var3.e, tLObject2);
                                                                                    }
                                                                                    pb6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                bm.f3(new Runnable() { // from class: hb6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        pb6 pb6Var3 = pb6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                pb6Var3.V = false;
                                                                                de deVar32 = pb6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ob6 ob6Var = pb6Var3.T;
                                                                                    if (ob6Var != null) {
                                                                                        ob6Var.c(tLObject2);
                                                                                    }
                                                                                    pb6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                pb6Var3.V = false;
                                                                                de deVar42 = pb6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pb6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        pb6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ob6 ob6Var2 = pb6Var3.T;
                                                                                    if (ob6Var2 != null) {
                                                                                        ob6Var2.b(pb6Var3.e, tLObject2);
                                                                                    }
                                                                                    pb6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            } else {
                                                pb6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = pb6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            mb6Var = pb6Var.f;
                                            if (z4 != (mb6Var == null && mb6Var.e.h)) {
                                            }
                                            obj = pb6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(pb6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = pb6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    pb6Var.finishFragment();
                    bm.w1(pb6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((je6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                pi6 pi6Var = (pi6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        pi6Var.b0();
                        break;
                    }
                } else if (pi6Var.onBackPressed(true)) {
                    pi6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                nn6 nn6Var = (nn6) obj2;
                if (i != 1) {
                    if (i == -1 && nn6Var.onBackPressed(true)) {
                        nn6Var.finishFragment();
                        break;
                    }
                } else {
                    nn6Var.D1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((rn6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((aq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                as6 as6Var = (as6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        zr6 zr6Var = as6Var.S;
                        zr6Var.r1(zr6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!as6Var.S.F(true)) {
                    as6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zv0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                zc7 zc7Var = (zc7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", zc7Var.b);
                        zc7Var.presentFragment(new hab(bundle));
                        break;
                    }
                } else {
                    zc7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                zs7 zs7Var = (zs7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        zs7Var.presentFragment(new xt7(new so4((Object) zs7Var, (byte) 19)));
                        break;
                    }
                } else {
                    zs7Var.O1(!zs7Var.U, false);
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 14:
                n18 n18Var = (n18) obj2;
                if (i != -1) {
                    if (i == 1) {
                        n18Var.i0();
                        break;
                    }
                } else if (n18Var.onBackPressed(true)) {
                    n18Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((p18) obj2).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((PasscodeActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((PasskeysActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 18:
                qf8 qf8Var = (qf8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            qf8Var.Z(null);
                            break;
                        }
                    } else if (qf8Var.Y != null) {
                        qf8Var.finishFragment(false);
                        qf8Var.Y.N();
                        break;
                    }
                } else {
                    qf8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                ag8 ag8Var = (ag8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (ag8Var.c != null && !ag8Var.f) {
                            zf8 zf8Var = ag8Var.d;
                            float f = zf8Var.f - zf8Var.y;
                            float f2 = zf8Var.w;
                            float f3 = f / f2;
                            float f4 = (zf8Var.h - zf8Var.E) / zf8Var.x;
                            float f5 = zf8Var.d / f2;
                            float f6 = zf8Var.e / f2;
                            ag8 ag8Var2 = zf8Var.I;
                            int width = (int) (f3 * ag8Var2.a.getWidth());
                            int height = (int) (f4 * ag8Var2.a.getHeight());
                            int width2 = (int) (f5 * ag8Var2.a.getWidth());
                            int width3 = (int) (f6 * ag8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > ag8Var2.a.getWidth()) {
                                width2 = ag8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > ag8Var2.a.getHeight()) {
                                width3 = ag8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(ag8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                mf4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(ag8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    mf4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == ag8Var.a) {
                                ag8Var.e = true;
                            }
                            ag8Var.c.r(false, bitmap, null);
                            ag8Var.f = true;
                        }
                        ag8Var.finishFragment();
                        break;
                    }
                } else {
                    ag8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                eh8 eh8Var = (eh8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ch8 ch8Var = eh8Var.t0;
                            if (ch8Var != null) {
                                ch8Var.v();
                            }
                            eh8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = eh8Var.Z;
                        eh8Var.Z = !z10;
                        hf9 hf9Var = eh8Var.L;
                        if (z10) {
                            hf9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            hf9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        eh8Var.L.G0();
                        eh8Var.N.g1(0, 0);
                        eh8Var.M.f();
                        break;
                    }
                } else {
                    eh8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((mh8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((kl8) obj2).r) != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((wq8) obj2).dismiss();
                    break;
                }
                break;
            case 24:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i8 = PopupNotificationActivity.c0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i9 = PopupNotificationActivity.c0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 25:
                jr8 jr8Var = (jr8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        jr8Var.d0();
                        break;
                    }
                } else if (jr8Var.onBackPressed(true)) {
                    jr8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ys8) obj2).dismiss();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj2).finishFragment();
                    break;
                }
                break;
            case 28:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj2;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.J0();
                        break;
                    }
                } else if (privacyControlActivity.z0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
        }
    }
}
