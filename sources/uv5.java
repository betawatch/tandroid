// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv5 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x08a0  */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        kxb kxbVar;
        boolean z3;
        boolean z4;
        g96 g96Var;
        String obj;
        boolean z5;
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject;
        HashMap hashMap;
        HashMap hashMap2;
        String str;
        int i5;
        String obj2;
        Bitmap bitmap;
        Runnable runnable;
        byte b = 4;
        int i6 = 2;
        int i7 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((bw5) this.b).finishFragment();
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
                final i96 i96Var = (i96) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = i96Var.b;
                        ArrayList arrayList = i96Var.U;
                        ArrayList arrayList2 = i96Var.S;
                        if (!i96Var.Y) {
                            int selectedIndex = i96Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                pm.E3(i96Var.x);
                                Vibrator vibrator = (Vibrator) i96Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                vre vreVar = i96Var.n;
                                if (vreVar != null && vreVar.e.h) {
                                    try {
                                        j = Long.parseLong(i96Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    z = i96Var.a;
                                    if (z) {
                                        bf bfVar = i96Var.X;
                                        if (bfVar != null) {
                                            bfVar.dismiss();
                                        }
                                        i96Var.Y = true;
                                        bf bfVar2 = new bf(3, null, i96Var.getParentActivity());
                                        i96Var.X = bfVar2;
                                        bfVar2.r(500L);
                                        a9e a9eVar = new a9e();
                                        a9eVar.peer = i96Var.getMessagesController().n1(-j2);
                                        a9eVar.legacy_revoke_permanent = false;
                                        int selectedIndex2 = i96Var.d.getSelectedIndex();
                                        a9eVar.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            a9eVar.expire_date = i96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            a9eVar.expire_date = 0;
                                        }
                                        int selectedIndex3 = i96Var.c.getSelectedIndex();
                                        a9eVar.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            a9eVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            a9eVar.usage_limit = 0;
                                        }
                                        g96 g96Var2 = i96Var.f;
                                        boolean z10 = g96Var2 != null && g96Var2.e.h;
                                        a9eVar.request_needed = z10;
                                        if (z10) {
                                            a9eVar.usage_limit = 0;
                                        }
                                        String obj3 = i96Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj3)) {
                                            a9eVar.title = obj3;
                                        }
                                        if (j > 0) {
                                            a9eVar.flags |= 32;
                                            gyc gycVar = new gyc();
                                            a9eVar.subscription_pricing = gycVar;
                                            gycVar.period = i96Var.getConnectionsManager().isTestBackend() ? ws7.W4 : 2592000;
                                            a9eVar.subscription_pricing.amount = j;
                                        }
                                        ConnectionsManager connectionsManager = i96Var.getConnectionsManager();
                                        final boolean z11 = z6 ? 1 : 0;
                                        connectionsManager.sendRequest(a9eVar, new RequestDelegate() { // from class: a96
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final jxb jxbVar) {
                                                byte b2 = z11;
                                                final i96 i96Var2 = i96Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        pm.h3(new Runnable() { // from class: b96
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                jxb jxbVar2 = jxbVar;
                                                                i96 i96Var3 = i96Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        i96Var3.Y = false;
                                                                        bf bfVar3 = i96Var3.X;
                                                                        if (bfVar3 != null) {
                                                                            bfVar3.dismiss();
                                                                        }
                                                                        if (jxbVar2 != null) {
                                                                            sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ej4 ej4Var = i96Var3.W;
                                                                            if (ej4Var != null) {
                                                                                switch (ej4Var.a) {
                                                                                    case 10:
                                                                                        break;
                                                                                    default:
                                                                                        if (tLObject2 instanceof kxb) {
                                                                                            pm.i3(new mj6(ej4Var, tLObject2, (byte) 13), 200L);
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                            i96Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        i96Var3.Y = false;
                                                                        bf bfVar4 = i96Var3.X;
                                                                        if (bfVar4 != null) {
                                                                            bfVar4.dismiss();
                                                                        }
                                                                        if (jxbVar2 != null) {
                                                                            sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof smd) {
                                                                                i96Var3.e = ((smd) tLObject2).invite;
                                                                            }
                                                                            ej4 ej4Var2 = i96Var3.W;
                                                                            if (ej4Var2 != null) {
                                                                                ej4Var2.e2(i96Var3.e, tLObject2);
                                                                            }
                                                                            i96Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        pm.h3(new Runnable() { // from class: b96
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                jxb jxbVar2 = jxbVar;
                                                                i96 i96Var3 = i96Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        i96Var3.Y = false;
                                                                        bf bfVar3 = i96Var3.X;
                                                                        if (bfVar3 != null) {
                                                                            bfVar3.dismiss();
                                                                        }
                                                                        if (jxbVar2 != null) {
                                                                            sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ej4 ej4Var = i96Var3.W;
                                                                            if (ej4Var != null) {
                                                                                switch (ej4Var.a) {
                                                                                    case 10:
                                                                                        break;
                                                                                    default:
                                                                                        if (tLObject2 instanceof kxb) {
                                                                                            pm.i3(new mj6(ej4Var, tLObject2, (byte) 13), 200L);
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                            i96Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        i96Var3.Y = false;
                                                                        bf bfVar4 = i96Var3.X;
                                                                        if (bfVar4 != null) {
                                                                            bfVar4.dismiss();
                                                                        }
                                                                        if (jxbVar2 != null) {
                                                                            sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof smd) {
                                                                                i96Var3.e = ((smd) tLObject2).invite;
                                                                            }
                                                                            ej4 ej4Var2 = i96Var3.W;
                                                                            if (ej4Var2 != null) {
                                                                                ej4Var2.e2(i96Var3.e, tLObject2);
                                                                            }
                                                                            i96Var3.finishFragment();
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
                                        bf bfVar3 = i96Var.X;
                                        if (bfVar3 != null) {
                                            bfVar3.dismiss();
                                        }
                                        v8e v8eVar = new v8e();
                                        v8eVar.link = i96Var.e.link;
                                        v8eVar.revoked = false;
                                        v8eVar.peer = i96Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = i96Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i8 = i96Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i8 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                v8eVar.flags |= 1;
                                                v8eVar.expire_date = i96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i8 != 0) {
                                                v8eVar.flags |= 1;
                                                v8eVar.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = i96Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            kxbVar = i96Var.e;
                                            z3 = z2;
                                            if (kxbVar.usage_limit != intValue) {
                                                v8eVar.flags |= 2;
                                                v8eVar.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = kxbVar.request_needed;
                                            g96Var = i96Var.f;
                                            if (z4 != (g96Var == null && g96Var.e.h)) {
                                                int i9 = v8eVar.flags;
                                                v8eVar.flags = i9 | 8;
                                                boolean z12 = g96Var != null && g96Var.e.h;
                                                v8eVar.request_needed = z12;
                                                if (z12) {
                                                    v8eVar.flags = i9 | 10;
                                                    v8eVar.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = i96Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(i96Var.e.title, obj)) {
                                                v8eVar.title = obj;
                                                v8eVar.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                i96Var.Y = true;
                                                bf bfVar4 = new bf(3, null, i96Var.getParentActivity());
                                                i96Var.X = bfVar4;
                                                bfVar4.r(500L);
                                                ConnectionsManager connectionsManager2 = i96Var.getConnectionsManager();
                                                final boolean z13 = z9 ? 1 : 0;
                                                connectionsManager2.sendRequest(v8eVar, new RequestDelegate() { // from class: a96
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                                                        byte b2 = z13;
                                                        final i96 i96Var2 = i96Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                pm.h3(new Runnable() { // from class: b96
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        jxb jxbVar2 = jxbVar;
                                                                        i96 i96Var3 = i96Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                i96Var3.Y = false;
                                                                                bf bfVar32 = i96Var3.X;
                                                                                if (bfVar32 != null) {
                                                                                    bfVar32.dismiss();
                                                                                }
                                                                                if (jxbVar2 != null) {
                                                                                    sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ej4 ej4Var = i96Var3.W;
                                                                                    if (ej4Var != null) {
                                                                                        switch (ej4Var.a) {
                                                                                            case 10:
                                                                                                break;
                                                                                            default:
                                                                                                if (tLObject2 instanceof kxb) {
                                                                                                    pm.i3(new mj6(ej4Var, tLObject2, (byte) 13), 200L);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                    i96Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                i96Var3.Y = false;
                                                                                bf bfVar42 = i96Var3.X;
                                                                                if (bfVar42 != null) {
                                                                                    bfVar42.dismiss();
                                                                                }
                                                                                if (jxbVar2 != null) {
                                                                                    sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof smd) {
                                                                                        i96Var3.e = ((smd) tLObject2).invite;
                                                                                    }
                                                                                    ej4 ej4Var2 = i96Var3.W;
                                                                                    if (ej4Var2 != null) {
                                                                                        ej4Var2.e2(i96Var3.e, tLObject2);
                                                                                    }
                                                                                    i96Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                pm.h3(new Runnable() { // from class: b96
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        jxb jxbVar2 = jxbVar;
                                                                        i96 i96Var3 = i96Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                i96Var3.Y = false;
                                                                                bf bfVar32 = i96Var3.X;
                                                                                if (bfVar32 != null) {
                                                                                    bfVar32.dismiss();
                                                                                }
                                                                                if (jxbVar2 != null) {
                                                                                    sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ej4 ej4Var = i96Var3.W;
                                                                                    if (ej4Var != null) {
                                                                                        switch (ej4Var.a) {
                                                                                            case 10:
                                                                                                break;
                                                                                            default:
                                                                                                if (tLObject2 instanceof kxb) {
                                                                                                    pm.i3(new mj6(ej4Var, tLObject2, (byte) 13), 200L);
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                    i96Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                i96Var3.Y = false;
                                                                                bf bfVar42 = i96Var3.X;
                                                                                if (bfVar42 != null) {
                                                                                    bfVar42.dismiss();
                                                                                }
                                                                                if (jxbVar2 != null) {
                                                                                    sk.r0(i96Var3, null, jxbVar2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof smd) {
                                                                                        i96Var3.e = ((smd) tLObject2).invite;
                                                                                    }
                                                                                    ej4 ej4Var2 = i96Var3.W;
                                                                                    if (ej4Var2 != null) {
                                                                                        ej4Var2.e2(i96Var3.e, tLObject2);
                                                                                    }
                                                                                    i96Var3.finishFragment();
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
                                                i96Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            kxbVar = i96Var.e;
                                            z3 = z2;
                                            if (kxbVar.usage_limit != 0) {
                                                v8eVar.flags |= 2;
                                                v8eVar.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = kxbVar.request_needed;
                                            g96Var = i96Var.f;
                                            if (z4 != (g96Var == null && g96Var.e.h)) {
                                            }
                                            obj = i96Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(i96Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = i96Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    i96Var.finishFragment();
                    pm.x1(i96Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ac6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                ug6 ug6Var = (ug6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        ug6Var.i0();
                        break;
                    }
                } else if (ug6Var.onBackPressed(true)) {
                    ug6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                vg6 vg6Var = (vg6) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 5) {
                            if (i != 6) {
                                if ((i == 2 || i == 3 || i == 4) && vg6Var.I != null) {
                                    vg6Var.L0();
                                    p55 p55Var = vg6Var.I;
                                    if (i == 3) {
                                        i6 = 1;
                                    } else if (i != 4) {
                                        i6 = 0;
                                    }
                                    p55Var.j(i6);
                                    break;
                                }
                            } else {
                                vg6Var.J0(null);
                                break;
                            }
                        } else {
                            vg6Var.K0(false);
                            break;
                        }
                    } else {
                        try {
                            lyb lybVar = vg6Var.M0.k.media.geo;
                            double d = lybVar.lat;
                            double d2 = lybVar._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return;
                        }
                    }
                } else {
                    vg6Var.finishFragment();
                    break;
                }
                break;
            case 6:
                tl6 tl6Var = (tl6) this.b;
                if (i != 1) {
                    if (i == -1 && tl6Var.onBackPressed(true)) {
                        tl6Var.finishFragment();
                        break;
                    }
                } else {
                    tl6Var.T1();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((wl6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((zn6) this.b).finishFragment();
                    break;
                }
                break;
            case 9:
                jq6 jq6Var = (jq6) this.b;
                if (i != -1) {
                    if (i == 10) {
                        iq6 iq6Var = jq6Var.V;
                        iq6Var.u1(iq6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!jq6Var.V.E(true)) {
                    jq6Var.finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((wv0) this.b).finishFragment();
                    break;
                }
                break;
            case 11:
                da7 da7Var = (da7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", da7Var.b);
                        da7Var.presentFragment(new t4b(bundle));
                        break;
                    }
                } else {
                    da7Var.finishFragment();
                    break;
                }
                break;
            case 12:
                rq7 rq7Var = (rq7) this.b;
                if (i != 1) {
                    if (i == -1) {
                        rq7Var.presentFragment(new pr7(new lh3((Object) rq7Var, (byte) 26)));
                        break;
                    }
                } else {
                    rq7Var.W1(!rq7Var.X, false);
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((NotificationsSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 2) {
                                if (i >= 10) {
                                    Object[][] objArr = yw7.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((yw7) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((yw7) this.b).f0();
                                break;
                            }
                        } else {
                            yw7 yw7Var = (yw7) this.b;
                            if (yw7Var.c != null) {
                                yw7Var.e = "preview benchmark...";
                                Utilities.e.b(new xw7((Object) yw7Var, yw7Var.d, (byte) (z7 ? 1 : 0)));
                                break;
                            }
                        }
                    } else {
                        yw7 yw7Var2 = (yw7) this.b;
                        yw7Var2.d = !yw7Var2.d;
                        yw7Var2.e0();
                        break;
                    }
                } else {
                    ((yw7) this.b).finishFragment();
                    break;
                }
                break;
            case 16:
                xz7 xz7Var = (xz7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        xz7Var.r0();
                        break;
                    }
                } else if (xz7Var.onBackPressed(true)) {
                    xz7Var.finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((zz7) this.b).finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((PasscodeActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((PasskeysActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 20:
                x68 x68Var = (x68) this.b;
                int i10 = x68Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            if (i10 != 5) {
                                if (i10 != 7) {
                                    sr7 sr7Var = new sr7(this, (byte) 15);
                                    nw3 nw3Var = new nw3(this, sr7Var, z8 ? 1 : 0, (byte) 25);
                                    if (i10 == 4) {
                                        if (x68Var.f) {
                                            obj2 = x68Var.h1;
                                        } else if (!x68Var.Y0()) {
                                            obj2 = x68Var.c0[0].getText().toString();
                                        }
                                        x68Var.F1.p(x68Var.I, obj2, null, null, null, null, null, null, null, null, sr7Var, nw3Var);
                                    } else if (i10 == 3) {
                                        if (x68Var.f) {
                                            i5 = ((e) x68Var).currentAccount;
                                            str = zhf.h(i5).f().phone;
                                        } else if (!x68Var.Y0()) {
                                            str = x68Var.c0[1].getText().toString() + x68Var.c0[2].getText().toString();
                                        }
                                        x68Var.F1.p(x68Var.I, str, null, null, null, null, null, null, null, null, sr7Var, nw3Var);
                                    } else if (i10 == 2) {
                                        if (x68Var.s1.isEmpty() && !x68Var.Y0()) {
                                            String str2 = x68Var.a;
                                            if (str2 == null || str2.equals(x68Var.n1())) {
                                                x68Var.finishFragment();
                                                break;
                                            } else {
                                                if (!x68Var.z0) {
                                                    jSONObject = new JSONObject();
                                                    try {
                                                        jSONObject.put("street_line1", x68Var.c0[0].getText().toString());
                                                        jSONObject.put("street_line2", x68Var.c0[1].getText().toString());
                                                        jSONObject.put("post_code", x68Var.c0[2].getText().toString());
                                                        jSONObject.put("city", x68Var.c0[3].getText().toString());
                                                        jSONObject.put("state", x68Var.c0[4].getText().toString());
                                                        jSONObject.put("country_code", x68Var.s);
                                                    } catch (Exception unused) {
                                                    }
                                                    hashMap = x68Var.A1;
                                                    if (hashMap != null) {
                                                        hashMap.clear();
                                                    }
                                                    hashMap2 = x68Var.B1;
                                                    if (hashMap2 != null) {
                                                        hashMap2.clear();
                                                    }
                                                    x68Var.F1.p(x68Var.I, null, jSONObject != null ? jSONObject.toString() : null, x68Var.J, null, x68Var.m1, x68Var.n1, x68Var.o1, null, null, sr7Var, nw3Var);
                                                }
                                                jSONObject = null;
                                                hashMap = x68Var.A1;
                                                if (hashMap != null) {
                                                }
                                                hashMap2 = x68Var.B1;
                                                if (hashMap2 != null) {
                                                }
                                                x68Var.F1.p(x68Var.I, null, jSONObject != null ? jSONObject.toString() : null, x68Var.J, null, x68Var.m1, x68Var.n1, x68Var.o1, null, null, sr7Var, nw3Var);
                                            }
                                        }
                                    } else if (i10 == 1) {
                                        if (!c(sr7Var, nw3Var)) {
                                        }
                                    } else if (i10 == 6) {
                                        pzd pzdVar = new pzd();
                                        pzdVar.purpose = new ewb((byte) 1);
                                        bwb bwbVar = new bwb();
                                        bwbVar.code = x68Var.c0[0].getText().toString();
                                        pzdVar.verification = bwbVar;
                                        i2 = ((e) x68Var).currentAccount;
                                        int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(pzdVar, new gv0((Object) this, (Object) sr7Var, (Object) nw3Var, (Object) pzdVar, (byte) 14));
                                        i3 = ((e) x68Var).currentAccount;
                                        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(i3);
                                        i4 = ((e) x68Var).classGuid;
                                        connectionsManager3.bindRequestToGuid(sendRequest, i4);
                                    }
                                    x68Var.Y1(true, true);
                                    break;
                                } else {
                                    x68Var.N1[x68Var.M1].h(null);
                                    break;
                                }
                            } else {
                                x68Var.M1(false);
                                break;
                            }
                        }
                    } else if (x68Var.getParentActivity() != null) {
                        aa6 aa6Var = new aa6(x68Var.getParentActivity(), null);
                        String M0 = rf6.M0(2131747091, null);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        int indexOf = M0.indexOf(42);
                        int lastIndexOf = M0.lastIndexOf(42);
                        if (indexOf != -1 && lastIndexOf != -1) {
                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                            spannableStringBuilder.setSpan(new lj(this, rf6.M0(2131747089, null), b), indexOf, lastIndexOf - 1, 33);
                        }
                        aa6Var.setText(spannableStringBuilder);
                        aa6Var.setTextSize(1, 16.0f);
                        bwe.G(aa6Var, ave.e5, null);
                        bwe.C(aa6Var, ave.f5, null);
                        aa6Var.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                        aa6Var.setMovementMethod(new lm((byte) 0));
                        bwe.X(aa6Var, ave.d5, null);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                        alertDialog$Builder.n(aa6Var);
                        alertDialog$Builder.a.V = rf6.M0(2131747090, null);
                        alertDialog$Builder.g(rf6.M0(2131751964, null), null);
                        x68Var.showDialog(alertDialog$Builder.a);
                        break;
                    }
                } else if (!x68Var.W0(true)) {
                    if (i10 == 0 || i10 == 5) {
                        x68Var.V0(false);
                    }
                    x68Var.finishFragment();
                    break;
                }
                break;
            case 21:
                m mVar = (m) this.b;
                if (i != -1) {
                    if (i == 1 && !mVar.T0) {
                        if (mVar.y0 != 3) {
                            pm.x1(mVar.getParentActivity().getCurrentFocus());
                        }
                        byte b2 = mVar.y0;
                        if (b2 == 0) {
                            mVar.R0(true);
                            mVar.N0();
                            break;
                        } else if (b2 == 1) {
                            while (true) {
                                h79[] h79VarArr = mVar.h;
                                if (i7 < h79VarArr.length) {
                                    if (h79VarArr[i7].b.f) {
                                        mVar.K0 = mVar.I0.shipping_options.get(i7);
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            mVar.p0();
                            break;
                        } else if (b2 == 2) {
                            mVar.L0();
                            break;
                        } else if (b2 == 3) {
                            mVar.f0();
                            break;
                        } else if (b2 == 6) {
                            mVar.O0(false);
                            break;
                        }
                    }
                } else if (!mVar.T0) {
                    mVar.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((vc8) this.b).dismiss();
                    break;
                }
                break;
            case 23:
                ad8 ad8Var = (ad8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ad8Var.e0(null);
                            break;
                        }
                    } else if (ad8Var.b0 != null) {
                        ad8Var.finishFragment(false);
                        ad8Var.b0.z1();
                        break;
                    }
                } else {
                    ad8Var.finishFragment();
                    break;
                }
                break;
            case 24:
                ld8 ld8Var = (ld8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (ld8Var.c != null && !ld8Var.f) {
                            kd8 kd8Var = ld8Var.d;
                            float f = kd8Var.f - kd8Var.y;
                            float f2 = kd8Var.w;
                            float f3 = f / f2;
                            float f4 = (kd8Var.h - kd8Var.H) / kd8Var.x;
                            float f5 = kd8Var.d / f2;
                            float f6 = kd8Var.e / f2;
                            ld8 ld8Var2 = kd8Var.L;
                            int width = (int) (f3 * ld8Var2.a.getWidth());
                            int height = (int) (f4 * ld8Var2.a.getHeight());
                            int width2 = (int) (f5 * ld8Var2.a.getWidth());
                            int width3 = (int) (f6 * ld8Var2.a.getWidth());
                            int i11 = width < 0 ? 0 : width;
                            int i12 = height < 0 ? 0 : height;
                            if (i11 + width2 > ld8Var2.a.getWidth()) {
                                width2 = ld8Var2.a.getWidth() - i11;
                            }
                            int i13 = width2;
                            if (i12 + width3 > ld8Var2.a.getHeight()) {
                                width3 = ld8Var2.a.getHeight() - i12;
                            }
                            int i14 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(ld8Var2.a, i11, i12, i13, i14, (Matrix) null, false);
                            } catch (Throwable th) {
                                qe4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(ld8Var2.a, i11, i12, i13, i14, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    qe4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == ld8Var.a) {
                                ld8Var.e = true;
                            }
                            ld8Var.c.r(false, bitmap, null);
                            ld8Var.f = true;
                        }
                        ld8Var.finishFragment();
                        break;
                    }
                } else {
                    ld8Var.finishFragment();
                    break;
                }
                break;
            case 25:
                pe8 pe8Var = (pe8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ne8 ne8Var = pe8Var.w0;
                            if (ne8Var != null) {
                                ne8Var.S();
                            }
                            pe8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z14 = pe8Var.c0;
                        pe8Var.c0 = !z14;
                        rb9 rb9Var = pe8Var.O;
                        if (z14) {
                            rb9Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(50.0f));
                        } else {
                            rb9Var.setPadding(0, 0, 0, pm.M(48.0f));
                        }
                        pe8Var.O.I0();
                        pe8Var.Q.g1(0, 0);
                        pe8Var.P.f();
                        break;
                    }
                } else {
                    pe8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((xe8) this.b).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1 && (runnable = ((ri8) this.b).r) != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((do8) this.b).dismiss();
                    break;
                }
                break;
            default:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i15 = PopupNotificationActivity.f0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i16 = PopupNotificationActivity.f0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0309  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(sr7 sr7Var, nw3 nw3Var) {
        ?? r16;
        int i;
        char c;
        ?? r17;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        HashMap hashMap;
        HashMap hashMap2;
        LinearLayout linearLayout;
        char c2;
        int i2;
        char c3;
        boolean z;
        int i3;
        x68 x68Var = (x68) this.b;
        int[] iArr = x68Var.y;
        boolean[] zArr = x68Var.x0;
        char c4 = 0;
        if (!x68Var.s1.isEmpty() || x68Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        m2a m2aVar = null;
        ?? r15 = 1;
        if (x68Var.y0) {
            x68Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    x68Var.c0[i5].setErrorText(rf6.M0(2131746981, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? rf6.D0().S0(x68Var.e0[c4].getText().toString(), r15, r15) : x68Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? rf6.D0().S0(x68Var.e0[r15].getText().toString(), r15, r15) : x68Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? rf6.D0().S0(x68Var.e0[c5].getText().toString(), r15, r15) : x68Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            x68Var.K1(x68Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = rf6.a0("PassportNameCheckAlert", null, 2131747035, objArr);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = a0;
                            bfVar.V = rf6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(rf6.M0(2131751277, null), new wi((Object) this, (Object) S0, (Object) S02, (Object) S03, (Object) sr7Var, (Object) nw3Var, (byte) 4));
                            alertDialog$Builder.g(rf6.M0(2131751258, null), new qi((Object) this, i3, (byte) 18));
                            x68Var.showDialog(bfVar);
                        }
                        z2 = z;
                        i5 = i3 + 1;
                        c4 = c2;
                        r15 = z;
                        c5 = c3;
                        i4 = i2;
                    }
                }
                c2 = c4;
                i2 = i4;
                c3 = c5;
                z = r15;
                i3 = i5;
                i5 = i3 + 1;
                c4 = c2;
                r15 = z;
                c5 = c3;
                i4 = i2;
            }
            boolean z3 = c4;
            i = i4;
            c = c5;
            r17 = r15;
            r16 = z3;
            if (z2) {
                return z3;
            }
        } else {
            r16 = 0;
            i = 3;
            c = 2;
            r17 = 1;
        }
        String str = x68Var.a;
        if (str == null || str.equals(x68Var.n1())) {
            x68Var.finishFragment();
            return r16;
        }
        try {
            if (x68Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(x68Var.w1);
                if (x68Var.I.native_names) {
                    if (x68Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", x68Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", x68Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", x68Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", x68Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", x68Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", x68Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", x68Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", x68Var.c0[r17].getText().toString());
                hashMap3.put("last_name", x68Var.c0[c].getText().toString());
                hashMap3.put("birth_date", x68Var.c0[i].getText().toString());
                hashMap3.put("gender", x68Var.x);
                hashMap3.put("country_code", x68Var.s);
                hashMap3.put("residence_country_code", x68Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new eh7(this, (byte) 10));
                    int size = arrayList.size();
                    for (int i6 = r16; i6 < size; i6++) {
                        String str2 = (String) arrayList.get(i6);
                        jSONObject.put(str2, hashMap3.get(str2));
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            jSONObject = null;
            jSONObject2 = null;
        }
        if (x68Var.J != null) {
            HashMap hashMap4 = new HashMap(x68Var.x1);
            hashMap4.put("document_no", x68Var.c0[7].getText().toString());
            if (iArr[r16] != 0) {
                Locale locale = Locale.US;
                Integer valueOf = Integer.valueOf(iArr[c]);
                Integer valueOf2 = Integer.valueOf(iArr[r17]);
                Integer valueOf3 = Integer.valueOf(iArr[r16]);
                Object[] objArr2 = new Object[i];
                objArr2[r16] = valueOf;
                objArr2[r17] = valueOf2;
                objArr2[c] = valueOf3;
                hashMap4.put("expiry_date", String.format(locale, "%02d.%02d.%d", objArr2));
            } else {
                hashMap4.put("expiry_date", "");
            }
            jSONObject2 = new JSONObject();
            try {
                ArrayList arrayList2 = new ArrayList(hashMap4.keySet());
                Collections.sort(arrayList2, new eh7(this, (byte) 11));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = x68Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = x68Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            a01 a01Var = x68Var.F1;
            duc ducVar = x68Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            duc ducVar2 = x68Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            m2a m2aVar2 = x68Var.n1;
            ArrayList arrayList3 = x68Var.o1;
            m2a m2aVar3 = x68Var.p1;
            linearLayout = x68Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                m2aVar = x68Var.q1;
            }
            a01Var.p(ducVar, null, jSONObject3, ducVar2, jSONObject4, null, m2aVar2, arrayList3, m2aVar3, m2aVar, sr7Var, nw3Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = x68Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = x68Var.B1;
        if (hashMap2 != null) {
        }
        a01 a01Var2 = x68Var.F1;
        duc ducVar3 = x68Var.I;
        if (jSONObject == null) {
        }
        duc ducVar22 = x68Var.J;
        if (jSONObject2 == null) {
        }
        m2a m2aVar22 = x68Var.n1;
        ArrayList arrayList32 = x68Var.o1;
        m2a m2aVar32 = x68Var.p1;
        linearLayout = x68Var.j0;
        if (linearLayout != null) {
            m2aVar = x68Var.q1;
        }
        a01Var2.p(ducVar3, null, jSONObject3, ducVar22, jSONObject4, null, m2aVar22, arrayList32, m2aVar32, m2aVar, sr7Var, nw3Var);
        return r17;
    }
}
