// default package

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k78 implements NativeLifecycleLock.NativeCallable, fg7, xj3, ya9, i42, te, sr9, cef, q9b, zo5, awf, yf7, h11, OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k78(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override // xj3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // fg7
    public final void a(String str) {
        a98 a98Var = (a98) this.b;
        i0d i0dVar = (i0d) this.c;
        e53 e53Var = (e53) this.d;
        f98 f98Var = a98Var.x;
        f98Var.getStoriesController().q(f98Var.f1, str, new rq6((Object) a98Var, (Object) i0dVar, (Object) e53Var, (byte) 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007d A[SYNTHETIC] */
    @Override // sr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        long insert;
        Cursor cursor;
        ur9 ur9Var;
        xf6 xf6Var;
        byte b = this.a;
        int i = 6;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        xf6 xf6Var2 = xf6.d;
        int i5 = 2;
        int i6 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i7 = 0;
        switch (b) {
            case 8:
                ur9 ur9Var2 = (ur9) obj4;
                nb0 nb0Var = (nb0) obj3;
                z24 z24Var = nb0Var.c;
                String str = nb0Var.a;
                pc0 pc0Var = (pc0) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long simpleQueryForLong = ur9Var2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * ur9Var2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                ob0 ob0Var = ur9Var2.d;
                if (simpleQueryForLong >= ob0Var.a) {
                    ur9Var2.f(1L, xf6Var2, str);
                    return -1L;
                }
                Long b2 = ur9.b(sQLiteDatabase, pc0Var);
                if (b2 != null) {
                    insert = b2.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", pc0Var.a);
                    contentValues.put("priority", Integer.valueOf(vo8.a(pc0Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = pc0Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i8 = ob0Var.e;
                byte[] bArr2 = z24Var.b;
                boolean z = bArr2.length <= i8;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(nb0Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(nb0Var.e));
                contentValues2.put("payload_encoding", z24Var.a.a);
                contentValues2.put("code", nb0Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", nb0Var.g);
                contentValues2.put("pseudonymous_id", nb0Var.h);
                contentValues2.put("experiment_ids_clear_blob", nb0Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", nb0Var.j);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int ceil = (int) Math.ceil(bArr2.length / i8);
                    for (int i9 = 1; i9 <= ceil; i9++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i9 - 1) * i8, Math.min(i9 * i8, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i9));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : DesugarCollections.unmodifiableMap(nb0Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 9:
                ur9 ur9Var3 = (ur9) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                pc0 pc0Var2 = (pc0) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(0);
                    int i10 = cursor2.getInt(7) != 0 ? i6 : 0;
                    mb0 mb0Var = new mb0();
                    mb0Var.h = new HashMap();
                    String string = cursor2.getString(i6);
                    if (string == null) {
                        tag.j("Null transportName");
                        return null;
                    }
                    mb0Var.a = string;
                    mb0Var.f = Long.valueOf(cursor2.getLong(i5));
                    mb0Var.g = Long.valueOf(cursor2.getLong(3));
                    if (i10 != 0) {
                        String string2 = cursor2.getString(4);
                        mb0Var.e = new z24(string2 == null ? ur9.f : new g34(string2), cursor2.getBlob(5));
                        ur9Var = ur9Var3;
                    } else {
                        String string3 = cursor2.getString(4);
                        g34 g34Var = string3 == null ? ur9.f : new g34(string3);
                        Cursor query = ur9Var3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int i11 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList2.add(blob);
                                i11 += blob.length;
                            }
                            byte[] bArr3 = new byte[i11];
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i12);
                                ur9 ur9Var4 = ur9Var3;
                                cursor = query;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, i13, bArr4.length);
                                    i13 += bArr4.length;
                                    i12++;
                                    query = cursor;
                                    ur9Var3 = ur9Var4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            ur9Var = ur9Var3;
                            query.close();
                            mb0Var.e = new z24(g34Var, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        mb0Var.c = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        mb0Var.d = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        mb0Var.b = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        mb0Var.i = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        mb0Var.j = cursor2.getBlob(11);
                    }
                    arrayList.add(new cc0(j, pc0Var2, mb0Var.b()));
                    ur9Var3 = ur9Var;
                    i5 = 2;
                    i6 = 1;
                }
                return null;
            default:
                ur9 ur9Var5 = (ur9) obj4;
                HashMap hashMap = (HashMap) obj3;
                m7g m7gVar = (m7g) obj2;
                ArrayList arrayList3 = (ArrayList) m7gVar.c;
                Cursor cursor3 = (Cursor) obj;
                ur9Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(i7);
                    int i14 = cursor3.getInt(1);
                    xf6 xf6Var3 = xf6.b;
                    if (i14 != 0) {
                        if (i14 == 1) {
                            xf6Var3 = xf6.c;
                        } else if (i14 == 2) {
                            xf6Var = xf6Var2;
                            long j2 = cursor3.getLong(2);
                            if (hashMap.containsKey(string4)) {
                                hashMap.put(string4, new ArrayList());
                            }
                            ((List) hashMap.get(string4)).add(new yf6(j2, xf6Var));
                            i = 6;
                            i2 = 5;
                            i3 = 4;
                            i4 = 3;
                            i7 = 0;
                        } else if (i14 == i4) {
                            xf6Var3 = xf6.e;
                        } else if (i14 == i3) {
                            xf6Var3 = xf6.f;
                        } else if (i14 == i2) {
                            xf6Var3 = xf6.h;
                        } else if (i14 == i) {
                            xf6Var3 = xf6.n;
                        } else {
                            e3i.a(Integer.valueOf(i14), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                    }
                    xf6Var = xf6Var3;
                    long j22 = cursor3.getLong(2);
                    if (hashMap.containsKey(string4)) {
                    }
                    ((List) hashMap.get(string4)).add(new yf6(j22, xf6Var));
                    i = 6;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    int i15 = ag6.c;
                    arrayList3.add(new ag6((String) entry2.getKey(), DesugarCollections.unmodifiableList((List) entry2.getValue())));
                }
                long a = ur9Var5.b.a();
                SQLiteDatabase a2 = ur9Var5.a();
                a2.beginTransaction();
                try {
                    Cursor rawQuery = a2.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        rawQuery.moveToNext();
                        xye xyeVar = new xye(rawQuery.getLong(0), a);
                        rawQuery.close();
                        a2.setTransactionSuccessful();
                        a2.endTransaction();
                        m7gVar.b = xyeVar;
                        m7gVar.d = new y25(new o2b(ur9Var5.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * ur9Var5.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), ob0.f.a));
                        m7gVar.e = (String) ur9Var5.e.get();
                        return new ti2((xye) m7gVar.b, DesugarCollections.unmodifiableList(arrayList3), (y25) m7gVar.d, (String) m7gVar.e);
                    } catch (Throwable th3) {
                        rawQuery.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    a2.endTransaction();
                    throw th4;
                }
        }
    }

    @Override // awf
    public final void b(bwf bwfVar) {
        ktf ktfVar = (ktf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        cwf cwfVar = (cwf) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            pm.r(ktfVar.V0);
            ktfVar.U0 = false;
            if (ktfVar.z0.isTouchExplorationEnabled()) {
                bwfVar.announceForAccessibility(voIPService.isFrontFaceCamera() ? md6.M0(2131754726, null) : md6.M0(2131754725, null));
            }
            cwfVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override // ya9
    public final void call() {
        h41 h41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    h41Var = null;
                } else {
                    try {
                        h41Var = new h41(obj2);
                    } catch (u41 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(h41Var);
                break;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new h41(new FailureResponse((Exception) obj2)));
                    break;
                } catch (u41 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        ch9 ch9Var = (ch9) this.b;
        em0 em0Var = (em0) this.c;
        f12 f12Var = (f12) this.d;
        if (fecVar == null || fecVar.geo == null) {
            return;
        }
        gh9 gh9Var = ch9Var.T.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        wjc wjcVar = (wjc) em0Var.b;
        wjcVar.geo = fecVar.geo;
        wjcVar.zoom = 15;
        if (wjcVar.w <= 0 || wjcVar.h <= 0) {
            wjcVar.w = 600;
            wjcVar.h = 400;
        }
        gh9 gh9Var2 = ch9Var.T.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        f12Var.V(true);
        ch9Var.T.post(new lg9(ch9Var, em0Var, (byte) 0));
    }

    @Override // cef
    public final void e(yyb yybVar) {
        ((m1a) this.b).U0((w8d) this.c, yybVar, (TwoStepVerificationActivity) this.d);
    }

    @Override // q9b
    public final void m(Canvas canvas, RectF rectF, float f) {
        bha bhaVar = (bha) this.b;
        h79 h79Var = (h79) this.c;
        int[] iArr = (int[]) this.d;
        bhaVar.d(canvas, rectF, f);
        bhaVar.g(canvas, rectF, f);
        if (bhaVar.h) {
            bhaVar.c(canvas, rectF, f);
        } else {
            bhaVar.f(canvas, rectF, f);
        }
        if (h79Var != null && h79Var.e0 && h79Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            h79Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // yf7
    public final void o(boolean z) {
        jlb jlbVar = (jlb) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        efi.l(jlbVar, null, true, null, eVar.getParentActivity(), eVar, (l5) this.d);
    }

    @Override // h11
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((jc2) this.c, (NativeInstance) this.d);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ll2 ll2Var = (ll2) this.b;
        e61 e61Var = (e61) this.c;
        int[] iArr = (int[]) this.d;
        xc4.b("wear-auth: /answer delivered to " + ((String) ll2Var.e));
        int i = 0;
        e61Var.setLoading(false);
        int i2 = iArr[0];
        ArrayList arrayList = (ArrayList) ll2Var.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            ave resourceProvider = T != null ? T.getResourceProvider() : null;
            ny0 ny0Var = o5g.c;
            if (ny0Var != null) {
                ny0Var.dismiss();
                o5g.c = null;
            }
            ny0 g = s98.g(1, resourceProvider, context, false);
            n5g n5gVar = new n5g(context);
            g.Q = n5gVar;
            LinearLayout j = s98.j(context, 1);
            n5gVar.addView(j, f2i.e(-1, -1, jq7.D1));
            TextView b = wdi.b(context, 20.0f, eve.d5, true, resourceProvider);
            s98.o(b, 17, null, 2131742194);
            j.addView(b, f2i.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            while (i < arrayList.size()) {
                hw3 f = lw3.f((String) arrayList.get(i));
                ImageView imageView = new ImageView(context);
                imageView.setImageDrawable(f);
                jq7.i(imageView);
                int M = pm.M(80.0f);
                int i3 = eve.xi;
                ShapeDrawable I = eve.I(M, eve.q1(0.15f, eve.u0(i3, resourceProvider)));
                bwe K = fwe.K(0.15f, i3);
                imageView.setBackground(I);
                fwe.j(imageView, I, K, null, resourceProvider);
                linearLayout.addView(imageView, f2i.k(i == 0 ? 0.0f : 5.0f, 0.0f, 0.0f, 0.0f, 80, 80));
                i++;
            }
            j.addView(linearLayout, f2i.t(-2, -2, 49, 32, 12, 32, 12));
            e61 g2 = dja.g(24, resourceProvider, context, true);
            g2.setText(md6.M0(2131742193, null));
            j.addView(g2, f2i.t(-1, 48, 7, 12, 12, 12, 8));
            int i4 = eve.U6;
            g.q0(i4);
            g.G(i4);
            o5g.c = g;
            g.show();
            g2.setOnClickListener(new ag((Object) g2, i2, (Object) g, (byte) 23));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ui9 ui9Var = (ui9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (ui9Var.a) {
                        case 0:
                            yq yqVar = ui9Var.b;
                            ixb ixbVar = new ixb();
                            ixbVar.url = trim2;
                            yqVar.e(trim, ixbVar);
                            break;
                        default:
                            yq yqVar2 = ui9Var.b;
                            exb exbVar = new exb();
                            exbVar.copy_text = trim2;
                            yqVar2.e(trim, exbVar);
                            break;
                    }
                }
                break;
            case 12:
                i88 i88Var = (i88) obj2;
                qfb qfbVar = (qfb) obj;
                wxd wxdVar = new wxd();
                wxdVar.hash = qfbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ((SessionsActivity) i88Var.b)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(wxdVar, new c87(i88Var, qfbVar, (byte) 25));
                ((db1) ((ps) obj3).e).dismiss();
                break;
            case 13:
                yga ygaVar = (yga) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((a3b) obj2).F(arrayList);
                d41.b0(ygaVar.k1).Q(R.raw.ic_delete, 36, md6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                ygaVar.E(false);
                break;
            case 16:
                ((j7b) obj3).C0((h7b) obj2, (Runnable) obj, true);
                break;
            case 17:
                c0 c0Var = (c0) obj3;
                if (eve.i0(((d0) obj2).d, (cve) obj, true)) {
                    eve.s1(false, false);
                    eve.K1(eve.I, c0Var.e.f == 1, -1, null);
                    break;
                }
                break;
            case 22:
                f2g f2gVar = (f2g) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                n6i.a(cVar.a, new vb((byte) 7), null, null, null, new bq0(cVar, new x1g(f2gVar, (f2gVar.getParentLayout() == null || f2gVar.getParentLayout().getFragmentStack().size() <= 1) ? null : (org.telegram.ui.ActionBar.e) f2gVar.getParentLayout().getFragmentStack().get(f2gVar.getParentLayout().getFragmentStack().size() - 2), b2), (byte) 4), false, true, new s24((c55) null, (a55) null));
                break;
            case 23:
                c cVar2 = (c) obj2;
                o11 h = bfVar.h(i, true, true);
                h.d();
                c2g c2gVar = new c2g((f2g) obj3, h, objArr == true ? 1 : 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p((Object) cVar2, (Object) c2gVar, obj, (byte) 18));
                break;
            default:
                b3g b3gVar = (b3g) obj3;
                u32 u32Var = (u32) obj2;
                gg2 gg2Var = (gg2) obj;
                b3gVar.getClass();
                if (u32Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim3 = u32Var.getText().toString().trim();
                    b3gVar.k0 = TextUtils.isEmpty(trim3) ? null : trim3;
                    b3gVar.l0 = !gg2Var.b();
                    boolean isEmpty = TextUtils.isEmpty(b3gVar.k0);
                    TextView textView = b3gVar.T;
                    if (isEmpty) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(b3gVar.k0);
                        b3gVar.T.setVisibility(0);
                    }
                    b3gVar.M0();
                    bfVar.dismiss();
                    b3gVar.A0();
                    break;
                } else {
                    int i3 = -b3gVar.s0;
                    b3gVar.s0 = i3;
                    pm.F3(i3, u32Var, null);
                    break;
                }
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        long j;
        int i3;
        klb klbVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                ku1 ku1Var = (ku1) obj;
                PhotoViewer photoViewer = ((td8) obj3).b;
                if (arrayList.size() > 1 || ((gg7) arrayList.get(0)).a == yhf.h(photoViewer.X).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((gg7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            u6a.B(photoViewer.X).q0(s6a.f(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        u6a.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    dk3Var.finishFragment();
                    if (ku1Var != null) {
                        ku1Var.o6();
                        UndoView undoView = ku1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((gg7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                                break;
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                                break;
                            }
                        }
                    }
                } else {
                    gg7 gg7Var = (gg7) arrayList.get(0);
                    long j3 = gg7Var.a;
                    Bundle m = sr2.m("scrollToTopOnResume", true);
                    if (pth.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (pth.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    ku1 ku1Var2 = new ku1(m);
                    if (gg7Var.b != 0) {
                        dp4.a(ku1Var2, gg7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(ku1Var2, true, false)) {
                        ku1Var2.tc(arrayList2);
                        break;
                    } else {
                        dk3Var.finishFragment();
                        break;
                    }
                }
                break;
            case 3:
                zs8 zs8Var = (zs8) obj3;
                w8d w8dVar = (w8d) obj2;
                dk3 dk3Var2 = (dk3) obj;
                long j4 = ((gg7) arrayList.get(0)).a;
                ProfileActivity profileActivity = zs8Var.b;
                i3 = ((org.telegram.ui.ActionBar.e) profileActivity).currentAccount;
                jlb O0 = rd7.w1(i3).O0(Long.valueOf(-j4));
                if (O0 == null || (!O0.creator && ((klbVar = O0.admin_rights) == null || !klbVar.add_admins))) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = md6.M0(2131754456, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.a0("AddMembersAlertNamesText", null, 2131754392, hif.r(w8dVar), O0 == null ? "" : O0.title));
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    alertDialog$Builder.j(md6.M0(2131754456, null), new un1((Object) zs8Var, j4, (org.telegram.ui.ActionBar.e) dk3Var, (Object) w8dVar, (byte) 8));
                    profileActivity.showDialog(bfVar);
                    break;
                } else {
                    profileActivity.getMessagesController().I(O0, w8dVar, new tt0((Object) zs8Var, j4, (Object) dk3Var2, (byte) 7));
                    break;
                }
                break;
            default:
                bta btaVar = (bta) obj3;
                kxc kxcVar = (kxc) obj2;
                dk3 dk3Var3 = (dk3) obj;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    long j5 = ((gg7) arrayList.get(0)).a;
                    Long l = (Long) le2.e(btaVar.a).r.get(kxcVar.slug);
                    long longValue = l != null ? l.longValue() : 0L;
                    if (longValue != 0 && longValue != j5) {
                        sk.k0(btaVar.getContext(), btaVar.K0, btaVar.a, kxcVar, longValue, new n29((Object) btaVar, j5, (Object) kxcVar, (Object) dk3Var3, (byte) 4));
                        break;
                    } else {
                        le2.e(btaVar.a).q(j5, new kwe(null, kxcVar.slug), null, true);
                        dk3Var3.presentFragment(ku1.ra(j5), true);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        zxe zxeVar = (zxe) this.b;
        ae2 ae2Var = (ae2) this.c;
        mbd mbdVar = (mbd) this.d;
        xo5 o = imageReceiver.o();
        if (!z || o == null || (bitmap = o.c) == null) {
            return;
        }
        Drawable drawable = ae2Var.b;
        if (drawable instanceof gi7) {
            gi7 gi7Var = (gi7) drawable;
            nbd nbdVar = mbdVar.settings;
            gi7Var.v((nbdVar == null || nbdVar.intensity >= 0) ? 100 : -100, zxe.f(bitmap));
            gi7Var.w(zxeVar.P);
            zxeVar.invalidate();
        }
    }

    public /* synthetic */ k78(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
