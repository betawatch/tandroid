// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lb7(r38 r38Var, TLObject tLObject, String str, vtc vtcVar, vz0 vz0Var, bvb bvbVar, u38 u38Var) {
        this.a = (byte) 15;
        this.b = r38Var;
        this.f = tLObject;
        this.h = str;
        this.c = vtcVar;
        this.e = vz0Var;
        this.d = bvbVar;
        this.n = u38Var;
    }

    private final void a() {
        nva nvaVar = (nva) this.b;
        List list = (List) this.f;
        rw4 rw4Var = (rw4) this.h;
        x5c x5cVar = (x5c) this.c;
        dyc dycVar = (dyc) this.d;
        yj0 yj0Var = (yj0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            pm.h3(new bua(rw4Var, b));
            return;
        }
        wq8 wq8Var = (wq8) list.get(0);
        tq8 a = wq8Var.a();
        if (a == null) {
            pm.h3(new bua(rw4Var, (byte) 1));
            return;
        }
        x5cVar.currency = a.c;
        x5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(dycVar.currency)) * (a.b / 1000000.0d));
        xge xgeVar = new xge();
        xgeVar.purpose = x5cVar;
        ConnectionsManager.getInstance(nvaVar.a).sendRequest(xgeVar, new yo0(wq8Var, yj0Var, (qjf) rw4Var, activity, (r5c) x5cVar, list, (byte) 6));
    }

    private final void b() {
        nva nvaVar = (nva) this.b;
        TLObject tLObject = (TLObject) this.f;
        n57 n57Var = (n57) this.h;
        n0c n0cVar = (n0c) this.c;
        xjf xjfVar = (xjf) this.e;
        d41 d41Var = (d41) this.n;
        bvb bvbVar = (bvb) this.d;
        if (tLObject instanceof pqd) {
            nvaVar.Y(n57Var, n0cVar, (pqd) tLObject, xjfVar);
        } else {
            xjfVar.a(Boolean.FALSE);
            d41Var.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar != null ? bvbVar.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        fya fyaVar = (fya) this.b;
        ra6[] ra6VarArr = (ra6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        b69 b69Var = (b69) this.e;
        y59 y59Var = (y59) this.n;
        if (!fyaVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(pm.M(4.0f) + iArr[0] + b69Var.b + y59Var.w, ((y59Var.A - pm.M(22.0f)) / 2.0f) + iArr[1] + b69Var.c + y59Var.x, pm.M(26.0f) + iArr[0] + b69Var.b + y59Var.w, ((pm.M(22.0f) + y59Var.A) / 2.0f) + iArr[1] + b69Var.c + y59Var.x);
            return;
        }
        ra6 ra6Var = ra6VarArr[0];
        if (ra6Var == null) {
            ra6Var = fyaVar.I1.c(fyaVar.J1);
            ra6VarArr[0] = ra6Var;
        }
        if (ra6Var != null) {
            ra6Var.setDrawStar(false);
            ra6Var.getLocationInWindow(iArr);
            TextView textView = ra6Var.I;
            jm2[] jm2VarArr = ra6Var.K;
            if (jm2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + jm2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + jm2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, jm2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c1 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0242 A[Catch: Exception -> 0x02bb, TryCatch #4 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0280 A[Catch: Exception -> 0x02bb, TryCatch #4 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        m mVar;
        m mVar2;
        s5b m;
        char c;
        char c2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        zee zeeVar;
        byte b = this.a;
        byte b2 = 21;
        int i6 = -1;
        byte b3 = 4;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.n;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj7;
                Context context = (Context) obj5;
                bf bfVar = (bf) obj4;
                bvb bvbVar = (bvb) obj3;
                e eVar = (e) obj2;
                ede edeVar = (ede) obj;
                ((bg7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        bfVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        xc4.g(e, true);
                    }
                    int i7 = rd7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    sk.c0(i7, bvbVar, eVar, edeVar, objArr);
                    break;
                }
                break;
            case 1:
                rd7 rd7Var2 = (rd7) obj7;
                Activity activity = (Activity) obj5;
                bf bfVar2 = (bf) obj4;
                bvb bvbVar2 = (bvb) obj3;
                e eVar2 = (e) obj2;
                e2e e2eVar = (e2e) obj;
                rd7Var2.getClass();
                ((yf7) obj6).o(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        bfVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        xc4.g(e2, true);
                    }
                    int i8 = rd7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    sk.c0(i8, bvbVar2, eVar2, e2eVar, objArr2);
                    break;
                }
                break;
            case 2:
                bvb bvbVar3 = (bvb) obj3;
                xjf xjfVar = (xjf) obj6;
                TLObject tLObject = (TLObject) obj5;
                rd7 rd7Var3 = (rd7) obj7;
                r0c r0cVar = (r0c) obj4;
                e eVar3 = (e) obj2;
                xjf xjfVar2 = (xjf) obj;
                if (bvbVar3 != null) {
                    xjfVar.a(bvbVar3);
                    break;
                } else {
                    if (tLObject instanceof mqd) {
                        mqd mqdVar = (mqd) tLObject;
                        mqdVar.invoice.recurring = true;
                        rd7Var3.o4(mqdVar.users, false);
                        mVar = new m(mqdVar, r0cVar, eVar3);
                    } else {
                        mVar = tLObject instanceof qqd ? new m((qqd) tLObject) : null;
                    }
                    if (mVar != null) {
                        mVar.d1 = new n(xjfVar2, xjfVar, b2);
                        LaunchActivity.R().showAsSheet(mVar, new th0());
                        break;
                    } else {
                        xjfVar.a(null);
                        break;
                    }
                }
            case 3:
                bvb bvbVar4 = (bvb) obj3;
                hp0 hp0Var = (hp0) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                rd7 rd7Var4 = (rd7) obj7;
                r0c r0cVar2 = (r0c) obj4;
                e eVar4 = (e) obj2;
                hp0 hp0Var2 = (hp0) obj;
                if (bvbVar4 != null) {
                    hp0Var.a(bvbVar4);
                    break;
                } else {
                    if (tLObject2 instanceof mqd) {
                        mqd mqdVar2 = (mqd) tLObject2;
                        mqdVar2.invoice.recurring = true;
                        rd7Var4.o4(mqdVar2.users, false);
                        mVar2 = new m(mqdVar2, r0cVar2, eVar4);
                    } else {
                        mVar2 = tLObject2 instanceof qqd ? new m((qqd) tLObject2) : null;
                    }
                    if (mVar2 != null) {
                        mVar2.d1 = new n(hp0Var2, hp0Var, (byte) 22);
                        LaunchActivity.R().showAsSheet(mVar2, new th0());
                        break;
                    } else {
                        hp0Var.a(null);
                        break;
                    }
                }
            case 4:
                sw0 sw0Var = (sw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                bf bfVar3 = (bf) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > pm.b1(false) ? pm.b1(false) : i9;
                    int b12 = i10 > pm.b1(false) ? pm.b1(false) : i10;
                    File w = s5b.w(yhf.w0, "jpg");
                    tn tnVar = new tn(file, true, 0L, 0, null, null, null, 0L, yhf.w0, true, b1, b12, null, 0, true);
                    Bitmap p = tnVar.p();
                    tnVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                        } catch (Exception e3) {
                            e = e3;
                            c = 4;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                            c2 = c;
                        } catch (Exception e4) {
                            e = e4;
                            xc4.g(e, true);
                            w = null;
                            c2 = c;
                            m = s5b.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                            m.k0 = i9;
                            m.l0 = i10;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            bfVar3.b(500L);
                            return;
                        }
                    } else {
                        c2 = 4;
                    }
                    m = s5b.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = s5b.m(file, ((Integer) pm.N0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && yhf.h(sw0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        zlf zlfVar = new zlf();
                        zlfVar.a = (byte) 7;
                        zlfVar.b = (byte) -1;
                        zlfVar.l = -1;
                        o76 o76Var = new o76();
                        zlfVar.a0 = o76Var;
                        o76Var.c = str2;
                        if (str3 != null) {
                            o76Var.a |= 2;
                            o76Var.b = str3;
                        }
                        m.T0.add(zlfVar);
                    }
                    e9b.D(sw0Var.d0, yhf.w0).U(null, m);
                    bfVar3.b(500L);
                    break;
                } else {
                    bfVar3.b(500L);
                }
                break;
            case 5:
                ku1 ku1Var = (ku1) obj7;
                n57 n57Var = (n57) obj5;
                nb2 nb2Var = (nb2) obj4;
                String str4 = (String) obj3;
                kdc kdcVar = (kdc) obj2;
                fu9 fu9Var = (fu9) obj;
                ((uv5) obj6).J0 = true;
                if (!TextUtils.isEmpty(n57Var.z)) {
                    str4 = nb2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(n57Var.v)) {
                    str4 = nb2Var.getMessageObject().v.toString();
                }
                pm.G(ku1Var.getParentActivity(), kdcVar.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (kdcVar.long_time || kdcVar.short_time) ? false : true);
                fu9Var.dismiss();
                break;
            case 6:
                ku1 ku1Var2 = (ku1) obj7;
                bvb bvbVar5 = (bvb) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                um1 um1Var = (um1) obj4;
                String str5 = (String) obj2;
                mq1 mq1Var = (mq1) obj;
                boolean z5 = bvbVar5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(bvbVar5.text);
                if (tLObject3 != null || (bvbVar5 == null && dja.b(xfb.b, tLObject4))) {
                    um1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    s5e s5eVar = new s5e();
                    s5eVar.username = str5;
                    mq1Var.b = new gm1(ku1Var2, ku1Var2.getConnectionsManager().sendRequest(s5eVar, new mj1((Object) ku1Var2, (Object) mq1Var, (Object) um1Var, z5, (byte) 1)), (byte) 9);
                    mq1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                l0c l0cVar = (l0c) obj2;
                n57 n57Var2 = (n57) obj;
                bvb bvbVar6 = (bvb) obj3;
                ku1 ku1Var3 = ((wt1) obj7).a;
                ((bf) obj4).dismiss();
                if (tLObject5 instanceof hsd) {
                    hsd hsdVar = (hsd) tLObject5;
                    ku1Var3.getMessagesController().o4(hsdVar.users, false);
                    ku1Var3.getMessagesController().h4(hsdVar.chats, false);
                    if (hsdVar.participants.isEmpty()) {
                        ku1Var3.showDialog(new o03(ku1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = ku1Var3.getParentActivity();
                        i3 = ((e) ku1Var3).currentAccount;
                        efi.g(parentActivity, i3, l0cVar, n57Var2.k.action.video, hsdVar.call, null);
                        break;
                    }
                } else if (bvbVar6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(bvbVar6.text)) {
                        ku1Var3.showDialog(new o03(ku1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        d41.b0(ku1Var3).f0(bvbVar6, false);
                        break;
                    }
                }
                break;
            case 8:
                e85 e85Var = (e85) obj7;
                z55 z55Var = (z55) obj6;
                y1d y1dVar = (y1d) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                w1d w1dVar = (w1d) obj2;
                m55 m55Var = (m55) obj;
                e85Var.getClass();
                try {
                    pm.h3(new h97((Object) e85Var, str6, (Object) bArr, (Object) m55Var, (Object) y1dVar, (Object) e85.t(z55Var, y1dVar, str6, bArr, w1dVar.event_id), (byte) 13));
                    break;
                } catch (Exception e5) {
                    m55Var.a(e85.h("prepare disconnect", e5));
                    return;
                }
            case 9:
                e85 e85Var2 = (e85) obj7;
                z55 z55Var2 = (z55) obj6;
                y1d y1dVar2 = (y1d) obj5;
                String str7 = (String) obj4;
                byte[] bArr2 = (byte[]) obj3;
                a85 a85Var = (a85) obj2;
                m55 m55Var2 = (m55) obj;
                e85Var2.getClass();
                try {
                    pm.h3(new bp0((Object) e85Var2, (Object) a85Var, (Object) y1dVar2, (Serializable) str7, (Object) bArr2, (Object) e85.r(z55Var2, y1dVar2, str7, bArr2, a85Var.a, a85Var.b, a85Var.d, null, e85Var2.f.getCurrentTime()), (Object) m55Var2, (Object) z55Var2, (byte) 3));
                    break;
                } catch (Exception e6) {
                    pm.h3(new b75(m55Var2, e85.h("prepare connect", e6), z3 ? 1 : 0));
                    return;
                }
            case 10:
                e85 e85Var3 = (e85) obj7;
                a85 a85Var2 = (a85) obj6;
                y1d y1dVar3 = (y1d) obj5;
                f8a f8aVar = (f8a) obj2;
                byte[] bArr3 = (byte[]) f8aVar.b;
                m55 m55Var3 = (m55) obj;
                if (e85Var3.c(a85Var2, y1dVar3, (String) obj4, (byte[]) obj3)) {
                    soe soeVar = new soe();
                    soeVar.session_id = y1dVar3.id;
                    soeVar.challenge_answer = bArr3;
                    soeVar.body = (byte[]) f8aVar.c;
                    soeVar.trace_id = a85Var2.c;
                    e85Var3.f.sendRequestTyped(soeVar, new mc(z4 ? 1 : 0), new p((Object) e85Var3, (Object) f8aVar, (Object) m55Var3, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr3, (byte) 0);
                    m55Var3.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                r85 r85Var = (r85) obj5;
                zl7 zl7Var = r85Var.a;
                p85 p85Var = r85Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    d41.d0(str8);
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        p85Var.a();
                    }
                    if (!r85Var.e) {
                        zl7Var.dismiss();
                        break;
                    }
                } else {
                    vdd vddVar = new vdd();
                    had hadVar = new had();
                    hadVar.address = str9;
                    hadVar.balance = cVar.C();
                    if (bArr5 != null) {
                        hadVar.public_key = bArr4;
                        hadVar.state_init = bArr5;
                    }
                    vddVar.wallet = hadVar;
                    vpb vpbVar = new vpb();
                    vddVar.sign_data = vpbVar;
                    vpbVar.data = jSONObject.toString();
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        p85Var.d(vddVar);
                    }
                    if (!r85Var.e) {
                        zl7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                bvb bvbVar7 = (bvb) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                jyd jydVar = (jyd) obj;
                String str11 = LaunchActivity.I1;
                ((bf) obj4).dismiss();
                if (bvbVar7 == null) {
                    pj6 pj6Var = new pj6();
                    pj6Var.K = str10;
                    pj6Var.L = bundle;
                    pj6Var.M = (dhd) tLObject6;
                    pj6Var.J = (byte) 1;
                    launchActivity.u0(pj6Var);
                    break;
                } else {
                    sk.c0(launchActivity.S, bvbVar7, launchActivity.O().getLastFragment(), jydVar, new Object[0]);
                    break;
                }
            case 13:
                zi6 zi6Var = (zi6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                s5c s5cVar = (s5c) obj3;
                xge xgeVar = (xge) obj2;
                x95 x95Var = (x95) obj;
                if (((yj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            vge vgeVar = new vge();
                            vpb vpbVar2 = new vpb();
                            vgeVar.receipt = vpbVar2;
                            vpbVar2.data = purchase.a;
                            s5cVar.restore = true;
                            vgeVar.purpose = s5cVar;
                            zi6Var.w.getConnectionsManager().sendRequest(vgeVar, new wo0((Object) zi6Var, (Object) s5cVar, (Object) purchase, (Object) xgeVar, (Object) x95Var, (byte) 8), 74);
                            break;
                        }
                    }
                }
                x95Var.run();
                break;
            case 14:
                ut6 ut6Var = (ut6) obj7;
                ut6Var.getMessagesController().o4((ArrayList) obj6, true);
                ut6Var.getMessagesController().h4((ArrayList) obj5, true);
                ut6Var.r1 = false;
                ut6Var.q1 = true;
                ut6Var.m1 = (ArrayList) obj4;
                ut6Var.n1 = (ArrayList) obj3;
                ut6Var.o1 = (ArrayList) obj2;
                ut6Var.p1 = (ArrayList) obj;
                ut6Var.p();
                ut6Var.getNotificationCenter().k(84, new Object[0]);
                ut6Var.getNotificationCenter().k(85, new Object[0]);
                ut6Var.getNotificationCenter().k(86, new Object[0]);
                ut6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(ut6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = i21.a;
                    break;
                } else {
                    ut6Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                vtc vtcVar = (vtc) obj4;
                vz0 vz0Var = (vz0) obj2;
                bvb bvbVar8 = (bvb) obj3;
                u38 u38Var = (u38) obj;
                vz0 vz0Var2 = ((r38) obj7).p;
                if (tLObject7 != null) {
                    ifd ifdVar = (ifd) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", ifdVar.email_pattern);
                    i48 i48Var = (i48) vz0Var2.e;
                    i48 i48Var2 = new i48(6, i48Var.H, i48Var.N, vtcVar, (ytc) null, (vtc) null, (ytc) null, hashMap, (HashMap) null);
                    i4 = ((e) i48Var).currentAccount;
                    ((e) i48Var2).currentAccount = i4;
                    i48Var2.X0 = ifdVar.length;
                    i48Var2.i1 = i48Var.i1;
                    i48Var2.g1 = i48Var.g1;
                    i48Var2.F1 = vz0Var;
                    i48Var.presentFragment(i48Var2, true);
                    break;
                } else {
                    ((i48) vz0Var2.e).X1(md6.M0(2131747107, null), bvbVar8.text);
                    if (u38Var != null) {
                        u38Var.R(bvbVar8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                jx9 jx9Var = (jx9) obj7;
                eub eubVar = (eub) obj6;
                xpb xpbVar = (xpb) obj5;
                a9c a9cVar = (a9c) obj4;
                kzb kzbVar = (kzb) obj3;
                n57 n57Var3 = (n57) obj2;
                String str14 = (String) obj;
                try {
                    mqb mqbVar = new mqb();
                    int i11 = eubVar.layer;
                    Typeface typeface = pm.a;
                    mqbVar.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, pm.Z0(eubVar.layer)));
                    mqbVar.message = xpbVar;
                    byte[] bArr6 = new byte[15];
                    mqbVar.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = eubVar.seq_in;
                    if (i12 == 0) {
                        try {
                            if (eubVar.seq_out == 0) {
                                if (eubVar.admin_id == jx9Var.getUserConfig().e()) {
                                    eubVar.seq_out = 1;
                                    i6 = -2;
                                    eubVar.seq_in = -2;
                                } else {
                                    eubVar.seq_in = -1;
                                }
                                i5 = a9cVar.seq_in;
                                if (i5 == 0 || a9cVar.seq_out != 0) {
                                    mqbVar.in_seq_no = i5;
                                    mqbVar.out_seq_no = a9cVar.seq_out;
                                } else {
                                    if (i6 <= 0) {
                                        i6 += 2;
                                    }
                                    mqbVar.in_seq_no = i6;
                                    int i13 = eubVar.seq_out;
                                    mqbVar.out_seq_no = i13;
                                    eubVar.seq_out = i13 + 2;
                                    int i14 = eubVar.key_create_date;
                                    if (i14 == 0) {
                                        i14 = jx9Var.getConnectionsManager().getCurrentTime();
                                        eubVar.key_create_date = i14;
                                    }
                                    short s = (short) (eubVar.key_use_count_out + 1);
                                    eubVar.key_use_count_out = s;
                                    if ((s >= 100 || i14 < jx9Var.getConnectionsManager().getCurrentTime() - 604800) && eubVar.exchange_id == 0 && eubVar.future_key_fingerprint == 0) {
                                        jx9Var.o(eubVar);
                                    }
                                    hg7 messagesStorage = jx9Var.getMessagesStorage();
                                    messagesStorage.a.b(new pq6(messagesStorage, eubVar, z2, b3));
                                    a9cVar.seq_in = mqbVar.in_seq_no;
                                    a9cVar.seq_out = mqbVar.out_seq_no;
                                    hg7 messagesStorage2 = jx9Var.getMessagesStorage();
                                    messagesStorage2.a.b(new tk2(messagesStorage2, a9cVar.id, a9cVar.seq_in, a9cVar.seq_out, (byte) 1));
                                }
                                if (i21.a) {
                                    xc4.b(xpbVar + " send message with in_seq = " + mqbVar.in_seq_no + " out_seq = " + mqbVar.out_seq_no);
                                }
                                int objectSize = mqbVar.getObjectSize();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
                                nativeByteBuffer.writeInt32(objectSize);
                                mqbVar.serializeToStream(nativeByteBuffer);
                                int length = nativeByteBuffer.length();
                                nextInt = (length % 16 == 0 ? 16 - (length % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
                                nativeByteBuffer.position(0);
                                nativeByteBuffer2.writeBytes(nativeByteBuffer);
                                if (nextInt != 0) {
                                    byte[] bArr7 = new byte[nextInt];
                                    secureRandom.nextBytes(bArr7);
                                    nativeByteBuffer2.writeBytes(bArr7);
                                }
                                byte[] bArr8 = new byte[16];
                                boolean z7 = eubVar.admin_id == jx9Var.getUserConfig().e();
                                byte[] bArr9 = eubVar.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.q(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                nf3 N = nf3.N(2, z7, eubVar.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) N.b, (byte[]) N.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(eubVar.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (kzbVar == null) {
                                    zee zeeVar2 = new zee();
                                    zeeVar2.silent = a9cVar.silent;
                                    zeeVar2.data = nativeByteBuffer3;
                                    zeeVar2.random_id = xpbVar.random_id;
                                    jzb jzbVar = new jzb();
                                    zeeVar2.peer = jzbVar;
                                    jzbVar.chat_id = eubVar.id;
                                    jzbVar.access_hash = eubVar.access_hash;
                                    zeeVar2.file = kzbVar;
                                    zeeVar = zeeVar2;
                                } else if (xpbVar instanceof erb) {
                                    afe afeVar = new afe();
                                    afeVar.data = nativeByteBuffer3;
                                    afeVar.random_id = xpbVar.random_id;
                                    jzb jzbVar2 = new jzb();
                                    afeVar.peer = jzbVar2;
                                    jzbVar2.chat_id = eubVar.id;
                                    jzbVar2.access_hash = eubVar.access_hash;
                                    zeeVar = afeVar;
                                } else {
                                    yee yeeVar = new yee();
                                    yeeVar.silent = a9cVar.silent;
                                    yeeVar.data = nativeByteBuffer3;
                                    yeeVar.random_id = xpbVar.random_id;
                                    jzb jzbVar3 = new jzb();
                                    yeeVar.peer = jzbVar3;
                                    jzbVar3.chat_id = eubVar.id;
                                    jzbVar3.access_hash = eubVar.access_hash;
                                    zeeVar = yeeVar;
                                }
                                jx9Var.getConnectionsManager().sendRequest(zeeVar, new wo0(jx9Var, xpbVar, eubVar, a9cVar, n57Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z = true;
                            xc4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = a9cVar.seq_in;
                    if (i5 == 0) {
                    }
                    mqbVar.in_seq_no = i5;
                    mqbVar.out_seq_no = a9cVar.seq_out;
                    if (i21.a) {
                    }
                    int objectSize2 = mqbVar.getObjectSize();
                    NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(objectSize2 + 4);
                    nativeByteBuffer4.writeInt32(objectSize2);
                    mqbVar.serializeToStream(nativeByteBuffer4);
                    int length2 = nativeByteBuffer4.length();
                    nextInt = (length2 % 16 == 0 ? 16 - (length2 % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                    NativeByteBuffer nativeByteBuffer22 = new NativeByteBuffer(length2 + nextInt);
                    nativeByteBuffer4.position(0);
                    nativeByteBuffer22.writeBytes(nativeByteBuffer4);
                    if (nextInt != 0) {
                    }
                    byte[] bArr82 = new byte[16];
                    if (eubVar.admin_id == jx9Var.getUserConfig().e()) {
                    }
                    byte[] bArr92 = eubVar.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.q(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    nf3 N2 = nf3.N(2, z7, eubVar.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) N2.b, (byte[]) N2.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(eubVar.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (kzbVar == null) {
                    }
                    jx9Var.getConnectionsManager().sendRequest(zeeVar, new wo0(jx9Var, xpbVar, eubVar, a9cVar, n57Var3, str14), 64);
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                }
                break;
            case 17:
                a();
                break;
            case 18:
                b();
                break;
            case 19:
                ((boolean[]) obj6)[0] = true;
                ((nva) obj7).Z((String) obj5, (hnb) obj4, new vta((boolean[]) obj3, (qjf) obj2, (xjf) obj));
                break;
            case 20:
                c();
                break;
            default:
                fcf fcfVar = (fcf) obj7;
                i0d i0dVar = (i0d) obj6;
                fcfVar.getClass();
                i0dVar.translatedLng = (String) obj5;
                i0dVar.translatedText = qaf.L0((h1d) obj4, (h1d) obj3);
                fcfVar.getMessagesController().S1().k.h(i0dVar.dialogId, i0dVar);
                fcfVar.T.remove((kci) obj2);
                ((uu) obj).run();
                break;
        }
    }

    public /* synthetic */ lb7(ku1 ku1Var, bvb bvbVar, TLObject tLObject, TLObject tLObject2, um1 um1Var, String str, mq1 mq1Var) {
        this.a = (byte) 6;
        this.b = ku1Var;
        this.d = bvbVar;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = um1Var;
        this.e = str;
        this.n = mq1Var;
    }

    public /* synthetic */ lb7(wt1 wt1Var, bf bfVar, TLObject tLObject, HashSet hashSet, l0c l0cVar, n57 n57Var, bvb bvbVar) {
        this.a = (byte) 7;
        this.b = wt1Var;
        this.c = bfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = l0cVar;
        this.n = n57Var;
        this.d = bvbVar;
    }

    public /* synthetic */ lb7(nva nvaVar, TLObject tLObject, n57 n57Var, n0c n0cVar, xjf xjfVar, d41 d41Var, bvb bvbVar) {
        this.a = (byte) 18;
        this.b = nvaVar;
        this.f = tLObject;
        this.h = n57Var;
        this.c = n0cVar;
        this.e = xjfVar;
        this.n = d41Var;
        this.d = bvbVar;
    }

    public /* synthetic */ lb7(bvb bvbVar, xjf xjfVar, TLObject tLObject, rd7 rd7Var, r0c r0cVar, e eVar, xjf xjfVar2, byte b) {
        this.a = b;
        this.d = bvbVar;
        this.f = xjfVar;
        this.h = tLObject;
        this.b = rd7Var;
        this.c = r0cVar;
        this.e = eVar;
        this.n = xjfVar2;
    }

    public /* synthetic */ lb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ lb7(LaunchActivity launchActivity, bf bfVar, bvb bvbVar, String str, Bundle bundle, TLObject tLObject, jyd jydVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = bfVar;
        this.d = bvbVar;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = jydVar;
    }
}
