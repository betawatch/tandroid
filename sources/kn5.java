// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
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
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kn5 extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kn5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void d(int i) {
        Bitmap bitmap;
        ta8 ta8Var = (ta8) this.b;
        if (i == -1) {
            ta8Var.finishFragment();
            return;
        }
        if (i == 1) {
            if (ta8Var.c != null && !ta8Var.f) {
                sa8 sa8Var = ta8Var.d;
                float f = sa8Var.f - sa8Var.y;
                float f2 = sa8Var.w;
                float f3 = (sa8Var.h - sa8Var.H) / sa8Var.x;
                float f4 = sa8Var.d / f2;
                float f5 = sa8Var.e / f2;
                ta8 ta8Var2 = sa8Var.L;
                int width = (int) ((f / f2) * ta8Var2.a.getWidth());
                int height = (int) (f3 * ta8Var2.a.getHeight());
                int width2 = (int) (f4 * ta8Var2.a.getWidth());
                int width3 = (int) (f5 * ta8Var2.a.getWidth());
                int i2 = width < 0 ? 0 : width;
                int i3 = height < 0 ? 0 : height;
                if (i2 + width2 > ta8Var2.a.getWidth()) {
                    width2 = ta8Var2.a.getWidth() - i2;
                }
                int i4 = width2;
                if (i3 + width3 > ta8Var2.a.getHeight()) {
                    width3 = ta8Var2.a.getHeight() - i3;
                }
                int i5 = width3;
                try {
                    bitmap = Bitmap.createBitmap(ta8Var2.a, i2, i3, i4, i5, (Matrix) null, false);
                } catch (Throwable th) {
                    xc4.g(th, true);
                    System.gc();
                    try {
                        bitmap = Bitmap.createBitmap(ta8Var2.a, i2, i3, i4, i5, (Matrix) null, false);
                    } catch (Throwable th2) {
                        xc4.g(th2, true);
                        bitmap = null;
                    }
                }
                if (bitmap == ta8Var.a) {
                    ta8Var.e = true;
                }
                ta8Var.c.r(false, bitmap, null);
                ta8Var.f = true;
            }
            ta8Var.finishFragment();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:311:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0a93  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0ae5  */
    @Override // e6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        cvb cvbVar;
        boolean z3;
        c76 c76Var;
        String obj;
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject;
        HashMap hashMap;
        HashMap hashMap2;
        String str;
        int i5;
        String obj2;
        Runnable runnable;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte b = 4;
        int i13 = 2;
        int i14 = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((ln5) this.b).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((zt5) this.b).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((LanguageSelectActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 3:
                final f76 f76Var = (f76) this.b;
                if (i == -1) {
                    f76Var.finishFragment();
                    pm.x1(f76Var.J);
                    break;
                } else if (i == 1) {
                    long j2 = f76Var.b;
                    ArrayList arrayList = f76Var.U;
                    ArrayList arrayList2 = f76Var.S;
                    if (!f76Var.Y) {
                        int selectedIndex = f76Var.d.getSelectedIndex();
                        if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                            pm.E3(f76Var.x);
                            Vibrator vibrator = (Vibrator) f76Var.x.getContext().getSystemService("vibrator");
                            if (vibrator != null) {
                                vibrator.vibrate(200L);
                                break;
                            }
                        } else {
                            ase aseVar = f76Var.n;
                            if (aseVar != null && aseVar.e.h) {
                                try {
                                    j = Long.parseLong(f76Var.r.d.getText().toString());
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                z = f76Var.a;
                                if (z) {
                                    bf bfVar = f76Var.X;
                                    if (bfVar != null) {
                                        bfVar.dismiss();
                                    }
                                    f76Var.Y = true;
                                    bf bfVar2 = new bf(3, null, f76Var.getParentActivity());
                                    f76Var.X = bfVar2;
                                    bfVar2.r(500L);
                                    f9e f9eVar = new f9e();
                                    f9eVar.peer = f76Var.getMessagesController().n1(-j2);
                                    f9eVar.legacy_revoke_permanent = false;
                                    int selectedIndex2 = f76Var.d.getSelectedIndex();
                                    f9eVar.flags |= 1;
                                    if (selectedIndex2 < arrayList2.size()) {
                                        f9eVar.expire_date = f76Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                    } else {
                                        f9eVar.expire_date = 0;
                                    }
                                    int selectedIndex3 = f76Var.c.getSelectedIndex();
                                    f9eVar.flags |= 2;
                                    if (selectedIndex3 < arrayList.size()) {
                                        f9eVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                    } else {
                                        f9eVar.usage_limit = 0;
                                    }
                                    c76 c76Var2 = f76Var.f;
                                    boolean z4 = c76Var2 != null && c76Var2.e.h;
                                    f9eVar.request_needed = z4;
                                    if (z4) {
                                        f9eVar.usage_limit = 0;
                                    }
                                    String obj3 = f76Var.O.getText().toString();
                                    if (!TextUtils.isEmpty(obj3)) {
                                        f9eVar.title = obj3;
                                    }
                                    if (j > 0) {
                                        jyc jycVar = new jyc();
                                        f9eVar.subscription_pricing = jycVar;
                                        jycVar.period = f76Var.getConnectionsManager().isTestBackend() ? jq7.W4 : 2592000;
                                        f9eVar.subscription_pricing.amount = j;
                                    }
                                    final byte b2 = 0;
                                    f76Var.getConnectionsManager().sendRequest(f9eVar, new RequestDelegate() { // from class: w66
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(final TLObject tLObject, final bvb bvbVar) {
                                            byte b3 = b2;
                                            final f76 f76Var2 = f76Var;
                                            switch (b3) {
                                                case 0:
                                                    final byte b4 = 0;
                                                    pm.h3(new Runnable() { // from class: x66
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b5 = b4;
                                                            TLObject tLObject2 = tLObject;
                                                            bvb bvbVar2 = bvbVar;
                                                            f76 f76Var3 = f76Var2;
                                                            switch (b5) {
                                                                case 0:
                                                                    f76Var3.Y = false;
                                                                    bf bfVar3 = f76Var3.X;
                                                                    if (bfVar3 != null) {
                                                                        bfVar3.dismiss();
                                                                    }
                                                                    if (bvbVar2 != null) {
                                                                        sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                        break;
                                                                    } else {
                                                                        e76 e76Var = f76Var3.W;
                                                                        if (e76Var != null) {
                                                                            e76Var.Y(tLObject2);
                                                                        }
                                                                        f76Var3.finishFragment();
                                                                        break;
                                                                    }
                                                                default:
                                                                    f76Var3.Y = false;
                                                                    bf bfVar4 = f76Var3.X;
                                                                    if (bfVar4 != null) {
                                                                        bfVar4.dismiss();
                                                                    }
                                                                    if (bvbVar2 != null) {
                                                                        sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                        break;
                                                                    } else {
                                                                        if (tLObject2 instanceof xmd) {
                                                                            f76Var3.e = ((xmd) tLObject2).invite;
                                                                        }
                                                                        e76 e76Var2 = f76Var3.W;
                                                                        if (e76Var2 != null) {
                                                                            e76Var2.N(f76Var3.e, tLObject2);
                                                                        }
                                                                        f76Var3.finishFragment();
                                                                        break;
                                                                    }
                                                            }
                                                        }
                                                    });
                                                    break;
                                                default:
                                                    final byte b5 = 1;
                                                    pm.h3(new Runnable() { // from class: x66
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b52 = b5;
                                                            TLObject tLObject2 = tLObject;
                                                            bvb bvbVar2 = bvbVar;
                                                            f76 f76Var3 = f76Var2;
                                                            switch (b52) {
                                                                case 0:
                                                                    f76Var3.Y = false;
                                                                    bf bfVar3 = f76Var3.X;
                                                                    if (bfVar3 != null) {
                                                                        bfVar3.dismiss();
                                                                    }
                                                                    if (bvbVar2 != null) {
                                                                        sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                        break;
                                                                    } else {
                                                                        e76 e76Var = f76Var3.W;
                                                                        if (e76Var != null) {
                                                                            e76Var.Y(tLObject2);
                                                                        }
                                                                        f76Var3.finishFragment();
                                                                        break;
                                                                    }
                                                                default:
                                                                    f76Var3.Y = false;
                                                                    bf bfVar4 = f76Var3.X;
                                                                    if (bfVar4 != null) {
                                                                        bfVar4.dismiss();
                                                                    }
                                                                    if (bvbVar2 != null) {
                                                                        sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                        break;
                                                                    } else {
                                                                        if (tLObject2 instanceof xmd) {
                                                                            f76Var3.e = ((xmd) tLObject2).invite;
                                                                        }
                                                                        e76 e76Var2 = f76Var3.W;
                                                                        if (e76Var2 != null) {
                                                                            e76Var2.N(f76Var3.e, tLObject2);
                                                                        }
                                                                        f76Var3.finishFragment();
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
                                    bf bfVar3 = f76Var.X;
                                    if (bfVar3 != null) {
                                        bfVar3.dismiss();
                                    }
                                    a9e a9eVar = new a9e();
                                    a9eVar.link = f76Var.e.link;
                                    a9eVar.revoked = false;
                                    a9eVar.peer = f76Var.getMessagesController().n1(-j2);
                                    int selectedIndex4 = f76Var.d.getSelectedIndex();
                                    int size = arrayList2.size();
                                    int i15 = f76Var.Z;
                                    if (selectedIndex4 < size) {
                                        if (i15 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                            a9eVar.flags |= 1;
                                            a9eVar.expire_date = f76Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                            z2 = true;
                                        }
                                        z2 = false;
                                    } else {
                                        if (i15 != 0) {
                                            a9eVar.flags |= 1;
                                            a9eVar.expire_date = 0;
                                            z2 = true;
                                        }
                                        z2 = false;
                                    }
                                    int selectedIndex5 = f76Var.c.getSelectedIndex();
                                    if (selectedIndex5 < arrayList.size()) {
                                        int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                        cvbVar = f76Var.e;
                                        if (cvbVar.usage_limit != intValue) {
                                            a9eVar.flags |= 2;
                                            a9eVar.usage_limit = intValue;
                                            z2 = true;
                                        }
                                        z3 = cvbVar.request_needed;
                                        c76Var = f76Var.f;
                                        if (z3 != (c76Var == null && c76Var.e.h)) {
                                            int i16 = a9eVar.flags;
                                            a9eVar.flags = i16 | 8;
                                            boolean z5 = c76Var != null && c76Var.e.h;
                                            a9eVar.request_needed = z5;
                                            if (z5) {
                                                a9eVar.flags = i16 | 10;
                                                a9eVar.usage_limit = 0;
                                            }
                                            z2 = true;
                                        }
                                        obj = f76Var.O.getText().toString();
                                        if (!TextUtils.equals(f76Var.e.title, obj)) {
                                            a9eVar.title = obj;
                                            z2 = true;
                                        }
                                        if (z2) {
                                            f76Var.finishFragment();
                                            break;
                                        } else {
                                            f76Var.Y = true;
                                            bf bfVar4 = new bf(3, null, f76Var.getParentActivity());
                                            f76Var.X = bfVar4;
                                            bfVar4.r(500L);
                                            ConnectionsManager connectionsManager = f76Var.getConnectionsManager();
                                            final char c2 = c == true ? 1 : 0;
                                            connectionsManager.sendRequest(a9eVar, new RequestDelegate() { // from class: w66
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(final TLObject tLObject, final bvb bvbVar) {
                                                    byte b3 = c2;
                                                    final f76 f76Var2 = f76Var;
                                                    switch (b3) {
                                                        case 0:
                                                            final byte b4 = 0;
                                                            pm.h3(new Runnable() { // from class: x66
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b4;
                                                                    TLObject tLObject2 = tLObject;
                                                                    bvb bvbVar2 = bvbVar;
                                                                    f76 f76Var3 = f76Var2;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            f76Var3.Y = false;
                                                                            bf bfVar32 = f76Var3.X;
                                                                            if (bfVar32 != null) {
                                                                                bfVar32.dismiss();
                                                                            }
                                                                            if (bvbVar2 != null) {
                                                                                sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                                break;
                                                                            } else {
                                                                                e76 e76Var = f76Var3.W;
                                                                                if (e76Var != null) {
                                                                                    e76Var.Y(tLObject2);
                                                                                }
                                                                                f76Var3.finishFragment();
                                                                                break;
                                                                            }
                                                                        default:
                                                                            f76Var3.Y = false;
                                                                            bf bfVar42 = f76Var3.X;
                                                                            if (bfVar42 != null) {
                                                                                bfVar42.dismiss();
                                                                            }
                                                                            if (bvbVar2 != null) {
                                                                                sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                                break;
                                                                            } else {
                                                                                if (tLObject2 instanceof xmd) {
                                                                                    f76Var3.e = ((xmd) tLObject2).invite;
                                                                                }
                                                                                e76 e76Var2 = f76Var3.W;
                                                                                if (e76Var2 != null) {
                                                                                    e76Var2.N(f76Var3.e, tLObject2);
                                                                                }
                                                                                f76Var3.finishFragment();
                                                                                break;
                                                                            }
                                                                    }
                                                                }
                                                            });
                                                            break;
                                                        default:
                                                            final byte b5 = 1;
                                                            pm.h3(new Runnable() { // from class: x66
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b52 = b5;
                                                                    TLObject tLObject2 = tLObject;
                                                                    bvb bvbVar2 = bvbVar;
                                                                    f76 f76Var3 = f76Var2;
                                                                    switch (b52) {
                                                                        case 0:
                                                                            f76Var3.Y = false;
                                                                            bf bfVar32 = f76Var3.X;
                                                                            if (bfVar32 != null) {
                                                                                bfVar32.dismiss();
                                                                            }
                                                                            if (bvbVar2 != null) {
                                                                                sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                                break;
                                                                            } else {
                                                                                e76 e76Var = f76Var3.W;
                                                                                if (e76Var != null) {
                                                                                    e76Var.Y(tLObject2);
                                                                                }
                                                                                f76Var3.finishFragment();
                                                                                break;
                                                                            }
                                                                        default:
                                                                            f76Var3.Y = false;
                                                                            bf bfVar42 = f76Var3.X;
                                                                            if (bfVar42 != null) {
                                                                                bfVar42.dismiss();
                                                                            }
                                                                            if (bvbVar2 != null) {
                                                                                sk.r0(f76Var3, null, bvbVar2.text, null);
                                                                                break;
                                                                            } else {
                                                                                if (tLObject2 instanceof xmd) {
                                                                                    f76Var3.e = ((xmd) tLObject2).invite;
                                                                                }
                                                                                e76 e76Var2 = f76Var3.W;
                                                                                if (e76Var2 != null) {
                                                                                    e76Var2.N(f76Var3.e, tLObject2);
                                                                                }
                                                                                f76Var3.finishFragment();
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
                                        }
                                    } else {
                                        cvbVar = f76Var.e;
                                        if (cvbVar.usage_limit != 0) {
                                            a9eVar.flags |= 2;
                                            a9eVar.usage_limit = 0;
                                            z2 = true;
                                        }
                                        z3 = cvbVar.request_needed;
                                        c76Var = f76Var.f;
                                        if (z3 != (c76Var == null && c76Var.e.h)) {
                                        }
                                        obj = f76Var.O.getText().toString();
                                        if (!TextUtils.equals(f76Var.e.title, obj)) {
                                        }
                                        if (z2) {
                                        }
                                    }
                                }
                            }
                            j = 0;
                            z = f76Var.a;
                            if (z) {
                            }
                        }
                    }
                }
                break;
            case 4:
                if (i == -1) {
                    ((x96) this.b).finishFragment();
                    break;
                }
                break;
            case 5:
                pe6 pe6Var = (pe6) this.b;
                if (i == -1) {
                    if (pe6Var.onBackPressed(true)) {
                        pe6Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    pe6Var.h0();
                    break;
                }
                break;
            case 6:
                qe6 qe6Var = (qe6) this.b;
                if (i == -1) {
                    qe6Var.finishFragment();
                    break;
                } else if (i == 1) {
                    try {
                        dwb dwbVar = qe6Var.M0.k.media.geo;
                        double d = dwbVar.lat;
                        double d2 = dwbVar._long;
                        qe6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                        break;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                } else if (i == 5) {
                    qe6Var.K0(false);
                    break;
                } else if (i == 6) {
                    qe6Var.J0(null);
                    break;
                } else if ((i == 2 || i == 3 || i == 4) && qe6Var.I != null) {
                    qe6Var.L0();
                    t35 t35Var = qe6Var.I;
                    if (i == 3) {
                        i13 = 1;
                    } else if (i != 4) {
                        i13 = 0;
                    }
                    t35Var.j(i13);
                    break;
                }
                break;
            case 7:
                pj6 pj6Var = (pj6) this.b;
                if (i == 1) {
                    pj6Var.T1();
                    break;
                } else if (i == -1 && pj6Var.onBackPressed(true)) {
                    pj6Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((sj6) this.b).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((ul6) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                do6 do6Var = (do6) this.b;
                if (i == -1) {
                    if (!do6Var.V.E(true)) {
                        do6Var.finishFragment();
                        break;
                    }
                } else if (i == 10) {
                    co6 co6Var = do6Var.V;
                    co6Var.u1(co6Var.getClosestTab(), false);
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((sv0) this.b).finishFragment();
                    break;
                }
                break;
            case 12:
                o77 o77Var = (o77) this.b;
                if (i == -1) {
                    o77Var.finishFragment();
                    break;
                } else if (i == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", o77Var.b);
                    o77Var.presentFragment(new tza(bundle));
                    break;
                }
                break;
            case 13:
                eo7 eo7Var = (eo7) this.b;
                if (i == 1) {
                    eo7Var.W1(!eo7Var.X, false);
                    break;
                } else if (i == -1) {
                    eo7Var.presentFragment(new cp7(new se3((Object) eo7Var, (byte) 28)));
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((NotificationsSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((iu7) this.b).finishFragment();
                    break;
                } else if (i == 1) {
                    iu7 iu7Var = (iu7) this.b;
                    iu7Var.d = !iu7Var.d;
                    iu7Var.e0();
                    break;
                } else if (i == 3) {
                    iu7 iu7Var2 = (iu7) this.b;
                    if (iu7Var2.c != null) {
                        iu7Var2.e = "preview benchmark...";
                        Utilities.e.b(new hu7((Object) iu7Var2, iu7Var2.d, (byte) 0));
                        break;
                    }
                } else if (i == 2) {
                    ((iu7) this.b).g0();
                    break;
                } else if (i >= 10) {
                    Object[][] objArr = iu7.r;
                    if (i < 18) {
                        Object[] objArr2 = objArr[i - 10];
                        ((iu7) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                        break;
                    }
                }
                break;
            case 17:
                hx7 hx7Var = (hx7) this.b;
                if (i == -1) {
                    if (hx7Var.onBackPressed(true)) {
                        hx7Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    hx7Var.s0();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((jx7) this.b).finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((PasscodeActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((PasskeysActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 21:
                i48 i48Var = (i48) this.b;
                int i17 = i48Var.b;
                if (i == -1) {
                    if (!i48Var.W0(true)) {
                        if (i17 == 0 || i17 == 5) {
                            i48Var.V0(false);
                        }
                        i48Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    if (i48Var.getParentActivity() != null) {
                        x76 x76Var = new x76(i48Var.getParentActivity(), null);
                        String M0 = md6.M0(2131747091, null);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                        int indexOf = M0.indexOf(42);
                        int lastIndexOf = M0.lastIndexOf(42);
                        if (indexOf != -1 && lastIndexOf != -1) {
                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                            spannableStringBuilder.setSpan(new lj(this, md6.M0(2131747089, null), b), indexOf, lastIndexOf - 1, 33);
                        }
                        x76Var.setText(spannableStringBuilder);
                        x76Var.setTextSize(1, 16.0f);
                        fwe.G(x76Var, eve.e5, null);
                        fwe.C(x76Var, eve.f5, null);
                        x76Var.setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
                        x76Var.setMovementMethod(new lm((byte) 0));
                        fwe.X(x76Var, eve.d5, null);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                        alertDialog$Builder.n(x76Var);
                        alertDialog$Builder.a.V = md6.M0(2131747090, null);
                        alertDialog$Builder.g(md6.M0(2131751964, null), null);
                        i48Var.showDialog(alertDialog$Builder.a);
                        break;
                    }
                } else if (i == 2) {
                    if (i17 == 5) {
                        i48Var.M1(false);
                        break;
                    } else if (i17 == 7) {
                        i48Var.N1[i48Var.M1].h(null);
                        break;
                    } else {
                        xp7 xp7Var = new xp7(this, (byte) 14);
                        u38 u38Var = new u38(this, xp7Var, (byte) 0);
                        if (i17 == 4) {
                            if (i48Var.f) {
                                obj2 = i48Var.h1;
                            } else if (!i48Var.Y0()) {
                                obj2 = i48Var.c0[0].getText().toString();
                            }
                            i48Var.F1.p(i48Var.I, obj2, null, null, null, null, null, null, null, null, xp7Var, u38Var);
                        } else if (i17 == 3) {
                            if (i48Var.f) {
                                i5 = ((e) i48Var).currentAccount;
                                str = yhf.h(i5).f().phone;
                            } else if (!i48Var.Y0()) {
                                str = i48Var.c0[1].getText().toString() + i48Var.c0[2].getText().toString();
                            }
                            i48Var.F1.p(i48Var.I, str, null, null, null, null, null, null, null, null, xp7Var, u38Var);
                        } else if (i17 == 2) {
                            if (i48Var.s1.isEmpty() && !i48Var.Y0()) {
                                String str2 = i48Var.a;
                                if (str2 == null || str2.equals(i48Var.n1())) {
                                    i48Var.finishFragment();
                                    break;
                                } else {
                                    if (!i48Var.z0) {
                                        jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("street_line1", i48Var.c0[0].getText().toString());
                                            jSONObject.put("street_line2", i48Var.c0[1].getText().toString());
                                            jSONObject.put("post_code", i48Var.c0[2].getText().toString());
                                            jSONObject.put("city", i48Var.c0[3].getText().toString());
                                            jSONObject.put("state", i48Var.c0[4].getText().toString());
                                            jSONObject.put("country_code", i48Var.s);
                                        } catch (Exception unused) {
                                        }
                                        hashMap = i48Var.A1;
                                        if (hashMap != null) {
                                            hashMap.clear();
                                        }
                                        hashMap2 = i48Var.B1;
                                        if (hashMap2 != null) {
                                            hashMap2.clear();
                                        }
                                        i48Var.F1.p(i48Var.I, null, jSONObject != null ? jSONObject.toString() : null, i48Var.J, null, i48Var.m1, i48Var.n1, i48Var.o1, null, null, xp7Var, u38Var);
                                    }
                                    jSONObject = null;
                                    hashMap = i48Var.A1;
                                    if (hashMap != null) {
                                    }
                                    hashMap2 = i48Var.B1;
                                    if (hashMap2 != null) {
                                    }
                                    i48Var.F1.p(i48Var.I, null, jSONObject != null ? jSONObject.toString() : null, i48Var.J, null, i48Var.m1, i48Var.n1, i48Var.o1, null, null, xp7Var, u38Var);
                                }
                            }
                        } else if (i17 == 1) {
                            if (!c(xp7Var, u38Var)) {
                            }
                        } else if (i17 == 6) {
                            uzd uzdVar = new uzd();
                            uzdVar.purpose = new ktb((byte) 1);
                            htb htbVar = new htb();
                            htbVar.code = i48Var.c0[0].getText().toString();
                            uzdVar.verification = htbVar;
                            i2 = ((e) i48Var).currentAccount;
                            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(uzdVar, new cv0((Object) this, (Object) xp7Var, (Object) u38Var, (Object) uzdVar, (byte) 13));
                            i3 = ((e) i48Var).currentAccount;
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            i4 = ((e) i48Var).classGuid;
                            connectionsManager2.bindRequestToGuid(sendRequest, i4);
                        }
                        i48Var.Y1(true, true);
                        break;
                    }
                }
                break;
            case 22:
                m mVar = (m) this.b;
                if (i == -1) {
                    if (!mVar.T0) {
                        mVar.finishFragment();
                        break;
                    }
                } else if (i == 1 && !mVar.T0) {
                    if (mVar.y0 != 3) {
                        pm.x1(mVar.getParentActivity().getCurrentFocus());
                    }
                    byte b3 = mVar.y0;
                    if (b3 != 0) {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 == 6) {
                                        mVar.O0(false);
                                        break;
                                    }
                                } else {
                                    mVar.g0();
                                    break;
                                }
                            } else {
                                mVar.L0();
                                break;
                            }
                        } else {
                            int i18 = 0;
                            while (true) {
                                t39[] t39VarArr = mVar.h;
                                if (i18 < t39VarArr.length) {
                                    if (t39VarArr[i18].b.f) {
                                        mVar.K0 = mVar.I0.shipping_options.get(i18);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                            mVar.p0();
                            break;
                        }
                    } else {
                        mVar.R0(true);
                        mVar.N0();
                        break;
                    }
                }
                break;
            case 23:
                if (i == -1) {
                    ((ea8) this.b).dismiss();
                    break;
                }
                break;
            case 24:
                ja8 ja8Var = (ja8) this.b;
                if (i == -1) {
                    ja8Var.finishFragment();
                    break;
                } else if (i == 1) {
                    if (ja8Var.b0 != null) {
                        ja8Var.finishFragment(false);
                        ja8Var.b0.k0();
                        break;
                    }
                } else if (i == 2) {
                    ja8Var.e0(null);
                    break;
                }
                break;
            case 25:
                d(i);
                break;
            case 26:
                wb8 wb8Var = (wb8) this.b;
                if (i == -1) {
                    wb8Var.finishFragment();
                    break;
                } else if (i == 1) {
                    boolean z6 = wb8Var.c0;
                    wb8Var.c0 = !z6;
                    a89 a89Var = wb8Var.O;
                    if (z6) {
                        a89Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(50.0f));
                    } else {
                        a89Var.setPadding(0, 0, 0, pm.M(48.0f));
                    }
                    wb8Var.O.I0();
                    wb8Var.Q.g1(0, 0);
                    wb8Var.P.f();
                    break;
                } else if (i == 2) {
                    ub8 ub8Var = wb8Var.w0;
                    if (ub8Var != null) {
                        ub8Var.t();
                    }
                    wb8Var.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ec8) this.b).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1 && (runnable = ((xf8) this.b).r) != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            default:
                gk8 gk8Var = (gk8) this.b;
                boolean[] zArr = gk8Var.x;
                CharSequence[] charSequenceArr = gk8Var.w;
                ku1 ku1Var = gk8Var.f;
                if (i == -1) {
                    if (gk8Var.r0(true)) {
                        gk8Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    if (gk8Var.h0) {
                        CharSequence[] charSequenceArr2 = {s62.n0(gk8Var.I)};
                        i10 = ((e) gk8Var).currentAccount;
                        ArrayList<wcc> Z = ut6.e0(i10).Z(charSequenceArr2, true, true);
                        CharSequence charSequence = charSequenceArr2[0];
                        int size2 = Z.size();
                        for (int i19 = 0; i19 < size2; i19++) {
                            wcc wccVar = Z.get(i19);
                            if (wccVar.offset + wccVar.length > charSequence.length()) {
                                wccVar.length = charSequence.length() - wccVar.offset;
                            }
                        }
                        efc efcVar = new efc();
                        u1d u1dVar = new u1d();
                        efcVar.todo = u1dVar;
                        u1dVar.others_can_append = gk8Var.L;
                        u1dVar.others_can_complete = gk8Var.N;
                        u1dVar.title = new h1d();
                        efcVar.todo.title.text = charSequence.toString();
                        efcVar.todo.title.entities = Z;
                        if (gk8Var.r != null) {
                            int i20 = 0;
                            i11 = 0;
                            while (true) {
                                int[] iArr = gk8Var.r;
                                if (i20 < iArr.length) {
                                    i11 = Math.max(i11, iArr[i20]);
                                    i20++;
                                }
                            }
                        } else {
                            i11 = 0;
                        }
                        for (int i21 = 0; i21 < charSequenceArr.length; i21++) {
                            if (!TextUtils.isEmpty(s62.n0(charSequenceArr[i21]))) {
                                CharSequence[] charSequenceArr3 = {s62.n0(charSequenceArr[i21])};
                                i12 = ((e) gk8Var).currentAccount;
                                ArrayList<wcc> Z2 = ut6.e0(i12).Z(charSequenceArr3, true, true);
                                CharSequence charSequence2 = charSequenceArr3[0];
                                int size3 = Z2.size();
                                for (int i22 = 0; i22 < size3; i22++) {
                                    wcc wccVar2 = Z2.get(i22);
                                    if (wccVar2.offset + wccVar2.length > charSequence2.length()) {
                                        wccVar2.length = charSequence2.length() - wccVar2.offset;
                                    }
                                }
                                t1d t1dVar = new t1d();
                                h1d h1dVar = new h1d();
                                t1dVar.title = h1dVar;
                                h1dVar.text = charSequence2.toString();
                                t1dVar.title.entities = Z2;
                                int[] iArr2 = gk8Var.r;
                                if (iArr2 == null || i21 >= iArr2.length) {
                                    i11++;
                                    t1dVar.id = i11;
                                } else {
                                    t1dVar.id = iArr2[i21];
                                }
                                efcVar.todo.list.add(t1dVar);
                            }
                        }
                        if (ku1Var.f8()) {
                            sk.J(ku1Var.getParentActivity(), ku1Var.a(), new n78((Object) this, (Object) efcVar, (byte) 11));
                            break;
                        } else {
                            gk8Var.i0.a(efcVar);
                            gk8Var.finishFragment();
                            break;
                        }
                    } else if (!gk8Var.P || gk8Var.a.getAlpha() == 1.0f) {
                        CharSequence[] charSequenceArr4 = {s62.n0(gk8Var.I)};
                        i6 = ((e) gk8Var).currentAccount;
                        ArrayList<wcc> Z3 = ut6.e0(i6).Z(charSequenceArr4, true, true);
                        CharSequence charSequence3 = charSequenceArr4[0];
                        int size4 = Z3.size();
                        for (int i23 = 0; i23 < size4; i23++) {
                            wcc wccVar3 = Z3.get(i23);
                            if (wccVar3.offset + wccVar3.length > charSequence3.length()) {
                                wccVar3.length = charSequence3.length() - wccVar3.offset;
                            }
                        }
                        bfc bfcVar = new bfc();
                        poc pocVar = new poc();
                        bfcVar.poll = pocVar;
                        pocVar.multiple_choice = gk8Var.O;
                        pocVar.quiz = gk8Var.P;
                        pocVar.public_voters = !gk8Var.K;
                        pocVar.question = new h1d();
                        bfcVar.poll.question.text = charSequence3.toString();
                        bfcVar.poll.question.entities = Z3;
                        ArrayList arrayList3 = new ArrayList(gk8Var.n);
                        int i24 = 0;
                        while (i24 < charSequenceArr.length) {
                            if (TextUtils.isEmpty(s62.n0(charSequenceArr[i24]))) {
                                i9 = i14;
                            } else {
                                CharSequence[] charSequenceArr5 = new CharSequence[1];
                                charSequenceArr5[i14] = s62.n0(charSequenceArr[i24]);
                                i8 = ((e) gk8Var).currentAccount;
                                ArrayList<wcc> Z4 = ut6.e0(i8).Z(charSequenceArr5, true, true);
                                CharSequence charSequence4 = charSequenceArr5[i14];
                                int size5 = Z4.size();
                                int i25 = i14;
                                while (i25 < size5) {
                                    wcc wccVar4 = Z4.get(i25);
                                    int i26 = i14;
                                    if (wccVar4.offset + wccVar4.length > charSequence4.length()) {
                                        wccVar4.length = charSequence4.length() - wccVar4.offset;
                                    }
                                    i25++;
                                    i14 = i26;
                                }
                                i9 = i14;
                                goc gocVar = new goc();
                                h1d h1dVar2 = new h1d();
                                gocVar.text = h1dVar2;
                                h1dVar2.text = charSequence4.toString();
                                gocVar.text.entities = Z4;
                                byte[] bArr = new byte[1];
                                gocVar.option = bArr;
                                bArr[i9] = (byte) (bfcVar.poll.answers.size() + 48);
                                if ((gk8Var.O || gk8Var.P) && zArr[i24]) {
                                    arrayList3.add(Integer.valueOf(bfcVar.poll.answers.size()));
                                }
                                bfcVar.poll.answers.add(gocVar);
                            }
                            i24++;
                            i14 = i9;
                        }
                        int i27 = i14;
                        bfcVar.results = new joc();
                        CharSequence n0 = s62.n0(gk8Var.J);
                        if (n0 != null) {
                            bfcVar.results.solution = n0.toString();
                            CharSequence[] charSequenceArr6 = new CharSequence[1];
                            charSequenceArr6[i27] = n0;
                            i7 = ((e) gk8Var).currentAccount;
                            ArrayList<wcc> Z5 = ut6.e0(i7).Z(charSequenceArr6, true, true);
                            if (Z5 != null && !Z5.isEmpty()) {
                                bfcVar.results.solution_entities = Z5;
                            }
                            if (!TextUtils.isEmpty(bfcVar.results.solution)) {
                                bfcVar.results.flags |= 16;
                            }
                        }
                        if (ku1Var.f8()) {
                            sk.J(ku1Var.getParentActivity(), ku1Var.a(), new n78(this, bfcVar, arrayList3));
                            break;
                        } else {
                            gk8Var.i0.a(bfcVar);
                            gk8Var.finishFragment();
                            break;
                        }
                    } else {
                        int i28 = 0;
                        while (i14 < zArr.length) {
                            if (!TextUtils.isEmpty(s62.n0(charSequenceArr[i14])) && zArr[i14]) {
                                i28++;
                            }
                            i14++;
                        }
                        if (i28 <= 0) {
                            for (int i29 = gk8Var.r0; i29 < gk8Var.r0 + gk8Var.H; i29++) {
                                z89 N = gk8Var.c.N(i29);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof jk8) {
                                        jk8 jk8Var = (jk8) view;
                                        if (jk8Var.getTop() > pm.M(40.0f)) {
                                            gk8Var.h.c(jk8Var.getCheckBox());
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            break;
                        }
                    }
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
    public final boolean c(xp7 xp7Var, u38 u38Var) {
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
        i48 i48Var = (i48) this.b;
        int[] iArr = i48Var.y;
        boolean[] zArr = i48Var.x0;
        char c4 = 0;
        if (!i48Var.s1.isEmpty() || i48Var.Y0()) {
            return false;
        }
        int i4 = 3;
        char c5 = 2;
        cy9 cy9Var = null;
        ?? r15 = 1;
        if (i48Var.y0) {
            i48Var.y0 = false;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < zArr.length) {
                if (zArr[i5]) {
                    i48Var.c0[i5].setErrorText(md6.M0(2131746981, null));
                    if (!z2) {
                        String S0 = zArr[c4] ? md6.D0().S0(i48Var.e0[c4].getText().toString(), r15, r15) : i48Var.c0[c4].getText().toString();
                        String S02 = zArr[r15] ? md6.D0().S0(i48Var.e0[r15].getText().toString(), r15, r15) : i48Var.c0[r15].getText().toString();
                        String S03 = zArr[c5] ? md6.D0().S0(i48Var.e0[c5].getText().toString(), r15, r15) : i48Var.c0[c5].getText().toString();
                        if (TextUtils.isEmpty(S0) || TextUtils.isEmpty(S02) || TextUtils.isEmpty(S03)) {
                            c2 = c4;
                            i2 = i4;
                            c3 = c5;
                            z = r15;
                            i3 = i5;
                            i48Var.K1(i48Var.c0[i3]);
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                            Object[] objArr = new Object[i4];
                            objArr[c4] = S0;
                            objArr[r15] = S02;
                            objArr[c5] = S03;
                            c2 = c4;
                            String a0 = md6.a0("PassportNameCheckAlert", null, 2131747035, objArr);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = a0;
                            bfVar.V = md6.M0(R.string.AppName, null);
                            i2 = i4;
                            c3 = c5;
                            i3 = i5;
                            z = r15;
                            alertDialog$Builder.j(md6.M0(2131751277, null), new vi((Object) this, (Object) S0, (Object) S02, (Object) S03, (Object) xp7Var, (Object) u38Var, (byte) 4));
                            alertDialog$Builder.g(md6.M0(2131751258, null), new ri((Object) this, i3, (byte) 18));
                            i48Var.showDialog(bfVar);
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
        String str = i48Var.a;
        if (str == null || str.equals(i48Var.n1())) {
            i48Var.finishFragment();
            return r16;
        }
        try {
            if (i48Var.z0) {
                jSONObject = null;
            } else {
                HashMap hashMap3 = new HashMap(i48Var.w1);
                if (i48Var.I.native_names) {
                    if (i48Var.u0.getVisibility() == 0) {
                        hashMap3.put("first_name_native", i48Var.e0[r16].getText().toString());
                        hashMap3.put("middle_name_native", i48Var.e0[r17].getText().toString());
                        hashMap3.put("last_name_native", i48Var.e0[c].getText().toString());
                    } else {
                        hashMap3.put("first_name_native", i48Var.c0[r16].getText().toString());
                        hashMap3.put("middle_name_native", i48Var.c0[r17].getText().toString());
                        hashMap3.put("last_name_native", i48Var.c0[c].getText().toString());
                    }
                }
                hashMap3.put("first_name", i48Var.c0[r16].getText().toString());
                hashMap3.put("middle_name", i48Var.c0[r17].getText().toString());
                hashMap3.put("last_name", i48Var.c0[c].getText().toString());
                hashMap3.put("birth_date", i48Var.c0[i].getText().toString());
                hashMap3.put("gender", i48Var.x);
                hashMap3.put("country_code", i48Var.s);
                hashMap3.put("residence_country_code", i48Var.w);
                jSONObject = new JSONObject();
                try {
                    ArrayList arrayList = new ArrayList(hashMap3.keySet());
                    Collections.sort(arrayList, new pe7(this, (byte) 10));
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
        if (i48Var.J != null) {
            HashMap hashMap4 = new HashMap(i48Var.x1);
            hashMap4.put("document_no", i48Var.c0[7].getText().toString());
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
                Collections.sort(arrayList2, new pe7(this, (byte) 11));
                int size2 = arrayList2.size();
                for (int i7 = r16; i7 < size2; i7++) {
                    String str3 = (String) arrayList2.get(i7);
                    jSONObject2.put(str3, hashMap4.get(str3));
                }
            } catch (Exception unused3) {
            }
            hashMap = i48Var.A1;
            if (hashMap != null) {
                hashMap.clear();
            }
            hashMap2 = i48Var.B1;
            if (hashMap2 != null) {
                hashMap2.clear();
            }
            vz0 vz0Var = i48Var.F1;
            vtc vtcVar = i48Var.I;
            String jSONObject3 = jSONObject == null ? jSONObject.toString() : null;
            vtc vtcVar2 = i48Var.J;
            String jSONObject4 = jSONObject2 == null ? jSONObject2.toString() : null;
            cy9 cy9Var2 = i48Var.n1;
            ArrayList arrayList3 = i48Var.o1;
            cy9 cy9Var3 = i48Var.p1;
            linearLayout = i48Var.j0;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                cy9Var = i48Var.q1;
            }
            vz0Var.p(vtcVar, null, jSONObject3, vtcVar2, jSONObject4, null, cy9Var2, arrayList3, cy9Var3, cy9Var, xp7Var, u38Var);
            return r17;
        }
        jSONObject2 = null;
        hashMap = i48Var.A1;
        if (hashMap != null) {
        }
        hashMap2 = i48Var.B1;
        if (hashMap2 != null) {
        }
        vz0 vz0Var2 = i48Var.F1;
        vtc vtcVar3 = i48Var.I;
        if (jSONObject == null) {
        }
        vtc vtcVar22 = i48Var.J;
        if (jSONObject2 == null) {
        }
        cy9 cy9Var22 = i48Var.n1;
        ArrayList arrayList32 = i48Var.o1;
        cy9 cy9Var32 = i48Var.p1;
        linearLayout = i48Var.j0;
        if (linearLayout != null) {
            cy9Var = i48Var.q1;
        }
        vz0Var2.p(vtcVar3, null, jSONObject3, vtcVar22, jSONObject4, null, cy9Var22, arrayList32, cy9Var32, cy9Var, xp7Var, u38Var);
        return r17;
    }
}
