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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qy5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qy5(Object obj, byte b) {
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
        mc6 mc6Var;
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
                    ((vy5) obj2).finishFragment();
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
                final pc6 pc6Var = (pc6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = pc6Var.b;
                        ArrayList arrayList = pc6Var.R;
                        ArrayList arrayList2 = pc6Var.P;
                        if (!pc6Var.V) {
                            int selectedIndex = pc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.C3(pc6Var.x);
                                Vibrator vibrator = (Vibrator) pc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                evb evbVar = pc6Var.n;
                                if (evbVar != null && evbVar.e.h) {
                                    try {
                                        j = Long.parseLong(pc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    z = pc6Var.a;
                                    if (z) {
                                        de deVar = pc6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        pc6Var.V = true;
                                        de deVar2 = new de(3, null, pc6Var.getParentActivity());
                                        pc6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = pc6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = pc6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = pc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = pc6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        mc6 mc6Var2 = pc6Var.f;
                                        boolean z7 = mc6Var2 != null && mc6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = pc6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = pc6Var.getConnectionsManager().isTestBackend() ? uv7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        pc6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: gc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final pc6 pc6Var2 = pc6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        bm.f3(new Runnable() { // from class: hc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                pc6 pc6Var3 = pc6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        pc6Var3.V = false;
                                                                        de deVar3 = pc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            oc6 oc6Var = pc6Var3.T;
                                                                            if (oc6Var != null) {
                                                                                oc6Var.c(tLObject2);
                                                                            }
                                                                            pc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        pc6Var3.V = false;
                                                                        de deVar4 = pc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                pc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            oc6 oc6Var2 = pc6Var3.T;
                                                                            if (oc6Var2 != null) {
                                                                                oc6Var2.b(pc6Var3.e, tLObject2);
                                                                            }
                                                                            pc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        bm.f3(new Runnable() { // from class: hc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                pc6 pc6Var3 = pc6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        pc6Var3.V = false;
                                                                        de deVar3 = pc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            oc6 oc6Var = pc6Var3.T;
                                                                            if (oc6Var != null) {
                                                                                oc6Var.c(tLObject2);
                                                                            }
                                                                            pc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        pc6Var3.V = false;
                                                                        de deVar4 = pc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                pc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            oc6 oc6Var2 = pc6Var3.T;
                                                                            if (oc6Var2 != null) {
                                                                                oc6Var2.b(pc6Var3.e, tLObject2);
                                                                            }
                                                                            pc6Var3.finishFragment();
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
                                        de deVar3 = pc6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = pc6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = pc6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = pc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = pc6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = pc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = pc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = pc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            mc6Var = pc6Var.f;
                                            if (z4 != (mc6Var == null && mc6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = mc6Var != null && mc6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = pc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(pc6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                pc6Var.V = true;
                                                de deVar4 = new de(3, null, pc6Var.getParentActivity());
                                                pc6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = pc6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: gc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final pc6 pc6Var2 = pc6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                bm.f3(new Runnable() { // from class: hc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        pc6 pc6Var3 = pc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                pc6Var3.V = false;
                                                                                de deVar32 = pc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    oc6 oc6Var = pc6Var3.T;
                                                                                    if (oc6Var != null) {
                                                                                        oc6Var.c(tLObject2);
                                                                                    }
                                                                                    pc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                pc6Var3.V = false;
                                                                                de deVar42 = pc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        pc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    oc6 oc6Var2 = pc6Var3.T;
                                                                                    if (oc6Var2 != null) {
                                                                                        oc6Var2.b(pc6Var3.e, tLObject2);
                                                                                    }
                                                                                    pc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                bm.f3(new Runnable() { // from class: hc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        pc6 pc6Var3 = pc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                pc6Var3.V = false;
                                                                                de deVar32 = pc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    oc6 oc6Var = pc6Var3.T;
                                                                                    if (oc6Var != null) {
                                                                                        oc6Var.c(tLObject2);
                                                                                    }
                                                                                    pc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                pc6Var3.V = false;
                                                                                de deVar42 = pc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(pc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        pc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    oc6 oc6Var2 = pc6Var3.T;
                                                                                    if (oc6Var2 != null) {
                                                                                        oc6Var2.b(pc6Var3.e, tLObject2);
                                                                                    }
                                                                                    pc6Var3.finishFragment();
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
                                                pc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = pc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            mc6Var = pc6Var.f;
                                            if (z4 != (mc6Var == null && mc6Var.e.h)) {
                                            }
                                            obj = pc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(pc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = pc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    pc6Var.finishFragment();
                    bm.w1(pc6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((jf6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                pj6 pj6Var = (pj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        pj6Var.c0();
                        break;
                    }
                } else if (pj6Var.onBackPressed(true)) {
                    pj6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                no6 no6Var = (no6) obj2;
                if (i != 1) {
                    if (i == -1 && no6Var.onBackPressed(true)) {
                        no6Var.finishFragment();
                        break;
                    }
                } else {
                    no6Var.E1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((ro6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((yq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                zs6 zs6Var = (zs6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        ys6 ys6Var = zs6Var.S;
                        ys6Var.r1(ys6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!zs6Var.S.F(true)) {
                    zs6Var.finishFragment();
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
                od7 od7Var = (od7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", od7Var.b);
                        od7Var.presentFragment(new vbb(bundle));
                        break;
                    }
                } else {
                    od7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                pt7 pt7Var = (pt7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        pt7Var.presentFragment(new ou7(new yl4((Object) pt7Var, (byte) 20)));
                        break;
                    }
                } else {
                    pt7Var.P1(!pt7Var.U, false);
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
                m28 m28Var = (m28) obj2;
                if (i != -1) {
                    if (i == 1) {
                        m28Var.j0();
                        break;
                    }
                } else if (m28Var.onBackPressed(true)) {
                    m28Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((o28) obj2).finishFragment();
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
                pg8 pg8Var = (pg8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            pg8Var.a0(null);
                            break;
                        }
                    } else if (pg8Var.Y != null) {
                        pg8Var.finishFragment(false);
                        pg8Var.Y.N();
                        break;
                    }
                } else {
                    pg8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                zg8 zg8Var = (zg8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (zg8Var.c != null && !zg8Var.f) {
                            yg8 yg8Var = zg8Var.d;
                            float f = yg8Var.f - yg8Var.y;
                            float f2 = yg8Var.w;
                            float f3 = f / f2;
                            float f4 = (yg8Var.h - yg8Var.E) / yg8Var.x;
                            float f5 = yg8Var.d / f2;
                            float f6 = yg8Var.e / f2;
                            zg8 zg8Var2 = yg8Var.I;
                            int width = (int) (f3 * zg8Var2.a.getWidth());
                            int height = (int) (f4 * zg8Var2.a.getHeight());
                            int width2 = (int) (f5 * zg8Var2.a.getWidth());
                            int width3 = (int) (f6 * zg8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > zg8Var2.a.getWidth()) {
                                width2 = zg8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > zg8Var2.a.getHeight()) {
                                width3 = zg8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(zg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                cg4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(zg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    cg4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == zg8Var.a) {
                                zg8Var.e = true;
                            }
                            zg8Var.c.r(false, bitmap, null);
                            zg8Var.f = true;
                        }
                        zg8Var.finishFragment();
                        break;
                    }
                } else {
                    zg8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                ci8 ci8Var = (ci8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ai8 ai8Var = ci8Var.t0;
                            if (ai8Var != null) {
                                ai8Var.j();
                            }
                            ci8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = ci8Var.Z;
                        ci8Var.Z = !z10;
                        gg9 gg9Var = ci8Var.L;
                        if (z10) {
                            gg9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            gg9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        ci8Var.L.H0();
                        ci8Var.N.g1(0, 0);
                        ci8Var.M.f();
                        break;
                    }
                } else {
                    ci8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ki8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((hm8) obj2).r) != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((sr8) obj2).dismiss();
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
                fs8 fs8Var = (fs8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        fs8Var.e0();
                        break;
                    }
                } else if (fs8Var.onBackPressed(true)) {
                    fs8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ut8) obj2).dismiss();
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
