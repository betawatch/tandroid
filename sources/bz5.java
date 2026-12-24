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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bz5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bz5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0561  */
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
        yc6 yc6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        final byte b = 0;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((gz5) this.b).finishFragment();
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
                final bd6 bd6Var = (bd6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = bd6Var.b;
                        ArrayList arrayList = bd6Var.R;
                        ArrayList arrayList2 = bd6Var.P;
                        if (!bd6Var.V) {
                            int selectedIndex = bd6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                bm.D3(bd6Var.x);
                                Vibrator vibrator = (Vibrator) bd6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                kxb kxbVar = bd6Var.n;
                                if (kxbVar != null && kxbVar.e.h) {
                                    try {
                                        j = Long.parseLong(bd6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                    z = bd6Var.a;
                                    if (z) {
                                        de deVar = bd6Var.U;
                                        if (deVar != null) {
                                            deVar.dismiss();
                                        }
                                        bd6Var.V = true;
                                        de deVar2 = new de(3, null, bd6Var.getParentActivity());
                                        bd6Var.U = deVar2;
                                        deVar2.r(500L);
                                        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
                                        tLMethod_messages_exportChatInvite.peer = bd6Var.getMessagesController().l1(-j2);
                                        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = bd6Var.d.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tLMethod_messages_exportChatInvite.expire_date = bd6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = bd6Var.c.getSelectedIndex();
                                        tLMethod_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tLMethod_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        yc6 yc6Var2 = bd6Var.f;
                                        boolean z7 = yc6Var2 != null && yc6Var2.e.h;
                                        tLMethod_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tLMethod_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj2 = bd6Var.L.getText().toString();
                                        if (!TextUtils.isEmpty(obj2)) {
                                            tLMethod_messages_exportChatInvite.title = obj2;
                                        }
                                        if (j > 0) {
                                            tLMethod_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tLMethod_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = bd6Var.getConnectionsManager().isTestBackend() ? xw7.W4 : 2592000;
                                            tLMethod_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        bd6Var.getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new RequestDelegate() { // from class: sc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b2 = b;
                                                final bd6 bd6Var2 = bd6Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        bm.g3(new Runnable() { // from class: tc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                bd6 bd6Var3 = bd6Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        bd6Var3.V = false;
                                                                        de deVar3 = bd6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ad6 ad6Var = bd6Var3.T;
                                                                            if (ad6Var != null) {
                                                                                ad6Var.c(tLObject2);
                                                                            }
                                                                            bd6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        bd6Var3.V = false;
                                                                        de deVar4 = bd6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                bd6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ad6 ad6Var2 = bd6Var3.T;
                                                                            if (ad6Var2 != null) {
                                                                                ad6Var2.b(bd6Var3.e, tLObject2);
                                                                            }
                                                                            bd6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        bm.g3(new Runnable() { // from class: tc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                bd6 bd6Var3 = bd6Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        bd6Var3.V = false;
                                                                        de deVar3 = bd6Var3.U;
                                                                        if (deVar3 != null) {
                                                                            deVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ad6 ad6Var = bd6Var3.T;
                                                                            if (ad6Var != null) {
                                                                                ad6Var.c(tLObject2);
                                                                            }
                                                                            bd6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        bd6Var3.V = false;
                                                                        de deVar4 = bd6Var3.U;
                                                                        if (deVar4 != null) {
                                                                            deVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                bd6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ad6 ad6Var2 = bd6Var3.T;
                                                                            if (ad6Var2 != null) {
                                                                                ad6Var2.b(bd6Var3.e, tLObject2);
                                                                            }
                                                                            bd6Var3.finishFragment();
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
                                        de deVar3 = bd6Var.U;
                                        if (deVar3 != null) {
                                            deVar3.dismiss();
                                        }
                                        TLMethod_messages_editExportedChatInvite tLMethod_messages_editExportedChatInvite = new TLMethod_messages_editExportedChatInvite();
                                        tLMethod_messages_editExportedChatInvite.link = bd6Var.e.link;
                                        tLMethod_messages_editExportedChatInvite.revoked = false;
                                        tLMethod_messages_editExportedChatInvite.peer = bd6Var.getMessagesController().l1(-j2);
                                        int selectedIndex4 = bd6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = bd6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 1;
                                                tLMethod_messages_editExportedChatInvite.expire_date = bd6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = bd6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = bd6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            yc6Var = bd6Var.f;
                                            if (z4 != (yc6Var == null && yc6Var.e.h)) {
                                                int i3 = tLMethod_messages_editExportedChatInvite.flags;
                                                tLMethod_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = yc6Var != null && yc6Var.e.h;
                                                tLMethod_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tLMethod_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = bd6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(bd6Var.e.title, obj)) {
                                                tLMethod_messages_editExportedChatInvite.title = obj;
                                                tLMethod_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                bd6Var.V = true;
                                                de deVar4 = new de(3, null, bd6Var.getParentActivity());
                                                bd6Var.U = deVar4;
                                                deVar4.r(500L);
                                                ConnectionsManager connectionsManager = bd6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tLMethod_messages_editExportedChatInvite, new RequestDelegate() { // from class: sc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b2 = z9;
                                                        final bd6 bd6Var2 = bd6Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                bm.g3(new Runnable() { // from class: tc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        bd6 bd6Var3 = bd6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                bd6Var3.V = false;
                                                                                de deVar32 = bd6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ad6 ad6Var = bd6Var3.T;
                                                                                    if (ad6Var != null) {
                                                                                        ad6Var.c(tLObject2);
                                                                                    }
                                                                                    bd6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                bd6Var3.V = false;
                                                                                de deVar42 = bd6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        bd6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ad6 ad6Var2 = bd6Var3.T;
                                                                                    if (ad6Var2 != null) {
                                                                                        ad6Var2.b(bd6Var3.e, tLObject2);
                                                                                    }
                                                                                    bd6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                bm.g3(new Runnable() { // from class: tc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        bd6 bd6Var3 = bd6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                bd6Var3.V = false;
                                                                                de deVar32 = bd6Var3.U;
                                                                                if (deVar32 != null) {
                                                                                    deVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ad6 ad6Var = bd6Var3.T;
                                                                                    if (ad6Var != null) {
                                                                                        ad6Var.c(tLObject2);
                                                                                    }
                                                                                    bd6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                bd6Var3.V = false;
                                                                                de deVar42 = bd6Var3.U;
                                                                                if (deVar42 != null) {
                                                                                    deVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dk.r0(bd6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        bd6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ad6 ad6Var2 = bd6Var3.T;
                                                                                    if (ad6Var2 != null) {
                                                                                        ad6Var2.b(bd6Var3.e, tLObject2);
                                                                                    }
                                                                                    bd6Var3.finishFragment();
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
                                                bd6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = bd6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tLMethod_messages_editExportedChatInvite.flags |= 2;
                                                tLMethod_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            yc6Var = bd6Var.f;
                                            if (z4 != (yc6Var == null && yc6Var.e.h)) {
                                            }
                                            obj = bd6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(bd6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = bd6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    bd6Var.finishFragment();
                    bm.x1(bd6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((vf6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                bk6 bk6Var = (bk6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        bk6Var.b0();
                        break;
                    }
                } else if (bk6Var.onBackPressed(true)) {
                    bk6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                cp6 cp6Var = (cp6) this.b;
                if (i != 1) {
                    if (i == -1 && cp6Var.onBackPressed(true)) {
                        cp6Var.finishFragment();
                        break;
                    }
                } else {
                    cp6Var.M1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((fp6) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((or6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                bu6 bu6Var = (bu6) this.b;
                if (i != -1) {
                    if (i == 10) {
                        au6 au6Var = bu6Var.S;
                        au6Var.t1(au6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!bu6Var.S.E(true)) {
                    bu6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((vv0) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                pe7 pe7Var = (pe7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", pe7Var.b);
                        pe7Var.presentFragment(new pdb(bundle));
                        break;
                    }
                } else {
                    pe7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                su7 su7Var = (su7) this.b;
                if (i != 1) {
                    if (i == -1) {
                        su7Var.presentFragment(new rv7(new gm3((Object) su7Var, (byte) 23)));
                        break;
                    }
                } else {
                    su7Var.P1(!su7Var.U, false);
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
                                    Object[][] objArr = y08.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((y08) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((y08) this.b).a0();
                                break;
                            }
                        } else {
                            y08 y08Var = (y08) this.b;
                            if (y08Var.c != null) {
                                y08Var.e = "preview benchmark...";
                                Utilities.e.b(new ync((byte) 29, y08Var, y08Var.d));
                                break;
                            }
                        }
                    } else {
                        y08 y08Var2 = (y08) this.b;
                        y08Var2.d = !y08Var2.d;
                        y08Var2.Z();
                        break;
                    }
                } else {
                    ((y08) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                y38 y38Var = (y38) this.b;
                if (i != -1) {
                    if (i == 1) {
                        y38Var.i0();
                        break;
                    }
                } else if (y38Var.onBackPressed(true)) {
                    y38Var.finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((a48) this.b).finishFragment();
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
                ei8 ei8Var = (ei8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ei8Var.Z(null);
                            break;
                        }
                    } else if (ei8Var.Y != null) {
                        ei8Var.finishFragment(false);
                        ei8Var.Y.f0();
                        break;
                    }
                } else {
                    ei8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                oi8 oi8Var = (oi8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (oi8Var.c != null && !oi8Var.f) {
                            ni8 ni8Var = oi8Var.d;
                            float f = ni8Var.f - ni8Var.y;
                            float f2 = ni8Var.w;
                            float f3 = f / f2;
                            float f4 = (ni8Var.h - ni8Var.E) / ni8Var.x;
                            float f5 = ni8Var.d / f2;
                            float f6 = ni8Var.e / f2;
                            oi8 oi8Var2 = ni8Var.I;
                            int width = (int) (f3 * oi8Var2.a.getWidth());
                            int height = (int) (f4 * oi8Var2.a.getHeight());
                            int width2 = (int) (f5 * oi8Var2.a.getWidth());
                            int width3 = (int) (f6 * oi8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > oi8Var2.a.getWidth()) {
                                width2 = oi8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > oi8Var2.a.getHeight()) {
                                width3 = oi8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(oi8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                zf4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(oi8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    zf4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == oi8Var.a) {
                                oi8Var.e = true;
                            }
                            oi8Var.c.r(false, bitmap, null);
                            oi8Var.f = true;
                        }
                        oi8Var.finishFragment();
                        break;
                    }
                } else {
                    oi8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                rj8 rj8Var = (rj8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            pj8 pj8Var = rj8Var.t0;
                            if (pj8Var != null) {
                                pj8Var.m();
                            }
                            rj8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = rj8Var.Z;
                        rj8Var.Z = !z10;
                        bi9 bi9Var = rj8Var.L;
                        if (z10) {
                            bi9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
                        } else {
                            bi9Var.setPadding(0, 0, 0, bm.M(48.0f));
                        }
                        rj8Var.L.I0();
                        rj8Var.N.g1(0, 0);
                        rj8Var.M.f();
                        break;
                    }
                } else {
                    rj8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((zj8) this.b).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1 && (runnable = ((xn8) this.b).r) != null) {
                    bm.g3(runnable);
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((it8) this.b).dismiss();
                    break;
                }
                break;
            case 25:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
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
            case 26:
                vt8 vt8Var = (vt8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        vt8Var.d0();
                        break;
                    }
                } else if (vt8Var.onBackPressed(true)) {
                    vt8Var.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((lv8) this.b).dismiss();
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
                        privacyControlActivity.K0();
                        break;
                    }
                } else if (privacyControlActivity.A0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
        }
    }
}
