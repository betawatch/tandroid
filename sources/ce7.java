// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ce7(hy hyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = hyVar;
        this.b = i;
        this.d = iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 5;
        UndoView undoView = null;
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                hg7 hg7Var = (hg7) this.c;
                int i2 = this.b;
                a9c a9cVar = (a9c) this.d;
                try {
                    long j = a9cVar.id;
                    if (n57.o4(a9cVar)) {
                        i2 = 5;
                    } else if (n57.r5(a9cVar)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + n57.E0(a9cVar)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + n57.M1(hg7Var.currentAccount, a9cVar)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + n57.E0(a9cVar)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + n57.E0(a9cVar)).stepThis().dispose();
                        hg7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + n57.E0(a9cVar)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    hg7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                ny0[] ny0VarArr = (ny0[]) this.d;
                String str = (String) rd7.w1(i3).r4.r3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                i4h.u(context, str);
                ny0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                v97 v97Var = (v97) this.d;
                iArr[0] = i4;
                v97Var.run();
                break;
            case 3:
                l lVar = (l) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new h87((Object) lVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                yld yldVar = (yld) this.c;
                jlb jlbVar = (jlb) this.d;
                rd7.w1(i6).o4(yldVar.users, false);
                mr0.b(i6).c(-jlbVar.id, yldVar.bot_id, yldVar.query_id, false);
                break;
            case 5:
                l lVar2 = (l) this.c;
                int i7 = this.b;
                fv fvVar = (fv) this.d;
                if (lVar2.M0 == i7 && lVar2.K0 != 0) {
                    ConnectionsManager.getInstance(lVar2.b0).cancelRequest(lVar2.K0, false);
                    lVar2.K0 = 0;
                }
                if (lVar2.R0 == fvVar) {
                    lVar2.R0 = null;
                    break;
                }
                break;
            case 6:
                hy hyVar = (hy) this.c;
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                hyVar.O = i8;
                hyVar.N = iArr2;
                hyVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                fq7[] fq7VarArr = (fq7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (fq7VarArr[0] != null) {
                    jq7.f(i9).n(fq7VarArr[0], 62);
                    fq7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                r51 r51Var = (r51) this.c;
                r51Var.b.add(this.b, (cib) this.d);
                jq7.f(r51Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                ny0[] ny0VarArr2 = (ny0[]) this.d;
                m0c m0cVar = new m0c();
                Uri parse = Uri.parse(str3);
                m0cVar.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                efi.g(LaunchActivity.N1, i10, m0cVar, false, null, null);
                ny0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                ku1 ku1Var = (ku1) this.c;
                int i11 = this.b;
                k00 k00Var = (k00) this.d;
                ku1Var.E0.C0(0, i11, null);
                if (!pm.J3(k00Var)) {
                    k00Var.clearFocus();
                    k00Var.requestFocus();
                }
                pm.i3(new ap1(k00Var, b2), 100L);
                break;
            case 13:
                ys1 ys1Var = (ys1) this.c;
                pl1 pl1Var = (pl1) this.d;
                int i12 = this.b;
                n57 messageObject = pl1Var.getMessageObject();
                ku1 ku1Var2 = ys1Var.a.U;
                ku1Var2.m(i12, messageObject.j1(), true, n57.E0(messageObject.k) == ku1Var2.i7 ? 1 : 0, true, 0);
                break;
            case 14:
                z12 z12Var = (z12) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof rdd) {
                    rdd rddVar = (rdd) tLObject;
                    z12Var.Q = rddVar.query_id;
                    z12Var.M.q(i13, rddVar.url, rddVar.same_origin);
                    pm.h3(z12Var.k0);
                    break;
                }
                break;
            case 15:
                szf.Y0(this.b, (ave) this.d, ((w32) this.c).getContext());
                break;
            case 16:
                s62 s62Var = (s62) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                s62Var.n0 = 0;
                s62Var.m0 = i14;
                if (view instanceof wre) {
                    s62Var.j0((wre) view, true);
                    break;
                } else {
                    s62Var.N.g(s62Var.X0);
                    break;
                }
            case 17:
                m82 m82Var = (m82) this.c;
                pn pnVar = (pn) this.d;
                int i15 = this.b;
                Editable text = m82Var.h.getText();
                int spanStart = text.getSpanStart(pnVar);
                int spanEnd = text.getSpanEnd(pnVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    m82Var.h.getText().delete(spanStart, spanEnd);
                    l82 l82Var = m82Var.h;
                    l82Var.setSelection(Math.min(i15 - i16, l82Var.getText().length()));
                    break;
                }
                break;
            case 18:
                is1 is1Var = (is1) this.c;
                int i17 = this.b;
                krb krbVar = (krb) this.d;
                dk3 dk3Var = (dk3) is1Var.o0;
                ArrayList arrayList2 = dk3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    dk3Var.W1.add(i17, krbVar);
                    dk3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                bk3 bk3Var = (bk3) this.c;
                krb krbVar2 = (krb) this.d;
                int i18 = this.b;
                ck3 ck3Var = bk3Var.h;
                dk3 dk3Var2 = bk3Var.i;
                dk3Var2.X1 = true;
                dk3Var2.getMessagesController().b(0, i18, krbVar2.id);
                dk3Var2.X1 = false;
                ArrayList Y0 = dk3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(krbVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = dk3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        dk3Var2.c5(true, true);
                        ck3Var.y.D();
                        ck3Var.b(true);
                        dk3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            dk3Var2.c5(true, true);
                            ck3Var.b(true);
                            dk3Var2.P2();
                            break;
                        } else {
                            if (!dk3Var2.W1.isEmpty()) {
                                dk3Var2.W1.remove(0);
                            }
                            ck3Var.y.D();
                            ck3Var.b(true);
                            break;
                        }
                    }
                } else {
                    ck3Var.b(false);
                    break;
                }
                break;
            case 20:
                uw9 uw9Var = (uw9) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = uw9Var.w0;
                uw9Var.r = null;
                if (i19 == uw9Var.h0) {
                    if (uw9Var.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(uw9Var.n, true);
                    }
                    m3e m3eVar = new m3e();
                    m3eVar.hashtag = str4;
                    m3eVar.limit = 3;
                    m3eVar.offset_peer = new z2c();
                    uw9Var.n = ConnectionsManager.getInstance(i20).sendRequest(m3eVar, new gc7((Object) uw9Var, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                co3 co3Var = (co3) this.d;
                jq7 f = jq7.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(co3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                cr3 cr3Var = (cr3) this.c;
                n57 n57Var = (n57) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = cr3Var.K;
                dsb I0 = n57Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    dsb I02 = ((n57) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        cr3Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                        if (i22 == 0) {
                            jq7.e().k(jq7.Y4, 1, md6.a0("MessageNotFound", null, 2131748158, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                v vVar = (v) this.c;
                xj6 xj6Var = (xj6) this.d;
                int i24 = this.b;
                e eVar = ((wy3) vVar.U2).l1;
                if (eVar instanceof ku1) {
                    ku1 ku1Var3 = (ku1) eVar;
                    ku1Var3.o6();
                    undoView = ku1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (xj6Var.m() == 1) {
                        undoView2.m(((krb) xj6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(xj6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                iw1 iw1Var = (iw1) this.c;
                bf[] bfVarArr = (bf[]) this.d;
                int i25 = this.b;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new ju0(iw1Var, i25, b));
                    bfVarArr[0].show();
                    break;
                }
                break;
            case 25:
                xg xgVar = (xg) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((fb4) xgVar.c).a(xgVar.b, i26, (ArrayList) xgVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) ab4.g.remove(Long.valueOf(((db4) obj).c));
                        if (runnable != null) {
                            pm.h3(runnable);
                        }
                    }
                    break;
                }
                break;
            case 26:
                ((FfmpegAudioWaveformLoader) this.c).lambda$new$0((String) this.d, this.b);
                break;
            case 27:
                ((FfmpegAudioWaveformLoader) this.c).lambda$receiveChunk$1((short[]) this.d, this.b);
                break;
            case 28:
                int i27 = this.b;
                e eVar2 = (e) this.c;
                xjf xjfVar = (xjf) this.d;
                n4e n4eVar = new n4e();
                vyb vybVar = new vyb();
                n4eVar.chatlist = vybVar;
                vybVar.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(n4eVar, new gc7((Object) eVar2, i27, (Object) xjfVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new wz2(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ ce7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ ce7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ce7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
