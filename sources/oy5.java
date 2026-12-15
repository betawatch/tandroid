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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oy5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oy5(Object obj, byte b) {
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
        kc6 kc6Var;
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
                    ((ty5) obj2).finishFragment();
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
                final nc6 nc6Var = (nc6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = nc6Var.b;
                        ArrayList arrayList = nc6Var.R;
                        ArrayList arrayList2 = nc6Var.P;
                        if (!nc6Var.V) {
                            int selectedIndex = nc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.C3(nc6Var.x);
                                Vibrator vibrator = (Vibrator) nc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                cvb cvbVar = nc6Var.n;
                                if (cvbVar != null && cvbVar.e.h) {
                                    try {
                                        j = Long.parseLong(nc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                    }
                                    z = nc6Var.a;
                                    if (z) {
                                        de deVar = nc6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        nc6Var.V = true;
                                        de deVar2 = new de(3, null, nc6Var.getParentActivity());
                                        nc6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = nc6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = nc6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = nc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = nc6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        kc6 kc6Var2 = nc6Var.f;
                                        boolean z7 = kc6Var2 != null && kc6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = nc6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = nc6Var.getConnectionsManager().isTestBackend() ? sv7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        nc6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: ec6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final nc6 nc6Var2 = nc6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        bm.f3(new Runnable() { // from class: fc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                nc6 nc6Var3 = nc6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        nc6Var3.V = false;
                                                                        de deVar3 = nc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            mc6 mc6Var = nc6Var3.T;
                                                                            if (mc6Var != null) {
                                                                                mc6Var.c(tLObject2);
                                                                            }
                                                                            nc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        nc6Var3.V = false;
                                                                        de deVar4 = nc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                nc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            mc6 mc6Var2 = nc6Var3.T;
                                                                            if (mc6Var2 != null) {
                                                                                mc6Var2.b(nc6Var3.e, tLObject2);
                                                                            }
                                                                            nc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        bm.f3(new Runnable() { // from class: fc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                nc6 nc6Var3 = nc6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        nc6Var3.V = false;
                                                                        de deVar3 = nc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            mc6 mc6Var = nc6Var3.T;
                                                                            if (mc6Var != null) {
                                                                                mc6Var.c(tLObject2);
                                                                            }
                                                                            nc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        nc6Var3.V = false;
                                                                        de deVar4 = nc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                nc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            mc6 mc6Var2 = nc6Var3.T;
                                                                            if (mc6Var2 != null) {
                                                                                mc6Var2.b(nc6Var3.e, tLObject2);
                                                                            }
                                                                            nc6Var3.finishFragment();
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
                                        de deVar3 = nc6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = nc6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = nc6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = nc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = nc6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = nc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = nc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = nc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            kc6Var = nc6Var.f;
                                            if (z4 != (kc6Var == null && kc6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = kc6Var != null && kc6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = nc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(nc6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                nc6Var.V = true;
                                                de deVar4 = new de(3, null, nc6Var.getParentActivity());
                                                nc6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = nc6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: ec6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final nc6 nc6Var2 = nc6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                bm.f3(new Runnable() { // from class: fc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        nc6 nc6Var3 = nc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                nc6Var3.V = false;
                                                                                de deVar32 = nc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    mc6 mc6Var = nc6Var3.T;
                                                                                    if (mc6Var != null) {
                                                                                        mc6Var.c(tLObject2);
                                                                                    }
                                                                                    nc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                nc6Var3.V = false;
                                                                                de deVar42 = nc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        nc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    mc6 mc6Var2 = nc6Var3.T;
                                                                                    if (mc6Var2 != null) {
                                                                                        mc6Var2.b(nc6Var3.e, tLObject2);
                                                                                    }
                                                                                    nc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                bm.f3(new Runnable() { // from class: fc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        nc6 nc6Var3 = nc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                nc6Var3.V = false;
                                                                                de deVar32 = nc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    mc6 mc6Var = nc6Var3.T;
                                                                                    if (mc6Var != null) {
                                                                                        mc6Var.c(tLObject2);
                                                                                    }
                                                                                    nc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                nc6Var3.V = false;
                                                                                de deVar42 = nc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(nc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        nc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    mc6 mc6Var2 = nc6Var3.T;
                                                                                    if (mc6Var2 != null) {
                                                                                        mc6Var2.b(nc6Var3.e, tLObject2);
                                                                                    }
                                                                                    nc6Var3.finishFragment();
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
                                                nc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = nc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            kc6Var = nc6Var.f;
                                            if (z4 != (kc6Var == null && kc6Var.e.h)) {
                                            }
                                            obj = nc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(nc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = nc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    nc6Var.finishFragment();
                    bm.w1(nc6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((hf6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                nj6 nj6Var = (nj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        nj6Var.c0();
                        break;
                    }
                } else if (nj6Var.onBackPressed(true)) {
                    nj6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                lo6 lo6Var = (lo6) obj2;
                if (i != 1) {
                    if (i == -1 && lo6Var.onBackPressed(true)) {
                        lo6Var.finishFragment();
                        break;
                    }
                } else {
                    lo6Var.E1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((po6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((wq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                xs6 xs6Var = (xs6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        ws6 ws6Var = xs6Var.S;
                        ws6Var.r1(ws6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!xs6Var.S.F(true)) {
                    xs6Var.finishFragment();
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
                md7 md7Var = (md7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", md7Var.b);
                        md7Var.presentFragment(new tbb(bundle));
                        break;
                    }
                } else {
                    md7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                nt7 nt7Var = (nt7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        nt7Var.presentFragment(new mu7(new yl4((Object) nt7Var, (byte) 20)));
                        break;
                    }
                } else {
                    nt7Var.P1(!nt7Var.U, false);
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
                j28 j28Var = (j28) obj2;
                if (i != -1) {
                    if (i == 1) {
                        j28Var.j0();
                        break;
                    }
                } else if (j28Var.onBackPressed(true)) {
                    j28Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((l28) obj2).finishFragment();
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
                ng8 ng8Var = (ng8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ng8Var.a0(null);
                            break;
                        }
                    } else if (ng8Var.Y != null) {
                        ng8Var.finishFragment(false);
                        ng8Var.Y.N();
                        break;
                    }
                } else {
                    ng8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                xg8 xg8Var = (xg8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (xg8Var.c != null && !xg8Var.f) {
                            wg8 wg8Var = xg8Var.d;
                            float f = wg8Var.f - wg8Var.y;
                            float f2 = wg8Var.w;
                            float f3 = f / f2;
                            float f4 = (wg8Var.h - wg8Var.E) / wg8Var.x;
                            float f5 = wg8Var.d / f2;
                            float f6 = wg8Var.e / f2;
                            xg8 xg8Var2 = wg8Var.I;
                            int width = (int) (f3 * xg8Var2.a.getWidth());
                            int height = (int) (f4 * xg8Var2.a.getHeight());
                            int width2 = (int) (f5 * xg8Var2.a.getWidth());
                            int width3 = (int) (f6 * xg8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > xg8Var2.a.getWidth()) {
                                width2 = xg8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > xg8Var2.a.getHeight()) {
                                width3 = xg8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(xg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                cg4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(xg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    cg4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == xg8Var.a) {
                                xg8Var.e = true;
                            }
                            xg8Var.c.r(false, bitmap, null);
                            xg8Var.f = true;
                        }
                        xg8Var.finishFragment();
                        break;
                    }
                } else {
                    xg8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                ai8 ai8Var = (ai8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            yh8 yh8Var = ai8Var.t0;
                            if (yh8Var != null) {
                                yh8Var.j();
                            }
                            ai8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = ai8Var.Z;
                        ai8Var.Z = !z10;
                        eg9 eg9Var = ai8Var.L;
                        if (z10) {
                            eg9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            eg9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        ai8Var.L.H0();
                        ai8Var.N.g1(0, 0);
                        ai8Var.M.f();
                        break;
                    }
                } else {
                    ai8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ii8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((fm8) obj2).r) != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((qr8) obj2).dismiss();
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
                ds8 ds8Var = (ds8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        ds8Var.e0();
                        break;
                    }
                } else if (ds8Var.onBackPressed(true)) {
                    ds8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((st8) obj2).dismiss();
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
