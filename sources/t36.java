// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t36 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t36(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0565  */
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
        qh6 qh6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        final byte b = 0;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((y36) this.b).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((LanguageSelectActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 2:
                final th6 th6Var = (th6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = th6Var.b;
                        ArrayList arrayList = th6Var.U;
                        ArrayList arrayList2 = th6Var.S;
                        if (!th6Var.Y) {
                            int selectedIndex = th6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                cm.C3(th6Var.x);
                                Vibrator vibrator = (Vibrator) th6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                f3c f3cVar = th6Var.n;
                                if (f3cVar != null && f3cVar.e.h) {
                                    try {
                                        j = Long.parseLong(th6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                    z = th6Var.a;
                                    if (z) {
                                        ee eeVar = th6Var.X;
                                        if (eeVar != null) {
                                            eeVar.dismiss();
                                        }
                                        th6Var.Y = true;
                                        ee eeVar2 = new ee(3, null, th6Var.getParentActivity());
                                        th6Var.X = eeVar2;
                                        eeVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = th6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = th6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = th6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = th6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        qh6 qh6Var2 = th6Var.f;
                                        boolean z7 = qh6Var2 != null && qh6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj2 = th6Var.O.getText().toString();
                                        tL_messages_exportChatInvite.title = obj2;
                                        if (!TextUtils.isEmpty(obj2)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = th6Var.getConnectionsManager().isTestBackend() ? v18.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        th6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: kh6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b2 = b;
                                                final th6 th6Var2 = th6Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        cm.f3(new Runnable() { // from class: lh6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                th6 th6Var3 = th6Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        th6Var3.Y = false;
                                                                        ee eeVar3 = th6Var3.X;
                                                                        if (eeVar3 != null) {
                                                                            eeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ek.r0(th6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            sh6 sh6Var = th6Var3.W;
                                                                            if (sh6Var != null) {
                                                                                sh6Var.c(tLObject2);
                                                                            }
                                                                            th6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        th6Var3.Y = false;
                                                                        ee eeVar4 = th6Var3.X;
                                                                        if (eeVar4 != null) {
                                                                            eeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ek.r0(th6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                th6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            sh6 sh6Var2 = th6Var3.W;
                                                                            if (sh6Var2 != null) {
                                                                                sh6Var2.b(th6Var3.e, tLObject2);
                                                                            }
                                                                            th6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        cm.f3(new Runnable() { // from class: lh6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                th6 th6Var3 = th6Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        th6Var3.Y = false;
                                                                        ee eeVar3 = th6Var3.X;
                                                                        if (eeVar3 != null) {
                                                                            eeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ek.r0(th6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            sh6 sh6Var = th6Var3.W;
                                                                            if (sh6Var != null) {
                                                                                sh6Var.c(tLObject2);
                                                                            }
                                                                            th6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        th6Var3.Y = false;
                                                                        ee eeVar4 = th6Var3.X;
                                                                        if (eeVar4 != null) {
                                                                            eeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            ek.r0(th6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                th6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            sh6 sh6Var2 = th6Var3.W;
                                                                            if (sh6Var2 != null) {
                                                                                sh6Var2.b(th6Var3.e, tLObject2);
                                                                            }
                                                                            th6Var3.finishFragment();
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
                                        ee eeVar3 = th6Var.X;
                                        if (eeVar3 != null) {
                                            eeVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = th6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = th6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = th6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = th6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = th6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = th6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = th6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            qh6Var = th6Var.f;
                                            if (z4 != (qh6Var == null && qh6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = qh6Var != null && qh6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = th6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(th6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                th6Var.Y = true;
                                                ee eeVar4 = new ee(3, null, th6Var.getParentActivity());
                                                th6Var.X = eeVar4;
                                                eeVar4.r(500L);
                                                ConnectionsManager connectionsManager = th6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: kh6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b2 = z9;
                                                        final th6 th6Var2 = th6Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                cm.f3(new Runnable() { // from class: lh6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        th6 th6Var3 = th6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                th6Var3.Y = false;
                                                                                ee eeVar32 = th6Var3.X;
                                                                                if (eeVar32 != null) {
                                                                                    eeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ek.r0(th6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    sh6 sh6Var = th6Var3.W;
                                                                                    if (sh6Var != null) {
                                                                                        sh6Var.c(tLObject2);
                                                                                    }
                                                                                    th6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                th6Var3.Y = false;
                                                                                ee eeVar42 = th6Var3.X;
                                                                                if (eeVar42 != null) {
                                                                                    eeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ek.r0(th6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        th6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    sh6 sh6Var2 = th6Var3.W;
                                                                                    if (sh6Var2 != null) {
                                                                                        sh6Var2.b(th6Var3.e, tLObject2);
                                                                                    }
                                                                                    th6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                cm.f3(new Runnable() { // from class: lh6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        th6 th6Var3 = th6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                th6Var3.Y = false;
                                                                                ee eeVar32 = th6Var3.X;
                                                                                if (eeVar32 != null) {
                                                                                    eeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ek.r0(th6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    sh6 sh6Var = th6Var3.W;
                                                                                    if (sh6Var != null) {
                                                                                        sh6Var.c(tLObject2);
                                                                                    }
                                                                                    th6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                th6Var3.Y = false;
                                                                                ee eeVar42 = th6Var3.X;
                                                                                if (eeVar42 != null) {
                                                                                    eeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    ek.r0(th6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        th6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    sh6 sh6Var2 = th6Var3.W;
                                                                                    if (sh6Var2 != null) {
                                                                                        sh6Var2.b(th6Var3.e, tLObject2);
                                                                                    }
                                                                                    th6Var3.finishFragment();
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
                                                th6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = th6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            qh6Var = th6Var.f;
                                            if (z4 != (qh6Var == null && qh6Var.e.h)) {
                                            }
                                            obj = th6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(th6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = th6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    th6Var.finishFragment();
                    cm.w1(th6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((nk6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                uo6 uo6Var = (uo6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        uo6Var.i0();
                        break;
                    }
                } else if (uo6Var.onBackPressed(true)) {
                    uo6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                ut6 ut6Var = (ut6) this.b;
                if (i != 1) {
                    if (i == -1 && ut6Var.onBackPressed(true)) {
                        ut6Var.finishFragment();
                        break;
                    }
                } else {
                    ut6Var.L1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((xt6) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((fw6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                uy6 uy6Var = (uy6) this.b;
                if (i != -1) {
                    if (i == 10) {
                        ty6 ty6Var = uy6Var.V;
                        ty6Var.s1(ty6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!uy6Var.V.E(true)) {
                    uy6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((nw0) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                ej7 ej7Var = (ej7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", ej7Var.b);
                        ej7Var.presentFragment(new njb(bundle));
                        break;
                    }
                } else {
                    ej7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                pz7 pz7Var = (pz7) this.b;
                if (i != 1) {
                    if (i == -1) {
                        pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                        break;
                    }
                } else {
                    pz7Var.W1(!pz7Var.X, false);
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 14:
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 2) {
                                if (i >= 10) {
                                    Object[][] objArr = v58.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((v58) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((v58) this.b).h0();
                                break;
                            }
                        } else {
                            v58 v58Var = (v58) this.b;
                            if (v58Var.c != null) {
                                v58Var.e = "preview benchmark...";
                                Utilities.e.b(new ytc((byte) 29, v58Var, v58Var.d));
                                break;
                            }
                        }
                    } else {
                        v58 v58Var2 = (v58) this.b;
                        v58Var2.d = !v58Var2.d;
                        v58Var2.g0();
                        break;
                    }
                } else {
                    ((v58) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                w88 w88Var = (w88) this.b;
                if (i != -1) {
                    if (i == 1) {
                        w88Var.p0();
                        break;
                    }
                } else if (w88Var.onBackPressed(true)) {
                    w88Var.finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((y88) this.b).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((PasscodeActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((PasskeysActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 19:
                fn8 fn8Var = (fn8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            fn8Var.g0(null);
                            break;
                        }
                    } else if (fn8Var.b0 != null) {
                        fn8Var.finishFragment(false);
                        fn8Var.b0.O();
                        break;
                    }
                } else {
                    fn8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                pn8 pn8Var = (pn8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (pn8Var.c != null && !pn8Var.f) {
                            on8 on8Var = pn8Var.d;
                            float f = on8Var.f - on8Var.y;
                            float f2 = on8Var.w;
                            float f3 = f / f2;
                            float f4 = (on8Var.h - on8Var.H) / on8Var.x;
                            float f5 = on8Var.d / f2;
                            float f6 = on8Var.e / f2;
                            pn8 pn8Var2 = on8Var.L;
                            int width = (int) (f3 * pn8Var2.a.getWidth());
                            int height = (int) (f4 * pn8Var2.a.getHeight());
                            int width2 = (int) (f5 * pn8Var2.a.getWidth());
                            int width3 = (int) (f6 * pn8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > pn8Var2.a.getWidth()) {
                                width2 = pn8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > pn8Var2.a.getHeight()) {
                                width3 = pn8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(pn8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                pj4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(pn8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    pj4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == pn8Var.a) {
                                pn8Var.e = true;
                            }
                            pn8Var.c.r(false, bitmap, null);
                            pn8Var.f = true;
                        }
                        pn8Var.finishFragment();
                        break;
                    }
                } else {
                    pn8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                so8 so8Var = (so8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            qo8 qo8Var = so8Var.w0;
                            if (qo8Var != null) {
                                qo8Var.J();
                            }
                            so8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = so8Var.c0;
                        so8Var.c0 = !z10;
                        bn9 bn9Var = so8Var.O;
                        if (z10) {
                            bn9Var.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(50.0f));
                        } else {
                            bn9Var.setPadding(0, 0, 0, cm.M(48.0f));
                        }
                        so8Var.O.I0();
                        so8Var.Q.g1(0, 0);
                        so8Var.P.f();
                        break;
                    }
                } else {
                    so8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((ap8) this.b).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1 && (runnable = ((ws8) this.b).r) != null) {
                    cm.f3(runnable);
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((jy8) this.b).dismiss();
                    break;
                }
                break;
            case 25:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i8 = PopupNotificationActivity.f0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i9 = PopupNotificationActivity.f0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 26:
                wy8 wy8Var = (wy8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        wy8Var.k0();
                        break;
                    }
                } else if (wy8Var.onBackPressed(true)) {
                    wy8Var.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((m09) this.b).dismiss();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((PremiumPreviewFragment) this.b).finishFragment();
                    break;
                }
                break;
            default:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
        }
    }
}
