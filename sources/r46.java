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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r46 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04c8  */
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
        ri6 ri6Var;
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
                    ((w46) obj2).finishFragment();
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
                final ui6 ui6Var = (ui6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = ui6Var.b;
                        ArrayList arrayList = ui6Var.U;
                        ArrayList arrayList2 = ui6Var.S;
                        if (!ui6Var.Y) {
                            int selectedIndex = ui6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                an.E3(ui6Var.x);
                                Vibrator vibrator = (Vibrator) ui6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                cnd cndVar = ui6Var.n;
                                if (cndVar != null && cndVar.e.h) {
                                    try {
                                        j = Long.parseLong(ui6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                    }
                                    z = ui6Var.a;
                                    if (z) {
                                        df dfVar = ui6Var.X;
                                        if (dfVar != null) {
                                            dfVar.dismiss();
                                        }
                                        ui6Var.Y = true;
                                        df dfVar2 = new df(3, null, ui6Var.getParentActivity());
                                        ui6Var.X = dfVar2;
                                        dfVar2.r(500L);
                                        u3d u3dVar = new u3d();
                                        u3dVar.peer = ui6Var.getMessagesController().n1(-j2);
                                        u3dVar.legacy_revoke_permanent = false;
                                        int selectedIndex2 = ui6Var.d.getSelectedIndex();
                                        u3dVar.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            u3dVar.expire_date = ui6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            u3dVar.expire_date = 0;
                                        }
                                        int selectedIndex3 = ui6Var.c.getSelectedIndex();
                                        u3dVar.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            u3dVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            u3dVar.usage_limit = 0;
                                        }
                                        ri6 ri6Var2 = ui6Var.f;
                                        boolean z7 = ri6Var2 != null && ri6Var2.e.h;
                                        u3dVar.request_needed = z7;
                                        if (z7) {
                                            u3dVar.usage_limit = 0;
                                        }
                                        String obj3 = ui6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj3)) {
                                            u3dVar.title = obj3;
                                        }
                                        if (j > 0) {
                                            u3dVar.flags |= 32;
                                            a8c a8cVar = new a8c();
                                            u3dVar.subscription_pricing = a8cVar;
                                            a8cVar.period = ui6Var.getConnectionsManager().isTestBackend() ? q28.W4 : 2592000;
                                            u3dVar.subscription_pricing.amount = j;
                                        }
                                        ui6Var.getConnectionsManager().sendRequest(u3dVar, new RequestDelegate() { // from class: li6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final ui6 ui6Var2 = ui6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        an.h3(new Runnable() { // from class: mi6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ui6 ui6Var3 = ui6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        ui6Var3.Y = false;
                                                                        df dfVar3 = ui6Var3.X;
                                                                        if (dfVar3 != null) {
                                                                            dfVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ti6 ti6Var = ui6Var3.W;
                                                                            if (ti6Var != null) {
                                                                                ti6Var.c(tLObject2);
                                                                            }
                                                                            ui6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ui6Var3.Y = false;
                                                                        df dfVar4 = ui6Var3.X;
                                                                        if (dfVar4 != null) {
                                                                            dfVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof kkc) {
                                                                                ui6Var3.e = ((kkc) tLObject2).invite;
                                                                            }
                                                                            ti6 ti6Var2 = ui6Var3.W;
                                                                            if (ti6Var2 != null) {
                                                                                ti6Var2.b(ui6Var3.e, tLObject2);
                                                                            }
                                                                            ui6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        an.h3(new Runnable() { // from class: mi6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ui6 ui6Var3 = ui6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        ui6Var3.Y = false;
                                                                        df dfVar3 = ui6Var3.X;
                                                                        if (dfVar3 != null) {
                                                                            dfVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ti6 ti6Var = ui6Var3.W;
                                                                            if (ti6Var != null) {
                                                                                ti6Var.c(tLObject2);
                                                                            }
                                                                            ui6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ui6Var3.Y = false;
                                                                        df dfVar4 = ui6Var3.X;
                                                                        if (dfVar4 != null) {
                                                                            dfVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof kkc) {
                                                                                ui6Var3.e = ((kkc) tLObject2).invite;
                                                                            }
                                                                            ti6 ti6Var2 = ui6Var3.W;
                                                                            if (ti6Var2 != null) {
                                                                                ti6Var2.b(ui6Var3.e, tLObject2);
                                                                            }
                                                                            ui6Var3.finishFragment();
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
                                        df dfVar3 = ui6Var.X;
                                        if (dfVar3 != null) {
                                            dfVar3.dismiss();
                                        }
                                        p3d p3dVar = new p3d();
                                        p3dVar.link = ui6Var.e.link;
                                        p3dVar.revoked = false;
                                        p3dVar.peer = ui6Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = ui6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = ui6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                p3dVar.flags |= 1;
                                                p3dVar.expire_date = ui6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                p3dVar.flags |= 1;
                                                p3dVar.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = ui6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = ui6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                p3dVar.flags |= 2;
                                                p3dVar.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ri6Var = ui6Var.f;
                                            if (z4 != (ri6Var == null && ri6Var.e.h)) {
                                                int i3 = p3dVar.flags;
                                                p3dVar.flags = i3 | 8;
                                                boolean z8 = ri6Var != null && ri6Var.e.h;
                                                p3dVar.request_needed = z8;
                                                if (z8) {
                                                    p3dVar.flags = i3 | 10;
                                                    p3dVar.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = ui6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ui6Var.e.title, obj)) {
                                                p3dVar.title = obj;
                                                p3dVar.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                ui6Var.Y = true;
                                                df dfVar4 = new df(3, null, ui6Var.getParentActivity());
                                                ui6Var.X = dfVar4;
                                                dfVar4.r(500L);
                                                ConnectionsManager connectionsManager = ui6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(p3dVar, new RequestDelegate() { // from class: li6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final ui6 ui6Var2 = ui6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                an.h3(new Runnable() { // from class: mi6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ui6 ui6Var3 = ui6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ui6Var3.Y = false;
                                                                                df dfVar32 = ui6Var3.X;
                                                                                if (dfVar32 != null) {
                                                                                    dfVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ti6 ti6Var = ui6Var3.W;
                                                                                    if (ti6Var != null) {
                                                                                        ti6Var.c(tLObject2);
                                                                                    }
                                                                                    ui6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ui6Var3.Y = false;
                                                                                df dfVar42 = ui6Var3.X;
                                                                                if (dfVar42 != null) {
                                                                                    dfVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof kkc) {
                                                                                        ui6Var3.e = ((kkc) tLObject2).invite;
                                                                                    }
                                                                                    ti6 ti6Var2 = ui6Var3.W;
                                                                                    if (ti6Var2 != null) {
                                                                                        ti6Var2.b(ui6Var3.e, tLObject2);
                                                                                    }
                                                                                    ui6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                an.h3(new Runnable() { // from class: mi6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ui6 ui6Var3 = ui6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ui6Var3.Y = false;
                                                                                df dfVar32 = ui6Var3.X;
                                                                                if (dfVar32 != null) {
                                                                                    dfVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ti6 ti6Var = ui6Var3.W;
                                                                                    if (ti6Var != null) {
                                                                                        ti6Var.c(tLObject2);
                                                                                    }
                                                                                    ui6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ui6Var3.Y = false;
                                                                                df dfVar42 = ui6Var3.X;
                                                                                if (dfVar42 != null) {
                                                                                    dfVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(ui6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof kkc) {
                                                                                        ui6Var3.e = ((kkc) tLObject2).invite;
                                                                                    }
                                                                                    ti6 ti6Var2 = ui6Var3.W;
                                                                                    if (ti6Var2 != null) {
                                                                                        ti6Var2.b(ui6Var3.e, tLObject2);
                                                                                    }
                                                                                    ui6Var3.finishFragment();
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
                                                ui6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = ui6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                p3dVar.flags |= 2;
                                                p3dVar.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ri6Var = ui6Var.f;
                                            if (z4 != (ri6Var == null && ri6Var.e.h)) {
                                            }
                                            obj = ui6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ui6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = ui6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    ui6Var.finishFragment();
                    an.x1(ui6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ol6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                up6 up6Var = (up6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        up6Var.j0();
                        break;
                    }
                } else if (up6Var.onBackPressed(true)) {
                    up6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                vu6 vu6Var = (vu6) obj2;
                if (i != 1) {
                    if (i == -1 && vu6Var.onBackPressed(true)) {
                        vu6Var.finishFragment();
                        break;
                    }
                } else {
                    vu6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((yu6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((hx6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                jz6 jz6Var = (jz6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        iz6 iz6Var = jz6Var.V;
                        iz6Var.t1(iz6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!jz6Var.V.E(true)) {
                    jz6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((hx0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                sj7 sj7Var = (sj7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", sj7Var.b);
                        sj7Var.presentFragment(new fkb(bundle));
                        break;
                    }
                } else {
                    sj7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                k08 k08Var = (k08) obj2;
                if (i != 1) {
                    if (i == -1) {
                        k08Var.presentFragment(new i18(new al3((Object) k08Var, (byte) 23)));
                        break;
                    }
                } else {
                    k08Var.W1(!k08Var.X, false);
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
                j98 j98Var = (j98) obj2;
                if (i != -1) {
                    if (i == 1) {
                        j98Var.q0();
                        break;
                    }
                } else if (j98Var.onBackPressed(true)) {
                    j98Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((l98) obj2).finishFragment();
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
                nn8 nn8Var = (nn8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            nn8Var.h0(null);
                            break;
                        }
                    } else if (nn8Var.b0 != null) {
                        nn8Var.finishFragment(false);
                        nn8Var.b0.w0();
                        break;
                    }
                } else {
                    nn8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                xn8 xn8Var = (xn8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (xn8Var.c != null && !xn8Var.f) {
                            wn8 wn8Var = xn8Var.d;
                            float f = wn8Var.f - wn8Var.y;
                            float f2 = wn8Var.w;
                            float f3 = f / f2;
                            float f4 = (wn8Var.h - wn8Var.H) / wn8Var.x;
                            float f5 = wn8Var.d / f2;
                            float f6 = wn8Var.e / f2;
                            xn8 xn8Var2 = wn8Var.L;
                            int width = (int) (f3 * xn8Var2.a.getWidth());
                            int height = (int) (f4 * xn8Var2.a.getHeight());
                            int width2 = (int) (f5 * xn8Var2.a.getWidth());
                            int width3 = (int) (f6 * xn8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > xn8Var2.a.getWidth()) {
                                width2 = xn8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > xn8Var2.a.getHeight()) {
                                width3 = xn8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(xn8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                lk4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(xn8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    lk4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == xn8Var.a) {
                                xn8Var.e = true;
                            }
                            xn8Var.c.r(false, bitmap, null);
                            xn8Var.f = true;
                        }
                        xn8Var.finishFragment();
                        break;
                    }
                } else {
                    xn8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                bp8 bp8Var = (bp8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            zo8 zo8Var = bp8Var.w0;
                            if (zo8Var != null) {
                                zo8Var.Q();
                            }
                            bp8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = bp8Var.c0;
                        bp8Var.c0 = !z10;
                        pn9 pn9Var = bp8Var.O;
                        if (z10) {
                            pn9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(50.0f));
                        } else {
                            pn9Var.setPadding(0, 0, 0, an.M(48.0f));
                        }
                        bp8Var.O.I0();
                        bp8Var.Q.g1(0, 0);
                        bp8Var.P.f();
                        break;
                    }
                } else {
                    bp8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((jp8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((ft8) obj2).r) != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((sy8) obj2).dismiss();
                    break;
                }
                break;
            case 24:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj2;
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
            case 25:
                gz8 gz8Var = (gz8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        gz8Var.l0();
                        break;
                    }
                } else if (gz8Var.onBackPressed(true)) {
                    gz8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((w09) obj2).dismiss();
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
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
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
