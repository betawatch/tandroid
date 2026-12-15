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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ly5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ly5(Object obj, byte b) {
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
        hc6 hc6Var;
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
                    ((qy5) obj2).finishFragment();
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
                final kc6 kc6Var = (kc6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = kc6Var.b;
                        ArrayList arrayList = kc6Var.R;
                        ArrayList arrayList2 = kc6Var.P;
                        if (!kc6Var.V) {
                            int selectedIndex = kc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.C3(kc6Var.x);
                                Vibrator vibrator = (Vibrator) kc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                tub tubVar = kc6Var.n;
                                if (tubVar != null && tubVar.e.h) {
                                    try {
                                        j = Long.parseLong(kc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    z = kc6Var.a;
                                    if (z) {
                                        de deVar = kc6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        kc6Var.V = true;
                                        de deVar2 = new de(3, null, kc6Var.getParentActivity());
                                        kc6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = kc6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = kc6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = kc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = kc6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        hc6 hc6Var2 = kc6Var.f;
                                        boolean z7 = hc6Var2 != null && hc6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = kc6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = kc6Var.getConnectionsManager().isTestBackend() ? ov7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        kc6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: bc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final kc6 kc6Var2 = kc6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        bm.f3(new Runnable() { // from class: cc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                kc6 kc6Var3 = kc6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        kc6Var3.V = false;
                                                                        de deVar3 = kc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            jc6 jc6Var = kc6Var3.T;
                                                                            if (jc6Var != null) {
                                                                                jc6Var.c(tLObject2);
                                                                            }
                                                                            kc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        kc6Var3.V = false;
                                                                        de deVar4 = kc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                kc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            jc6 jc6Var2 = kc6Var3.T;
                                                                            if (jc6Var2 != null) {
                                                                                jc6Var2.b(kc6Var3.e, tLObject2);
                                                                            }
                                                                            kc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        bm.f3(new Runnable() { // from class: cc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                kc6 kc6Var3 = kc6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        kc6Var3.V = false;
                                                                        de deVar3 = kc6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            jc6 jc6Var = kc6Var3.T;
                                                                            if (jc6Var != null) {
                                                                                jc6Var.c(tLObject2);
                                                                            }
                                                                            kc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        kc6Var3.V = false;
                                                                        de deVar4 = kc6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                kc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            jc6 jc6Var2 = kc6Var3.T;
                                                                            if (jc6Var2 != null) {
                                                                                jc6Var2.b(kc6Var3.e, tLObject2);
                                                                            }
                                                                            kc6Var3.finishFragment();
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
                                        de deVar3 = kc6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = kc6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = kc6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = kc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = kc6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = kc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = kc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = kc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            hc6Var = kc6Var.f;
                                            if (z4 != (hc6Var == null && hc6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = hc6Var != null && hc6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = kc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(kc6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                kc6Var.V = true;
                                                de deVar4 = new de(3, null, kc6Var.getParentActivity());
                                                kc6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = kc6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: bc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final kc6 kc6Var2 = kc6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                bm.f3(new Runnable() { // from class: cc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        kc6 kc6Var3 = kc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                kc6Var3.V = false;
                                                                                de deVar32 = kc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    jc6 jc6Var = kc6Var3.T;
                                                                                    if (jc6Var != null) {
                                                                                        jc6Var.c(tLObject2);
                                                                                    }
                                                                                    kc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                kc6Var3.V = false;
                                                                                de deVar42 = kc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        kc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    jc6 jc6Var2 = kc6Var3.T;
                                                                                    if (jc6Var2 != null) {
                                                                                        jc6Var2.b(kc6Var3.e, tLObject2);
                                                                                    }
                                                                                    kc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                bm.f3(new Runnable() { // from class: cc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        kc6 kc6Var3 = kc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                kc6Var3.V = false;
                                                                                de deVar32 = kc6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    jc6 jc6Var = kc6Var3.T;
                                                                                    if (jc6Var != null) {
                                                                                        jc6Var.c(tLObject2);
                                                                                    }
                                                                                    kc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                kc6Var3.V = false;
                                                                                de deVar42 = kc6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(kc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        kc6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    jc6 jc6Var2 = kc6Var3.T;
                                                                                    if (jc6Var2 != null) {
                                                                                        jc6Var2.b(kc6Var3.e, tLObject2);
                                                                                    }
                                                                                    kc6Var3.finishFragment();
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
                                                kc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = kc6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            hc6Var = kc6Var.f;
                                            if (z4 != (hc6Var == null && hc6Var.e.h)) {
                                            }
                                            obj = kc6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(kc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = kc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    kc6Var.finishFragment();
                    bm.w1(kc6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ef6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                kj6 kj6Var = (kj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        kj6Var.c0();
                        break;
                    }
                } else if (kj6Var.onBackPressed(true)) {
                    kj6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                io6 io6Var = (io6) obj2;
                if (i != 1) {
                    if (i == -1 && io6Var.onBackPressed(true)) {
                        io6Var.finishFragment();
                        break;
                    }
                } else {
                    io6Var.E1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((mo6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((tq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                us6 us6Var = (us6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        ts6 ts6Var = us6Var.S;
                        ts6Var.r1(ts6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!us6Var.S.F(true)) {
                    us6Var.finishFragment();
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
                id7 id7Var = (id7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", id7Var.b);
                        id7Var.presentFragment(new pbb(bundle));
                        break;
                    }
                } else {
                    id7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                jt7 jt7Var = (jt7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        jt7Var.presentFragment(new iu7(new vl4((Object) jt7Var, (byte) 20)));
                        break;
                    }
                } else {
                    jt7Var.P1(!jt7Var.U, false);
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
                e28 e28Var = (e28) obj2;
                if (i != -1) {
                    if (i == 1) {
                        e28Var.j0();
                        break;
                    }
                } else if (e28Var.onBackPressed(true)) {
                    e28Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((g28) obj2).finishFragment();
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
                jg8 jg8Var = (jg8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            jg8Var.a0(null);
                            break;
                        }
                    } else if (jg8Var.Y != null) {
                        jg8Var.finishFragment(false);
                        jg8Var.Y.N();
                        break;
                    }
                } else {
                    jg8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                tg8 tg8Var = (tg8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (tg8Var.c != null && !tg8Var.f) {
                            sg8 sg8Var = tg8Var.d;
                            float f = sg8Var.f - sg8Var.y;
                            float f2 = sg8Var.w;
                            float f3 = f / f2;
                            float f4 = (sg8Var.h - sg8Var.E) / sg8Var.x;
                            float f5 = sg8Var.d / f2;
                            float f6 = sg8Var.e / f2;
                            tg8 tg8Var2 = sg8Var.I;
                            int width = (int) (f3 * tg8Var2.a.getWidth());
                            int height = (int) (f4 * tg8Var2.a.getHeight());
                            int width2 = (int) (f5 * tg8Var2.a.getWidth());
                            int width3 = (int) (f6 * tg8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > tg8Var2.a.getWidth()) {
                                width2 = tg8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > tg8Var2.a.getHeight()) {
                                width3 = tg8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(tg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                zf4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(tg8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    zf4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == tg8Var.a) {
                                tg8Var.e = true;
                            }
                            tg8Var.c.r(false, bitmap, null);
                            tg8Var.f = true;
                        }
                        tg8Var.finishFragment();
                        break;
                    }
                } else {
                    tg8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                wh8 wh8Var = (wh8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            uh8 uh8Var = wh8Var.t0;
                            if (uh8Var != null) {
                                uh8Var.j();
                            }
                            wh8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = wh8Var.Z;
                        wh8Var.Z = !z10;
                        ag9 ag9Var = wh8Var.L;
                        if (z10) {
                            ag9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            ag9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        wh8Var.L.H0();
                        wh8Var.N.g1(0, 0);
                        wh8Var.M.f();
                        break;
                    }
                } else {
                    wh8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ei8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((bm8) obj2).r) != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((mr8) obj2).dismiss();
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
                zr8 zr8Var = (zr8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        zr8Var.e0();
                        break;
                    }
                } else if (zr8Var.onBackPressed(true)) {
                    zr8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ot8) obj2).dismiss();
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
