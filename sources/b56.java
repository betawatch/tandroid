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
import org.telegram.tlgen.TLMethod_messages_editExportedChatInvite;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b56 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b56(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x055f  */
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
        zi6 zi6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        final byte b = 0;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((g56) this.b).finishFragment();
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
                final cj6 cj6Var = (cj6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = cj6Var.b;
                        ArrayList arrayList = cj6Var.U;
                        ArrayList arrayList2 = cj6Var.S;
                        if (!cj6Var.Y) {
                            int selectedIndex = cj6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                cn.D3(cj6Var.x);
                                Vibrator vibrator = (Vibrator) cj6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                g5c g5cVar = cj6Var.n;
                                if (g5cVar != null && g5cVar.e.h) {
                                    try {
                                        j = Long.parseLong(cj6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                    z = cj6Var.a;
                                    if (z) {
                                        ef efVar = cj6Var.X;
                                        if (efVar != null) {
                                            efVar.dismiss();
                                        }
                                        cj6Var.Y = true;
                                        ef efVar2 = new ef(3, null, cj6Var.getParentActivity());
                                        cj6Var.X = efVar2;
                                        efVar2.r(500L);
                                        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                                        tLMethod_messages_exportChatInvite.peer = cj6Var.getMessagesController().m1(-j2);
                                        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = cj6Var.d.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tLMethod_messages_exportChatInvite.expire_date = cj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = cj6Var.c.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tLMethod_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        zi6 zi6Var2 = cj6Var.f;
                                        boolean z7 = zi6Var2 != null && zi6Var2.e.h;
                                        tLMethod_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj2 = cj6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj2)) {
                                            tLMethod_messages_exportChatInvite.title = obj2;
                                        }
                                        if (j > 0) {
                                            tLMethod_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tLMethod_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = cj6Var.getConnectionsManager().isTestBackend() ? j38.W4 : 2592000;
                                            tLMethod_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        cj6Var.getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new RequestDelegate() { // from class: ti6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b2 = b;
                                                final cj6 cj6Var2 = cj6Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        cn.g3(new Runnable() { // from class: ui6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                cj6 cj6Var3 = cj6Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        cj6Var3.Y = false;
                                                                        ef efVar3 = cj6Var3.X;
                                                                        if (efVar3 != null) {
                                                                            efVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(cj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            bj6 bj6Var = cj6Var3.W;
                                                                            if (bj6Var != null) {
                                                                                bj6Var.c(tLObject2);
                                                                            }
                                                                            cj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        cj6Var3.Y = false;
                                                                        ef efVar4 = cj6Var3.X;
                                                                        if (efVar4 != null) {
                                                                            efVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(cj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                cj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            bj6 bj6Var2 = cj6Var3.W;
                                                                            if (bj6Var2 != null) {
                                                                                bj6Var2.b(cj6Var3.e, tLObject2);
                                                                            }
                                                                            cj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        cn.g3(new Runnable() { // from class: ui6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                cj6 cj6Var3 = cj6Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        cj6Var3.Y = false;
                                                                        ef efVar3 = cj6Var3.X;
                                                                        if (efVar3 != null) {
                                                                            efVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(cj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            bj6 bj6Var = cj6Var3.W;
                                                                            if (bj6Var != null) {
                                                                                bj6Var.c(tLObject2);
                                                                            }
                                                                            cj6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        cj6Var3.Y = false;
                                                                        ef efVar4 = cj6Var3.X;
                                                                        if (efVar4 != null) {
                                                                            efVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            el.r0(cj6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                cj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            bj6 bj6Var2 = cj6Var3.W;
                                                                            if (bj6Var2 != null) {
                                                                                bj6Var2.b(cj6Var3.e, tLObject2);
                                                                            }
                                                                            cj6Var3.finishFragment();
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
                                        ef efVar3 = cj6Var.X;
                                        if (efVar3 != null) {
                                            efVar3.dismiss();
                                        }
                                        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
                                        tLMethod_messages_editExportedChatInvite.link = cj6Var.e.link;
                                        tLMethod_messages_editExportedChatInvite.revoked = false;
                                        tLMethod_messages_editExportedChatInvite.peer = cj6Var.getMessagesController().m1(-j2);
                                        int selectedIndex4 = cj6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = cj6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 1;
                                                tLMethod_messages_editExportedChatInvite.expire_date = cj6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 1;
                                                tLMethod_messages_editExportedChatInvite.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = cj6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = cj6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            zi6Var = cj6Var.f;
                                            if (z4 != (zi6Var == null && zi6Var.e.h)) {
                                                int i3 = tLMethod_messages_editExportedChatInvite.flags;
                                                tLMethod_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = zi6Var != null && zi6Var.e.h;
                                                tLMethod_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tLMethod_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = cj6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(cj6Var.e.title, obj)) {
                                                tLMethod_messages_editExportedChatInvite.title = obj;
                                                tLMethod_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                cj6Var.Y = true;
                                                ef efVar4 = new ef(3, null, cj6Var.getParentActivity());
                                                cj6Var.X = efVar4;
                                                efVar4.r(500L);
                                                ConnectionsManager connectionsManager = cj6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tLMethod_messages_editExportedChatInvite, new RequestDelegate() { // from class: ti6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b2 = z9;
                                                        final cj6 cj6Var2 = cj6Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                cn.g3(new Runnable() { // from class: ui6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        cj6 cj6Var3 = cj6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                cj6Var3.Y = false;
                                                                                ef efVar32 = cj6Var3.X;
                                                                                if (efVar32 != null) {
                                                                                    efVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(cj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    bj6 bj6Var = cj6Var3.W;
                                                                                    if (bj6Var != null) {
                                                                                        bj6Var.c(tLObject2);
                                                                                    }
                                                                                    cj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                cj6Var3.Y = false;
                                                                                ef efVar42 = cj6Var3.X;
                                                                                if (efVar42 != null) {
                                                                                    efVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(cj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        cj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    bj6 bj6Var2 = cj6Var3.W;
                                                                                    if (bj6Var2 != null) {
                                                                                        bj6Var2.b(cj6Var3.e, tLObject2);
                                                                                    }
                                                                                    cj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                cn.g3(new Runnable() { // from class: ui6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        cj6 cj6Var3 = cj6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                cj6Var3.Y = false;
                                                                                ef efVar32 = cj6Var3.X;
                                                                                if (efVar32 != null) {
                                                                                    efVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(cj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    bj6 bj6Var = cj6Var3.W;
                                                                                    if (bj6Var != null) {
                                                                                        bj6Var.c(tLObject2);
                                                                                    }
                                                                                    cj6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                cj6Var3.Y = false;
                                                                                ef efVar42 = cj6Var3.X;
                                                                                if (efVar42 != null) {
                                                                                    efVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    el.r0(cj6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        cj6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    bj6 bj6Var2 = cj6Var3.W;
                                                                                    if (bj6Var2 != null) {
                                                                                        bj6Var2.b(cj6Var3.e, tLObject2);
                                                                                    }
                                                                                    cj6Var3.finishFragment();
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
                                                cj6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = cj6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            zi6Var = cj6Var.f;
                                            if (z4 != (zi6Var == null && zi6Var.e.h)) {
                                            }
                                            obj = cj6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(cj6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = cj6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    cj6Var.finishFragment();
                    cn.x1(cj6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((wl6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                dq6 dq6Var = (dq6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        dq6Var.i0();
                        break;
                    }
                } else if (dq6Var.onBackPressed(true)) {
                    dq6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                ev6 ev6Var = (ev6) this.b;
                if (i != 1) {
                    if (i == -1 && ev6Var.onBackPressed(true)) {
                        ev6Var.finishFragment();
                        break;
                    }
                } else {
                    ev6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((hv6) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((qx6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                f07 f07Var = (f07) this.b;
                if (i != -1) {
                    if (i == 10) {
                        e07 e07Var = f07Var.V;
                        e07Var.t1(e07Var.getClosestTab(), false);
                        break;
                    }
                } else if (!f07Var.V.E(true)) {
                    f07Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((mx0) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                qk7 qk7Var = (qk7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", qk7Var.b);
                        qk7Var.presentFragment(new llb(bundle));
                        break;
                    }
                } else {
                    qk7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                c18 c18Var = (c18) this.b;
                if (i != 1) {
                    if (i == -1) {
                        c18Var.presentFragment(new b28(new ei3(c18Var)));
                        break;
                    }
                } else {
                    c18Var.W1(!c18Var.X, false);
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
                                    Object[][] objArr = k78.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((k78) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((k78) this.b).h0();
                                break;
                            }
                        } else {
                            k78 k78Var = (k78) this.b;
                            if (k78Var.c != null) {
                                k78Var.e = "preview benchmark...";
                                Utilities.e.b(new gwc((byte) 29, k78Var, k78Var.d));
                                break;
                            }
                        }
                    } else {
                        k78 k78Var2 = (k78) this.b;
                        k78Var2.d = !k78Var2.d;
                        k78Var2.g0();
                        break;
                    }
                } else {
                    ((k78) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                la8 la8Var = (la8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        la8Var.p0();
                        break;
                    }
                } else if (la8Var.onBackPressed(true)) {
                    la8Var.finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((na8) this.b).finishFragment();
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
                ro8 ro8Var = (ro8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ro8Var.g0(null);
                            break;
                        }
                    } else if (ro8Var.b0 != null) {
                        ro8Var.finishFragment(false);
                        ro8Var.b0.L();
                        break;
                    }
                } else {
                    ro8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                bp8 bp8Var = (bp8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (bp8Var.c != null && !bp8Var.f) {
                            ap8 ap8Var = bp8Var.d;
                            float f = ap8Var.f - ap8Var.y;
                            float f2 = ap8Var.w;
                            float f3 = f / f2;
                            float f4 = (ap8Var.h - ap8Var.H) / ap8Var.x;
                            float f5 = ap8Var.d / f2;
                            float f6 = ap8Var.e / f2;
                            bp8 bp8Var2 = ap8Var.L;
                            int width = (int) (f3 * bp8Var2.a.getWidth());
                            int height = (int) (f4 * bp8Var2.a.getHeight());
                            int width2 = (int) (f5 * bp8Var2.a.getWidth());
                            int width3 = (int) (f6 * bp8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > bp8Var2.a.getWidth()) {
                                width2 = bp8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > bp8Var2.a.getHeight()) {
                                width3 = bp8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(bp8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                tk4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(bp8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    tk4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == bp8Var.a) {
                                bp8Var.e = true;
                            }
                            bp8Var.c.r(false, bitmap, null);
                            bp8Var.f = true;
                        }
                        bp8Var.finishFragment();
                        break;
                    }
                } else {
                    bp8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                gq8 gq8Var = (gq8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            eq8 eq8Var = gq8Var.w0;
                            if (eq8Var != null) {
                                eq8Var.I();
                            }
                            gq8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = gq8Var.c0;
                        gq8Var.c0 = !z10;
                        uo9 uo9Var = gq8Var.O;
                        if (z10) {
                            uo9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(50.0f));
                        } else {
                            uo9Var.setPadding(0, 0, 0, cn.M(48.0f));
                        }
                        gq8Var.O.I0();
                        gq8Var.Q.g1(0, 0);
                        gq8Var.P.f();
                        break;
                    }
                } else {
                    gq8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((oq8) this.b).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1 && (runnable = ((ju8) this.b).r) != null) {
                    cn.g3(runnable);
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((wz8) this.b).dismiss();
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
                j09 j09Var = (j09) this.b;
                if (i != -1) {
                    if (i == 1) {
                        j09Var.k0();
                        break;
                    }
                } else if (j09Var.onBackPressed(true)) {
                    j09Var.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((z19) this.b).dismiss();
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
