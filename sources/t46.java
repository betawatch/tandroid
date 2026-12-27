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
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t46 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t46(Object obj, byte b) {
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
        ti6 ti6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        final byte b = 0;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((y46) this.b).finishFragment();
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
                final wi6 wi6Var = (wi6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = wi6Var.b;
                        ArrayList arrayList = wi6Var.U;
                        ArrayList arrayList2 = wi6Var.S;
                        if (!wi6Var.Y) {
                            int selectedIndex = wi6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                an.E3(wi6Var.x);
                                Vibrator vibrator = (Vibrator) wi6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                lod lodVar = wi6Var.n;
                                if (lodVar != null && lodVar.e.h) {
                                    try {
                                        j = Long.parseLong(wi6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                    z = wi6Var.a;
                                    if (z) {
                                        df dfVar = wi6Var.X;
                                        if (dfVar != null) {
                                            dfVar.dismiss();
                                        }
                                        wi6Var.Y = true;
                                        df dfVar2 = new df(3, null, wi6Var.getParentActivity());
                                        wi6Var.X = dfVar2;
                                        dfVar2.r(500L);
                                        c5d c5dVar = new c5d();
                                        c5dVar.peer = wi6Var.getMessagesController().n1(-j2);
                                        c5dVar.legacy_revoke_permanent = false;
                                        int selectedIndex2 = wi6Var.d.getSelectedIndex();
                                        c5dVar.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            c5dVar.expire_date = wi6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            c5dVar.expire_date = 0;
                                        }
                                        int selectedIndex3 = wi6Var.c.getSelectedIndex();
                                        c5dVar.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            c5dVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            c5dVar.usage_limit = 0;
                                        }
                                        ti6 ti6Var2 = wi6Var.f;
                                        boolean z7 = ti6Var2 != null && ti6Var2.e.h;
                                        c5dVar.request_needed = z7;
                                        if (z7) {
                                            c5dVar.usage_limit = 0;
                                        }
                                        String obj2 = wi6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj2)) {
                                            c5dVar.title = obj2;
                                        }
                                        if (j > 0) {
                                            c5dVar.flags |= 32;
                                            i9c i9cVar = new i9c();
                                            c5dVar.subscription_pricing = i9cVar;
                                            i9cVar.period = wi6Var.getConnectionsManager().isTestBackend() ? e38.W4 : 2592000;
                                            c5dVar.subscription_pricing.amount = j;
                                        }
                                        wi6Var.getConnectionsManager().sendRequest(c5dVar, new RequestDelegate() { // from class: ni6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b2 = b;
                                                final wi6 wi6Var2 = wi6Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        an.h3(new Runnable() { // from class: oi6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                wi6 wi6Var3 = wi6Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        wi6Var3.Y = false;
                                                                        df dfVar3 = wi6Var3.X;
                                                                        if (dfVar3 != null) {
                                                                            dfVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            vi6 vi6Var = wi6Var3.W;
                                                                            if (vi6Var != null) {
                                                                                vi6Var.c(tLObject2);
                                                                            }
                                                                            wi6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        wi6Var3.Y = false;
                                                                        df dfVar4 = wi6Var3.X;
                                                                        if (dfVar4 != null) {
                                                                            dfVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof slc) {
                                                                                wi6Var3.e = ((slc) tLObject2).invite;
                                                                            }
                                                                            vi6 vi6Var2 = wi6Var3.W;
                                                                            if (vi6Var2 != null) {
                                                                                vi6Var2.b(wi6Var3.e, tLObject2);
                                                                            }
                                                                            wi6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        an.h3(new Runnable() { // from class: oi6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                wi6 wi6Var3 = wi6Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        wi6Var3.Y = false;
                                                                        df dfVar3 = wi6Var3.X;
                                                                        if (dfVar3 != null) {
                                                                            dfVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            vi6 vi6Var = wi6Var3.W;
                                                                            if (vi6Var != null) {
                                                                                vi6Var.c(tLObject2);
                                                                            }
                                                                            wi6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        wi6Var3.Y = false;
                                                                        df dfVar4 = wi6Var3.X;
                                                                        if (dfVar4 != null) {
                                                                            dfVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof slc) {
                                                                                wi6Var3.e = ((slc) tLObject2).invite;
                                                                            }
                                                                            vi6 vi6Var2 = wi6Var3.W;
                                                                            if (vi6Var2 != null) {
                                                                                vi6Var2.b(wi6Var3.e, tLObject2);
                                                                            }
                                                                            wi6Var3.finishFragment();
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
                                        df dfVar3 = wi6Var.X;
                                        if (dfVar3 != null) {
                                            dfVar3.dismiss();
                                        }
                                        x4d x4dVar = new x4d();
                                        x4dVar.link = wi6Var.e.link;
                                        x4dVar.revoked = false;
                                        x4dVar.peer = wi6Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = wi6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = wi6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                x4dVar.flags |= 1;
                                                x4dVar.expire_date = wi6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                x4dVar.flags |= 1;
                                                x4dVar.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = wi6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = wi6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                x4dVar.flags |= 2;
                                                x4dVar.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ti6Var = wi6Var.f;
                                            if (z4 != (ti6Var == null && ti6Var.e.h)) {
                                                int i3 = x4dVar.flags;
                                                x4dVar.flags = i3 | 8;
                                                boolean z8 = ti6Var != null && ti6Var.e.h;
                                                x4dVar.request_needed = z8;
                                                if (z8) {
                                                    x4dVar.flags = i3 | 10;
                                                    x4dVar.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = wi6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(wi6Var.e.title, obj)) {
                                                x4dVar.title = obj;
                                                x4dVar.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                wi6Var.Y = true;
                                                df dfVar4 = new df(3, null, wi6Var.getParentActivity());
                                                wi6Var.X = dfVar4;
                                                dfVar4.r(500L);
                                                ConnectionsManager connectionsManager = wi6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(x4dVar, new RequestDelegate() { // from class: ni6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b2 = z9;
                                                        final wi6 wi6Var2 = wi6Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                an.h3(new Runnable() { // from class: oi6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        wi6 wi6Var3 = wi6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                wi6Var3.Y = false;
                                                                                df dfVar32 = wi6Var3.X;
                                                                                if (dfVar32 != null) {
                                                                                    dfVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    vi6 vi6Var = wi6Var3.W;
                                                                                    if (vi6Var != null) {
                                                                                        vi6Var.c(tLObject2);
                                                                                    }
                                                                                    wi6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                wi6Var3.Y = false;
                                                                                df dfVar42 = wi6Var3.X;
                                                                                if (dfVar42 != null) {
                                                                                    dfVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof slc) {
                                                                                        wi6Var3.e = ((slc) tLObject2).invite;
                                                                                    }
                                                                                    vi6 vi6Var2 = wi6Var3.W;
                                                                                    if (vi6Var2 != null) {
                                                                                        vi6Var2.b(wi6Var3.e, tLObject2);
                                                                                    }
                                                                                    wi6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                an.h3(new Runnable() { // from class: oi6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        wi6 wi6Var3 = wi6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                wi6Var3.Y = false;
                                                                                df dfVar32 = wi6Var3.X;
                                                                                if (dfVar32 != null) {
                                                                                    dfVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    vi6 vi6Var = wi6Var3.W;
                                                                                    if (vi6Var != null) {
                                                                                        vi6Var.c(tLObject2);
                                                                                    }
                                                                                    wi6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                wi6Var3.Y = false;
                                                                                df dfVar42 = wi6Var3.X;
                                                                                if (dfVar42 != null) {
                                                                                    dfVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    dl.r0(wi6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof slc) {
                                                                                        wi6Var3.e = ((slc) tLObject2).invite;
                                                                                    }
                                                                                    vi6 vi6Var2 = wi6Var3.W;
                                                                                    if (vi6Var2 != null) {
                                                                                        vi6Var2.b(wi6Var3.e, tLObject2);
                                                                                    }
                                                                                    wi6Var3.finishFragment();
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
                                                wi6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = wi6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                x4dVar.flags |= 2;
                                                x4dVar.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ti6Var = wi6Var.f;
                                            if (z4 != (ti6Var == null && ti6Var.e.h)) {
                                            }
                                            obj = wi6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(wi6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = wi6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    wi6Var.finishFragment();
                    an.x1(wi6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ql6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                wp6 wp6Var = (wp6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        wp6Var.j0();
                        break;
                    }
                } else if (wp6Var.onBackPressed(true)) {
                    wp6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                xu6 xu6Var = (xu6) this.b;
                if (i != 1) {
                    if (i == -1 && xu6Var.onBackPressed(true)) {
                        xu6Var.finishFragment();
                        break;
                    }
                } else {
                    xu6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((av6) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((jx6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                xz6 xz6Var = (xz6) this.b;
                if (i != -1) {
                    if (i == 10) {
                        wz6 wz6Var = xz6Var.V;
                        wz6Var.t1(wz6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!xz6Var.V.E(true)) {
                    xz6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((hx0) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                gk7 gk7Var = (gk7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", gk7Var.b);
                        gk7Var.presentFragment(new elb(bundle));
                        break;
                    }
                } else {
                    gk7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                y08 y08Var = (y08) this.b;
                if (i != 1) {
                    if (i == -1) {
                        y08Var.presentFragment(new w18(new bl3((Object) y08Var, (byte) 23)));
                        break;
                    }
                } else {
                    y08Var.W1(!y08Var.X, false);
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
                                    Object[][] objArr = f78.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((f78) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((f78) this.b).i0();
                                break;
                            }
                        } else {
                            f78 f78Var = (f78) this.b;
                            if (f78Var.c != null) {
                                f78Var.e = "preview benchmark...";
                                Utilities.e.b(new lfe((byte) 29, f78Var, f78Var.d));
                                break;
                            }
                        }
                    } else {
                        f78 f78Var2 = (f78) this.b;
                        f78Var2.d = !f78Var2.d;
                        f78Var2.h0();
                        break;
                    }
                } else {
                    ((f78) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                ga8 ga8Var = (ga8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        ga8Var.q0();
                        break;
                    }
                } else if (ga8Var.onBackPressed(true)) {
                    ga8Var.finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((ja8) this.b).finishFragment();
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
                no8 no8Var = (no8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            no8Var.h0(null);
                            break;
                        }
                    } else if (no8Var.b0 != null) {
                        no8Var.finishFragment(false);
                        no8Var.b0.x0();
                        break;
                    }
                } else {
                    no8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                xo8 xo8Var = (xo8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (xo8Var.c != null && !xo8Var.f) {
                            wo8 wo8Var = xo8Var.d;
                            float f = wo8Var.f - wo8Var.y;
                            float f2 = wo8Var.w;
                            float f3 = f / f2;
                            float f4 = (wo8Var.h - wo8Var.H) / wo8Var.x;
                            float f5 = wo8Var.d / f2;
                            float f6 = wo8Var.e / f2;
                            xo8 xo8Var2 = wo8Var.L;
                            int width = (int) (f3 * xo8Var2.a.getWidth());
                            int height = (int) (f4 * xo8Var2.a.getHeight());
                            int width2 = (int) (f5 * xo8Var2.a.getWidth());
                            int width3 = (int) (f6 * xo8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > xo8Var2.a.getWidth()) {
                                width2 = xo8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > xo8Var2.a.getHeight()) {
                                width3 = xo8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(xo8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                mk4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(xo8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    mk4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == xo8Var.a) {
                                xo8Var.e = true;
                            }
                            xo8Var.c.r(false, bitmap, null);
                            xo8Var.f = true;
                        }
                        xo8Var.finishFragment();
                        break;
                    }
                } else {
                    xo8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                bq8 bq8Var = (bq8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            zp8 zp8Var = bq8Var.w0;
                            if (zp8Var != null) {
                                zp8Var.Q();
                            }
                            bq8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = bq8Var.c0;
                        bq8Var.c0 = !z10;
                        oo9 oo9Var = bq8Var.O;
                        if (z10) {
                            oo9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(50.0f));
                        } else {
                            oo9Var.setPadding(0, 0, 0, an.M(48.0f));
                        }
                        bq8Var.O.I0();
                        bq8Var.Q.g1(0, 0);
                        bq8Var.P.f();
                        break;
                    }
                } else {
                    bq8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((jq8) this.b).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1 && (runnable = ((fu8) this.b).r) != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((sz8) this.b).dismiss();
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
                g09 g09Var = (g09) this.b;
                if (i != -1) {
                    if (i == 1) {
                        g09Var.l0();
                        break;
                    }
                } else if (g09Var.onBackPressed(true)) {
                    g09Var.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((w19) this.b).dismiss();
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
