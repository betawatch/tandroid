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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ny5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ny5(Object obj, byte b) {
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
        jc6 jc6Var;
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
                    ((sy5) obj2).finishFragment();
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
                final mc6 mc6Var = (mc6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = mc6Var.b;
                        ArrayList arrayList = mc6Var.R;
                        ArrayList arrayList2 = mc6Var.P;
                        if (!mc6Var.V) {
                            int selectedIndex = mc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.C3(mc6Var.x);
                                Vibrator vibrator = (Vibrator) mc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                avb avbVar = mc6Var.n;
                                if (avbVar != null && avbVar.e.h) {
                                    try {
                                        j = Long.parseLong(mc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        bg4.g(e, true);
                                    }
                                    z = mc6Var.a;
                                    if (z) {
                                        de deVar = mc6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        mc6Var.V = true;
                                        de deVar2 = new de(3, null, mc6Var.getParentActivity());
                                        mc6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = mc6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = mc6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = mc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = mc6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        jc6 jc6Var2 = mc6Var.f;
                                        boolean z7 = jc6Var2 != null && jc6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = mc6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = mc6Var.getConnectionsManager().isTestBackend() ? rv7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        mc6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: dc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final mc6 mc6Var2 = mc6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        bm.f3(new Runnable() { // from class: ec6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                mc6 mc6Var3 = mc6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        mc6Var3.V = false;
                                                                        de deVar3 = mc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            lc6 lc6Var = mc6Var3.T;
                                                                            if (lc6Var != null) {
                                                                                lc6Var.c(tLObject2);
                                                                            }
                                                                            mc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        mc6Var3.V = false;
                                                                        de deVar4 = mc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                mc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            lc6 lc6Var2 = mc6Var3.T;
                                                                            if (lc6Var2 != null) {
                                                                                lc6Var2.b(mc6Var3.e, tLObject2);
                                                                            }
                                                                            mc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        bm.f3(new Runnable() { // from class: ec6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                mc6 mc6Var3 = mc6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        mc6Var3.V = false;
                                                                        de deVar3 = mc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            lc6 lc6Var = mc6Var3.T;
                                                                            if (lc6Var != null) {
                                                                                lc6Var.c(tLObject2);
                                                                            }
                                                                            mc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        mc6Var3.V = false;
                                                                        de deVar4 = mc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                mc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            lc6 lc6Var2 = mc6Var3.T;
                                                                            if (lc6Var2 != null) {
                                                                                lc6Var2.b(mc6Var3.e, tLObject2);
                                                                            }
                                                                            mc6Var3.finishFragment();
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
                                        de deVar3 = mc6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = mc6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = mc6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = mc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = mc6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = mc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = mc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = mc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            jc6Var = mc6Var.f;
                                            if (z4 != (jc6Var == null && jc6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = jc6Var != null && jc6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = mc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(mc6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                mc6Var.V = true;
                                                de deVar4 = new de(3, null, mc6Var.getParentActivity());
                                                mc6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = mc6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: dc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final mc6 mc6Var2 = mc6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                bm.f3(new Runnable() { // from class: ec6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        mc6 mc6Var3 = mc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                mc6Var3.V = false;
                                                                                de deVar32 = mc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    lc6 lc6Var = mc6Var3.T;
                                                                                    if (lc6Var != null) {
                                                                                        lc6Var.c(tLObject2);
                                                                                    }
                                                                                    mc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                mc6Var3.V = false;
                                                                                de deVar42 = mc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        mc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    lc6 lc6Var2 = mc6Var3.T;
                                                                                    if (lc6Var2 != null) {
                                                                                        lc6Var2.b(mc6Var3.e, tLObject2);
                                                                                    }
                                                                                    mc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                bm.f3(new Runnable() { // from class: ec6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        mc6 mc6Var3 = mc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                mc6Var3.V = false;
                                                                                de deVar32 = mc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    lc6 lc6Var = mc6Var3.T;
                                                                                    if (lc6Var != null) {
                                                                                        lc6Var.c(tLObject2);
                                                                                    }
                                                                                    mc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                mc6Var3.V = false;
                                                                                de deVar42 = mc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(mc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        mc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    lc6 lc6Var2 = mc6Var3.T;
                                                                                    if (lc6Var2 != null) {
                                                                                        lc6Var2.b(mc6Var3.e, tLObject2);
                                                                                    }
                                                                                    mc6Var3.finishFragment();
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
                                                mc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = mc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            jc6Var = mc6Var.f;
                                            if (z4 != (jc6Var == null && jc6Var.e.h)) {
                                            }
                                            obj = mc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(mc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = mc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    mc6Var.finishFragment();
                    bm.w1(mc6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((gf6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                mj6 mj6Var = (mj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        mj6Var.c0();
                        break;
                    }
                } else if (mj6Var.onBackPressed(true)) {
                    mj6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                ko6 ko6Var = (ko6) obj2;
                if (i != 1) {
                    if (i == -1 && ko6Var.onBackPressed(true)) {
                        ko6Var.finishFragment();
                        break;
                    }
                } else {
                    ko6Var.E1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((oo6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((vq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                ws6 ws6Var = (ws6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        vs6 vs6Var = ws6Var.S;
                        vs6Var.r1(vs6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!ws6Var.S.F(true)) {
                    ws6Var.finishFragment();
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
                ld7 ld7Var = (ld7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ld7Var.b);
                        ld7Var.presentFragment(new sbb(bundle));
                        break;
                    }
                } else {
                    ld7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                mt7 mt7Var = (mt7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        mt7Var.presentFragment(new lu7(new xl4((Object) mt7Var, (byte) 20)));
                        break;
                    }
                } else {
                    mt7Var.P1(!mt7Var.U, false);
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
                i28 i28Var = (i28) obj2;
                if (i != -1) {
                    if (i == 1) {
                        i28Var.j0();
                        break;
                    }
                } else if (i28Var.onBackPressed(true)) {
                    i28Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((k28) obj2).finishFragment();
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
                mg8 mg8Var = (mg8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            mg8Var.a0(null);
                            break;
                        }
                    } else if (mg8Var.Y != null) {
                        mg8Var.finishFragment(false);
                        mg8Var.Y.N();
                        break;
                    }
                } else {
                    mg8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                wg8 wg8Var = (wg8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (wg8Var.c != null && !wg8Var.f) {
                            vg8 vg8Var = wg8Var.d;
                            float f = vg8Var.f - vg8Var.y;
                            float f2 = vg8Var.w;
                            float f3 = f / f2;
                            float f4 = (vg8Var.h - vg8Var.E) / vg8Var.x;
                            float f5 = vg8Var.d / f2;
                            float f6 = vg8Var.e / f2;
                            wg8 wg8Var2 = vg8Var.I;
                            int width = (int) (f3 * wg8Var2.a.getWidth());
                            int height = (int) (f4 * wg8Var2.a.getHeight());
                            int width2 = (int) (f5 * wg8Var2.a.getWidth());
                            int width3 = (int) (f6 * wg8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > wg8Var2.a.getWidth()) {
                                width2 = wg8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > wg8Var2.a.getHeight()) {
                                width3 = wg8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(wg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                bg4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(wg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    bg4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == wg8Var.a) {
                                wg8Var.e = true;
                            }
                            wg8Var.c.r(false, bitmap, null);
                            wg8Var.f = true;
                        }
                        wg8Var.finishFragment();
                        break;
                    }
                } else {
                    wg8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                zh8 zh8Var = (zh8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            xh8 xh8Var = zh8Var.t0;
                            if (xh8Var != null) {
                                xh8Var.j();
                            }
                            zh8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = zh8Var.Z;
                        zh8Var.Z = !z10;
                        dg9 dg9Var = zh8Var.L;
                        if (z10) {
                            dg9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            dg9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        zh8Var.L.H0();
                        zh8Var.N.g1(0, 0);
                        zh8Var.M.f();
                        break;
                    }
                } else {
                    zh8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((hi8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((em8) obj2).r) != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((pr8) obj2).dismiss();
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
                cs8 cs8Var = (cs8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        cs8Var.e0();
                        break;
                    }
                } else if (cs8Var.onBackPressed(true)) {
                    cs8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((rt8) obj2).dismiss();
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
                        privacyControlActivity.K0();
                        break;
                    }
                } else if (privacyControlActivity.A0(true)) {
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
