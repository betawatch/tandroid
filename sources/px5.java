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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class px5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ px5(Object obj, byte b) {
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
        lb6 lb6Var;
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
                    ((ux5) obj2).finishFragment();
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
                final ob6 ob6Var = (ob6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = ob6Var.b;
                        ArrayList arrayList = ob6Var.R;
                        ArrayList arrayList2 = ob6Var.P;
                        if (!ob6Var.V) {
                            int selectedIndex = ob6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                am.C3(ob6Var.x);
                                Vibrator vibrator = (Vibrator) ob6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                ftb ftbVar = ob6Var.n;
                                if (ftbVar != null && ftbVar.e.h) {
                                    try {
                                        j = Long.parseLong(ob6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                    }
                                    z = ob6Var.a;
                                    if (z) {
                                        ce ceVar = ob6Var.U;
                                        if (ceVar != null) {
                                            ceVar.dismiss();
                                        }
                                        ob6Var.V = true;
                                        ce ceVar2 = new ce(3, null, ob6Var.getParentActivity());
                                        ob6Var.U = ceVar2;
                                        ceVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = ob6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = ob6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = ob6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = ob6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        lb6 lb6Var2 = ob6Var.f;
                                        boolean z7 = lb6Var2 != null && lb6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = ob6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = ob6Var.getConnectionsManager().isTestBackend() ? ru7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        ob6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: fb6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final ob6 ob6Var2 = ob6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        am.f3(new Runnable() { // from class: gb6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ob6 ob6Var3 = ob6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        ob6Var3.V = false;
                                                                        ce ceVar3 = ob6Var3.U;
                                                                        if (ceVar3 != null) {
                                                                            ceVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            nb6 nb6Var = ob6Var3.T;
                                                                            if (nb6Var != null) {
                                                                                nb6Var.c(tLObject2);
                                                                            }
                                                                            ob6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ob6Var3.V = false;
                                                                        ce ceVar4 = ob6Var3.U;
                                                                        if (ceVar4 != null) {
                                                                            ceVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ob6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            nb6 nb6Var2 = ob6Var3.T;
                                                                            if (nb6Var2 != null) {
                                                                                nb6Var2.b(ob6Var3.e, tLObject2);
                                                                            }
                                                                            ob6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        am.f3(new Runnable() { // from class: gb6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ob6 ob6Var3 = ob6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        ob6Var3.V = false;
                                                                        ce ceVar3 = ob6Var3.U;
                                                                        if (ceVar3 != null) {
                                                                            ceVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            nb6 nb6Var = ob6Var3.T;
                                                                            if (nb6Var != null) {
                                                                                nb6Var.c(tLObject2);
                                                                            }
                                                                            ob6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ob6Var3.V = false;
                                                                        ce ceVar4 = ob6Var3.U;
                                                                        if (ceVar4 != null) {
                                                                            ceVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ob6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            nb6 nb6Var2 = ob6Var3.T;
                                                                            if (nb6Var2 != null) {
                                                                                nb6Var2.b(ob6Var3.e, tLObject2);
                                                                            }
                                                                            ob6Var3.finishFragment();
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
                                        ce ceVar3 = ob6Var.U;
                                        if (ceVar3 != null) {
                                            ceVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = ob6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = ob6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = ob6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = ob6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = ob6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = ob6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = ob6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            lb6Var = ob6Var.f;
                                            if (z4 != (lb6Var == null && lb6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = lb6Var != null && lb6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = ob6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ob6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                ob6Var.V = true;
                                                ce ceVar4 = new ce(3, null, ob6Var.getParentActivity());
                                                ob6Var.U = ceVar4;
                                                ceVar4.r(500L);
                                                ConnectionsManager connectionsManager = ob6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: fb6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final ob6 ob6Var2 = ob6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                am.f3(new Runnable() { // from class: gb6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ob6 ob6Var3 = ob6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ob6Var3.V = false;
                                                                                ce ceVar32 = ob6Var3.U;
                                                                                if (ceVar32 != null) {
                                                                                    ceVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    nb6 nb6Var = ob6Var3.T;
                                                                                    if (nb6Var != null) {
                                                                                        nb6Var.c(tLObject2);
                                                                                    }
                                                                                    ob6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ob6Var3.V = false;
                                                                                ce ceVar42 = ob6Var3.U;
                                                                                if (ceVar42 != null) {
                                                                                    ceVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ob6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    nb6 nb6Var2 = ob6Var3.T;
                                                                                    if (nb6Var2 != null) {
                                                                                        nb6Var2.b(ob6Var3.e, tLObject2);
                                                                                    }
                                                                                    ob6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                am.f3(new Runnable() { // from class: gb6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ob6 ob6Var3 = ob6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ob6Var3.V = false;
                                                                                ce ceVar32 = ob6Var3.U;
                                                                                if (ceVar32 != null) {
                                                                                    ceVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    nb6 nb6Var = ob6Var3.T;
                                                                                    if (nb6Var != null) {
                                                                                        nb6Var.c(tLObject2);
                                                                                    }
                                                                                    ob6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ob6Var3.V = false;
                                                                                ce ceVar42 = ob6Var3.U;
                                                                                if (ceVar42 != null) {
                                                                                    ceVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ck.r0(ob6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ob6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    nb6 nb6Var2 = ob6Var3.T;
                                                                                    if (nb6Var2 != null) {
                                                                                        nb6Var2.b(ob6Var3.e, tLObject2);
                                                                                    }
                                                                                    ob6Var3.finishFragment();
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
                                                ob6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = ob6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            lb6Var = ob6Var.f;
                                            if (z4 != (lb6Var == null && lb6Var.e.h)) {
                                            }
                                            obj = ob6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ob6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = ob6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    ob6Var.finishFragment();
                    am.w1(ob6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ie6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                oi6 oi6Var = (oi6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        oi6Var.c0();
                        break;
                    }
                } else if (oi6Var.onBackPressed(true)) {
                    oi6Var.finishFragment();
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
                    nn6Var.E1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((qn6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((zp6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                zr6 zr6Var = (zr6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        yr6 yr6Var = zr6Var.S;
                        yr6Var.r1(yr6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!zr6Var.S.F(true)) {
                    zr6Var.finishFragment();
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
                nc7 nc7Var = (nc7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", nc7Var.b);
                        nc7Var.presentFragment(new cab(bundle));
                        break;
                    }
                } else {
                    nc7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                ms7 ms7Var = (ms7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        ms7Var.presentFragment(new lt7(new fj4((Object) ms7Var, (byte) 21)));
                        break;
                    }
                } else {
                    ms7Var.Q1(!ms7Var.U, false);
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
                c18 c18Var = (c18) obj2;
                if (i != -1) {
                    if (i == 1) {
                        c18Var.j0();
                        break;
                    }
                } else if (c18Var.onBackPressed(true)) {
                    c18Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((e18) obj2).finishFragment();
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
                hf8 hf8Var = (hf8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            hf8Var.a0(null);
                            break;
                        }
                    } else if (hf8Var.Y != null) {
                        hf8Var.finishFragment(false);
                        hf8Var.Y.F();
                        break;
                    }
                } else {
                    hf8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                rf8 rf8Var = (rf8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (rf8Var.c != null && !rf8Var.f) {
                            qf8 qf8Var = rf8Var.d;
                            float f = qf8Var.f - qf8Var.y;
                            float f2 = qf8Var.w;
                            float f3 = f / f2;
                            float f4 = (qf8Var.h - qf8Var.E) / qf8Var.x;
                            float f5 = qf8Var.d / f2;
                            float f6 = qf8Var.e / f2;
                            rf8 rf8Var2 = qf8Var.I;
                            int width = (int) (f3 * rf8Var2.a.getWidth());
                            int height = (int) (f4 * rf8Var2.a.getHeight());
                            int width2 = (int) (f5 * rf8Var2.a.getWidth());
                            int width3 = (int) (f6 * rf8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > rf8Var2.a.getWidth()) {
                                width2 = rf8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > rf8Var2.a.getHeight()) {
                                width3 = rf8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(rf8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                lf4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(rf8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    lf4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == rf8Var.a) {
                                rf8Var.e = true;
                            }
                            rf8Var.c.r(false, bitmap, null);
                            rf8Var.f = true;
                        }
                        rf8Var.finishFragment();
                        break;
                    }
                } else {
                    rf8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                vg8 vg8Var = (vg8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            tg8 tg8Var = vg8Var.t0;
                            if (tg8Var != null) {
                                tg8Var.p();
                            }
                            vg8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = vg8Var.Z;
                        vg8Var.Z = !z10;
                        ye9 ye9Var = vg8Var.L;
                        if (z10) {
                            ye9Var.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(50.0f));
                        } else {
                            ye9Var.setPadding(0, 0, 0, am.M(48.0f));
                        }
                        vg8Var.L.G0();
                        vg8Var.N.g1(0, 0);
                        vg8Var.M.f();
                        break;
                    }
                } else {
                    vg8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((dh8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((bl8) obj2).r) != null) {
                    am.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((mq8) obj2).dismiss();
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
                zq8 zq8Var = (zq8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        zq8Var.e0();
                        break;
                    }
                } else if (zq8Var.onBackPressed(true)) {
                    zq8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((os8) obj2).dismiss();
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
