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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class di7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ di7(ua8 ua8Var, TLObject tLObject, String str, upc upcVar, l01 l01Var, TLRPC.TL_error tL_error, kf4 kf4Var) {
        this.a = (byte) 15;
        this.b = ua8Var;
        this.f = tLObject;
        this.h = str;
        this.c = upcVar;
        this.e = l01Var;
        this.d = tL_error;
        this.n = kf4Var;
    }

    private final void a() {
        h7b h7bVar = (h7b) this.b;
        List list = (List) this.f;
        b15 b15Var = (b15) this.h;
        jbc jbcVar = (jbc) this.c;
        dtc dtcVar = (dtc) this.d;
        fk0 fk0Var = (fk0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            nm.h3(new y5b(b15Var, b));
            return;
        }
        zy8 zy8Var = (zy8) list.get(0);
        wy8 a = zy8Var.a();
        if (a == null) {
            nm.h3(new y5b(b15Var, (byte) 1));
            return;
        }
        jbcVar.currency = a.c;
        jbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(dtcVar.currency)) * (a.b / 1000000.0d));
        o7e o7eVar = new o7e();
        o7eVar.purpose = jbcVar;
        ConnectionsManager.getInstance(h7bVar.a).sendRequest(o7eVar, new ip0(zy8Var, fk0Var, (nbf) b15Var, activity, (dbc) jbcVar, list, (byte) 6));
    }

    private final void b() {
        h7b h7bVar = (h7b) this.b;
        TLObject tLObject = (TLObject) this.f;
        dc7 dc7Var = (dc7) this.h;
        c7c c7cVar = (c7c) this.c;
        ubf ubfVar = (ubf) this.e;
        v41 v41Var = (v41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof vhd) {
            h7bVar.Y(dc7Var, c7cVar, (vhd) tLObject, ubfVar);
        } else {
            ubfVar.a(Boolean.FALSE);
            v41Var.Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        cab cabVar = (cab) this.b;
        hg6[] hg6VarArr = (hg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        bf9 bf9Var = (bf9) this.e;
        ye9 ye9Var = (ye9) this.n;
        if (!cabVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(nm.M(4.0f) + iArr[0] + bf9Var.b + ye9Var.w, ((ye9Var.A - nm.M(22.0f)) / 2.0f) + iArr[1] + bf9Var.c + ye9Var.x, nm.M(26.0f) + iArr[0] + bf9Var.b + ye9Var.w, ((nm.M(22.0f) + ye9Var.A) / 2.0f) + iArr[1] + bf9Var.c + ye9Var.x);
            return;
        }
        hg6 hg6Var = hg6VarArr[0];
        if (hg6Var == null) {
            hg6Var = cabVar.I1.c(cabVar.J1);
            hg6VarArr[0] = hg6Var;
        }
        if (hg6Var != null) {
            hg6Var.setDrawStar(false);
            hg6Var.getLocationInWindow(iArr);
            TextView textView = hg6Var.I;
            to2[] to2VarArr = hg6Var.K;
            if (to2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + to2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + to2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, to2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c1 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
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
        fib m;
        char c;
        char c2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        s5e s5eVar;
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
                mk7 mk7Var = (mk7) obj7;
                Context context = (Context) obj5;
                ze zeVar = (ze) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                x3e x3eVar = (x3e) obj;
                ((wm7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        zeVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        ug4.g(e, true);
                    }
                    int i7 = mk7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    qk.c0(i7, tL_error, eVar, x3eVar, objArr);
                    break;
                }
                break;
            case 1:
                mk7 mk7Var2 = (mk7) obj7;
                Activity activity = (Activity) obj5;
                ze zeVar2 = (ze) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                xsd xsdVar = (xsd) obj;
                mk7Var2.getClass();
                ((tm7) obj6).n(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        zeVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        ug4.g(e2, true);
                    }
                    int i8 = mk7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    qk.c0(i8, tL_error2, eVar2, xsdVar, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                rp0 rp0Var = (rp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                mk7 mk7Var3 = (mk7) obj7;
                g7c g7cVar = (g7c) obj4;
                e eVar3 = (e) obj2;
                rp0 rp0Var2 = (rp0) obj;
                if (tL_error3 != null) {
                    rp0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof shd) {
                        shd shdVar = (shd) tLObject;
                        shdVar.invoice.recurring = true;
                        mk7Var3.o4(shdVar.users, false);
                        mVar = new m(shdVar, g7cVar, eVar3);
                    } else {
                        mVar = tLObject instanceof whd ? new m((whd) tLObject) : null;
                    }
                    if (mVar != null) {
                        mVar.d1 = new n(rp0Var2, rp0Var, b2);
                        LaunchActivity.R().showAsSheet(mVar, new ai0());
                        break;
                    } else {
                        rp0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                ubf ubfVar = (ubf) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                mk7 mk7Var4 = (mk7) obj7;
                g7c g7cVar2 = (g7c) obj4;
                e eVar4 = (e) obj2;
                ubf ubfVar2 = (ubf) obj;
                if (tL_error4 != null) {
                    ubfVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof shd) {
                        shd shdVar2 = (shd) tLObject2;
                        shdVar2.invoice.recurring = true;
                        mk7Var4.o4(shdVar2.users, false);
                        mVar2 = new m(shdVar2, g7cVar2, eVar4);
                    } else {
                        mVar2 = tLObject2 instanceof whd ? new m((whd) tLObject2) : null;
                    }
                    if (mVar2 != null) {
                        mVar2.d1 = new n(ubfVar2, ubfVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(mVar2, new ai0());
                        break;
                    } else {
                        ubfVar.a(null);
                        break;
                    }
                }
            case 4:
                hx0 hx0Var = (hx0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ze zeVar3 = (ze) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > nm.b1(false) ? nm.b1(false) : i9;
                    int b12 = i10 > nm.b1(false) ? nm.b1(false) : i10;
                    File w = fib.w(t9f.w0, "jpg");
                    rn rnVar = new rn(file, true, 0L, 0, null, null, null, 0L, t9f.w0, true, b1, b12, null, 0, true);
                    Bitmap p = rnVar.p();
                    rnVar.u();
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
                            ug4.g(e, true);
                            w = null;
                            c2 = c;
                            m = fib.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                            m.k0 = i9;
                            m.l0 = i10;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            zeVar3.b(500L);
                            return;
                        }
                    } else {
                        c2 = 4;
                    }
                    m = fib.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = fib.m(file, ((Integer) nm.N0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && t9f.h(hx0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        wdf wdfVar = new wdf();
                        wdfVar.a = (byte) 7;
                        wdfVar.b = (byte) -1;
                        wdfVar.l = -1;
                        fd6 fd6Var = new fd6();
                        wdfVar.a0 = fd6Var;
                        fd6Var.c = str2;
                        if (str3 != null) {
                            fd6Var.a |= 2;
                            fd6Var.b = str3;
                        }
                        m.T0.add(wdfVar);
                    }
                    rlb.D(hx0Var.d0, t9f.w0).U(null, m);
                    zeVar3.b(500L);
                    break;
                } else {
                    zeVar3.b(500L);
                }
                break;
            case 5:
                yv1 yv1Var = (yv1) obj7;
                dc7 dc7Var = (dc7) obj5;
                pd2 pd2Var = (pd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                l4a l4aVar = (l4a) obj;
                ((h16) obj6).J0 = true;
                if (!TextUtils.isEmpty(dc7Var.z)) {
                    str4 = pd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(dc7Var.v)) {
                    str4 = pd2Var.getMessageObject().v.toString();
                }
                nm.G(yv1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                l4aVar.dismiss();
                break;
            case 6:
                yv1 yv1Var2 = (yv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                ao1 ao1Var = (ao1) obj4;
                String str5 = (String) obj2;
                mr1 mr1Var = (mr1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && mob.d(psb.b, tLObject4))) {
                    ao1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    lwd lwdVar = new lwd();
                    lwdVar.username = str5;
                    mr1Var.b = new gn1(yv1Var2, yv1Var2.getConnectionsManager().sendRequest(lwdVar, new jk1((Object) yv1Var2, (Object) mr1Var, (Object) ao1Var, z5, (byte) 1)), (byte) 9);
                    mr1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                a7c a7cVar = (a7c) obj2;
                dc7 dc7Var2 = (dc7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                yv1 yv1Var3 = ((kv1) obj7).a;
                ((ze) obj4).dismiss();
                if (tLObject5 instanceof ijd) {
                    ijd ijdVar = (ijd) tLObject5;
                    yv1Var3.getMessagesController().o4(ijdVar.users, false);
                    yv1Var3.getMessagesController().h4(ijdVar.chats, false);
                    if (ijdVar.participants.isEmpty()) {
                        yv1Var3.showDialog(new f33(yv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = yv1Var3.getParentActivity();
                        i3 = ((e) yv1Var3).currentAccount;
                        ulf.g(parentActivity, i3, a7cVar, dc7Var2.k.action.video, ijdVar.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        yv1Var3.showDialog(new f33(yv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        v41.b0(yv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                uc5 uc5Var = (uc5) obj7;
                pa5 pa5Var = (pa5) obj6;
                lvc lvcVar = (lvc) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                qc5 qc5Var = (qc5) obj2;
                ca5 ca5Var = (ca5) obj;
                uc5Var.getClass();
                try {
                    nm.h3(new lp0((Object) uc5Var, (Object) qc5Var, (Object) lvcVar, (Serializable) str6, (Object) bArr, (Object) uc5.r(pa5Var, lvcVar, str6, bArr, qc5Var.a, qc5Var.b, qc5Var.d, null, uc5Var.f.getCurrentTime()), (Object) ca5Var, (Object) pa5Var, (byte) 3));
                    break;
                } catch (Exception e5) {
                    nm.h3(new tb5(ca5Var, uc5.h("prepare connect", e5), z3 ? 1 : 0));
                    return;
                }
            case 9:
                uc5 uc5Var2 = (uc5) obj7;
                qc5 qc5Var2 = (qc5) obj6;
                lvc lvcVar2 = (lvc) obj5;
                zzf zzfVar = (zzf) obj2;
                byte[] bArr2 = (byte[]) zzfVar.c;
                ca5 ca5Var2 = (ca5) obj;
                if (uc5Var2.c(qc5Var2, lvcVar2, (String) obj4, (byte[]) obj3)) {
                    kfe kfeVar = new kfe();
                    kfeVar.session_id = lvcVar2.id;
                    kfeVar.challenge_answer = bArr2;
                    kfeVar.body = (byte[]) zzfVar.d;
                    kfeVar.trace_id = qc5Var2.c;
                    uc5Var2.f.sendRequestTyped(kfeVar, new lc(z4 ? 1 : 0), new p((Object) uc5Var2, (Object) zzfVar, (Object) ca5Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    ca5Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                uc5 uc5Var3 = (uc5) obj7;
                pa5 pa5Var2 = (pa5) obj6;
                lvc lvcVar3 = (lvc) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                jvc jvcVar = (jvc) obj2;
                ca5 ca5Var3 = (ca5) obj;
                uc5Var3.getClass();
                try {
                    nm.h3(new qg7((Object) uc5Var3, str7, (Object) bArr3, (Object) ca5Var3, (Object) lvcVar3, (Object) uc5.t(pa5Var2, lvcVar3, str7, bArr3, jvcVar.event_id), (byte) 13));
                    break;
                } catch (Exception e6) {
                    ca5Var3.a(uc5.h("prepare disconnect", e6));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                hd5 hd5Var = (hd5) obj5;
                ts7 ts7Var = hd5Var.a;
                fd5 fd5Var = hd5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    v41.c0(str8);
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        fd5Var.a();
                    }
                    if (!hd5Var.e) {
                        ts7Var.dismiss();
                        break;
                    }
                } else {
                    q5d q5dVar = new q5d();
                    r3d r3dVar = new r3d();
                    r3dVar.address = str9;
                    r3dVar.balance = cVar.C();
                    if (bArr5 != null) {
                        r3dVar.public_key = bArr4;
                        r3dVar.state_init = bArr5;
                    }
                    q5dVar.wallet = r3dVar;
                    d0c d0cVar = new d0c();
                    q5dVar.sign_data = d0cVar;
                    d0cVar.data = jSONObject.toString();
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        fd5Var.d(q5dVar);
                    }
                    if (!hd5Var.e) {
                        ts7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                cpd cpdVar = (cpd) obj;
                String str11 = LaunchActivity.I1;
                ((ze) obj4).dismiss();
                if (tL_error7 == null) {
                    kp6 kp6Var = new kp6();
                    kp6Var.K = str10;
                    kp6Var.L = bundle;
                    kp6Var.M = (y8d) tLObject6;
                    kp6Var.J = (byte) 1;
                    launchActivity.u0(kp6Var);
                    break;
                } else {
                    qk.c0(launchActivity.S, tL_error7, launchActivity.O().getLastFragment(), cpdVar, new Object[0]);
                    break;
                }
            case 13:
                uo6 uo6Var = (uo6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                ebc ebcVar = (ebc) obj3;
                o7e o7eVar = (o7e) obj2;
                me5 me5Var = (me5) obj;
                if (((fk0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            m7e m7eVar = new m7e();
                            d0c d0cVar2 = new d0c();
                            m7eVar.receipt = d0cVar2;
                            d0cVar2.data = purchase.a;
                            ebcVar.restore = true;
                            m7eVar.purpose = ebcVar;
                            uo6Var.w.getConnectionsManager().sendRequest(m7eVar, new hp0((Object) uo6Var, (Object) ebcVar, (Object) purchase, (Object) o7eVar, (Object) me5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                me5Var.run();
                break;
            case 14:
                zz6 zz6Var = (zz6) obj7;
                zz6Var.getMessagesController().o4((ArrayList) obj6, true);
                zz6Var.getMessagesController().h4((ArrayList) obj5, true);
                zz6Var.r1 = false;
                zz6Var.q1 = true;
                zz6Var.m1 = (ArrayList) obj4;
                zz6Var.n1 = (ArrayList) obj3;
                zz6Var.o1 = (ArrayList) obj2;
                zz6Var.p1 = (ArrayList) obj;
                zz6Var.p();
                zz6Var.getNotificationCenter().k(84, new Object[0]);
                zz6Var.getNotificationCenter().k(85, new Object[0]);
                zz6Var.getNotificationCenter().k(86, new Object[0]);
                zz6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(zz6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = z21.a;
                    break;
                } else {
                    zz6Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                upc upcVar = (upc) obj4;
                l01 l01Var = (l01) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                kf4 kf4Var = (kf4) obj;
                l01 l01Var2 = ((ua8) obj7).p;
                if (tLObject7 != null) {
                    d7d d7dVar = (d7d) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", d7dVar.email_pattern);
                    mb8 mb8Var = (mb8) l01Var2.e;
                    mb8 mb8Var2 = new mb8(6, mb8Var.H, mb8Var.N, upcVar, (xpc) null, (upc) null, (xpc) null, hashMap, (HashMap) null);
                    i4 = ((e) mb8Var).currentAccount;
                    ((e) mb8Var2).currentAccount = i4;
                    mb8Var2.X0 = d7dVar.length;
                    mb8Var2.i1 = mb8Var.i1;
                    mb8Var2.g1 = mb8Var.g1;
                    mb8Var2.F1 = l01Var;
                    mb8Var.presentFragment(mb8Var2, true);
                    break;
                } else {
                    ((mb8) l01Var2.e).X1(fj6.M0(2131747107, null), tL_error8.text);
                    if (kf4Var != null) {
                        kf4Var.Q(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                t7a t7aVar = (t7a) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                b6c b6cVar = (b6c) obj3;
                dc7 dc7Var3 = (dc7) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = nm.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, nm.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == t7aVar.getUserConfig().e()) {
                                    encryptedChat.seq_out = 1;
                                    i6 = -2;
                                    encryptedChat.seq_in = -2;
                                } else {
                                    encryptedChat.seq_in = -1;
                                }
                                i5 = message.seq_in;
                                if (i5 == 0 || message.seq_out != 0) {
                                    tL_decryptedMessageLayer.in_seq_no = i5;
                                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                                } else {
                                    if (i6 <= 0) {
                                        i6 += 2;
                                    }
                                    tL_decryptedMessageLayer.in_seq_no = i6;
                                    int i13 = encryptedChat.seq_out;
                                    tL_decryptedMessageLayer.out_seq_no = i13;
                                    encryptedChat.seq_out = i13 + 2;
                                    int i14 = encryptedChat.key_create_date;
                                    if (i14 == 0) {
                                        i14 = t7aVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < t7aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        t7aVar.o(encryptedChat);
                                    }
                                    cn7 messagesStorage = t7aVar.getMessagesStorage();
                                    messagesStorage.a.b(new kz6(messagesStorage, encryptedChat, z2, b3));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    cn7 messagesStorage2 = t7aVar.getMessagesStorage();
                                    messagesStorage2.a.b(new cn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (z21.a) {
                                    ug4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
                                }
                                int objectSize = tL_decryptedMessageLayer.getObjectSize();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
                                nativeByteBuffer.writeInt32(objectSize);
                                tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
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
                                boolean z7 = encryptedChat.admin_id == t7aVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.q(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                ey3 o = ey3.o(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) o.b, (byte[]) o.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (b6cVar == null) {
                                    s5e s5eVar2 = new s5e();
                                    s5eVar2.silent = message.silent;
                                    s5eVar2.data = nativeByteBuffer3;
                                    s5eVar2.random_id = decryptedMessage.random_id;
                                    a6c a6cVar = new a6c();
                                    s5eVar2.peer = a6cVar;
                                    a6cVar.chat_id = encryptedChat.id;
                                    a6cVar.access_hash = encryptedChat.access_hash;
                                    s5eVar2.file = b6cVar;
                                    s5eVar = s5eVar2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    t5e t5eVar = new t5e();
                                    t5eVar.data = nativeByteBuffer3;
                                    t5eVar.random_id = decryptedMessage.random_id;
                                    a6c a6cVar2 = new a6c();
                                    t5eVar.peer = a6cVar2;
                                    a6cVar2.chat_id = encryptedChat.id;
                                    a6cVar2.access_hash = encryptedChat.access_hash;
                                    s5eVar = t5eVar;
                                } else {
                                    r5e r5eVar = new r5e();
                                    r5eVar.silent = message.silent;
                                    r5eVar.data = nativeByteBuffer3;
                                    r5eVar.random_id = decryptedMessage.random_id;
                                    a6c a6cVar3 = new a6c();
                                    r5eVar.peer = a6cVar3;
                                    a6cVar3.chat_id = encryptedChat.id;
                                    a6cVar3.access_hash = encryptedChat.access_hash;
                                    s5eVar = r5eVar;
                                }
                                t7aVar.getConnectionsManager().sendRequest(s5eVar, new hp0(t7aVar, decryptedMessage, encryptedChat, message, dc7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z = true;
                            ug4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (z21.a) {
                    }
                    int objectSize2 = tL_decryptedMessageLayer.getObjectSize();
                    NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(objectSize2 + 4);
                    nativeByteBuffer4.writeInt32(objectSize2);
                    tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer4);
                    int length2 = nativeByteBuffer4.length();
                    nextInt = (length2 % 16 == 0 ? 16 - (length2 % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                    NativeByteBuffer nativeByteBuffer22 = new NativeByteBuffer(length2 + nextInt);
                    nativeByteBuffer4.position(0);
                    nativeByteBuffer22.writeBytes(nativeByteBuffer4);
                    if (nextInt != 0) {
                    }
                    byte[] bArr82 = new byte[16];
                    if (encryptedChat.admin_id == t7aVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.q(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    ey3 o2 = ey3.o(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) o2.b, (byte[]) o2.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (b6cVar == null) {
                    }
                    t7aVar.getConnectionsManager().sendRequest(s5eVar, new hp0(t7aVar, decryptedMessage, encryptedChat, message, dc7Var3, str14), 64);
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((h7b) obj7).Z((String) obj5, (lyb) obj4, new l5b((boolean[]) obj3, (nbf) obj2, (ubf) obj));
                break;
            case 19:
                b();
                break;
            case 20:
                c();
                break;
            default:
                x3f x3fVar = (x3f) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                x3fVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = h2f.L0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                x3fVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
                x3fVar.T.remove((v3f) obj2);
                ((tu) obj).run();
                break;
        }
    }

    public /* synthetic */ di7(yv1 yv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, ao1 ao1Var, String str, mr1 mr1Var) {
        this.a = (byte) 6;
        this.b = yv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = ao1Var;
        this.e = str;
        this.n = mr1Var;
    }

    public /* synthetic */ di7(kv1 kv1Var, ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, dc7 dc7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = kv1Var;
        this.c = zeVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = a7cVar;
        this.n = dc7Var;
        this.d = tL_error;
    }

    public /* synthetic */ di7(h7b h7bVar, TLObject tLObject, dc7 dc7Var, c7c c7cVar, ubf ubfVar, v41 v41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = h7bVar;
        this.f = tLObject;
        this.h = dc7Var;
        this.c = c7cVar;
        this.e = ubfVar;
        this.n = v41Var;
        this.d = tL_error;
    }

    public /* synthetic */ di7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ di7(TLRPC.TL_error tL_error, ubf ubfVar, TLObject tLObject, mk7 mk7Var, g7c g7cVar, e eVar, ubf ubfVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = ubfVar;
        this.h = tLObject;
        this.b = mk7Var;
        this.c = g7cVar;
        this.e = eVar;
        this.n = ubfVar2;
    }

    public /* synthetic */ di7(LaunchActivity launchActivity, ze zeVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, cpd cpdVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = zeVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = cpdVar;
    }
}
