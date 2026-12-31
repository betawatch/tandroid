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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rg7(iy iyVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = iyVar;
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
                wi7 wi7Var = (wi7) this.c;
                int i2 = this.b;
                fac facVar = (fac) this.d;
                try {
                    long j = facVar.id;
                    if (z77.o4(facVar)) {
                        i2 = 5;
                    } else if (z77.r5(facVar)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + z77.E0(facVar)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + z77.M1(wi7Var.currentAccount, facVar)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        wi7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + z77.E0(facVar)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    wi7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                sy0[] sy0VarArr = (sy0[]) this.d;
                String str = (String) gg7.w1(i3).r4.r3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                j4h.u(context, str);
                sy0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                ic7 ic7Var = (ic7) this.d;
                iArr[0] = i4;
                ic7Var.run();
                break;
            case 3:
                l lVar = (l) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new ua7((Object) lVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                uld uldVar = (uld) this.c;
                iqb iqbVar = (iqb) this.d;
                gg7.w1(i6).o4(uldVar.users, false);
                pr0.b(i6).c(-iqbVar.id, uldVar.bot_id, uldVar.query_id, false);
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
                iy iyVar = (iy) this.c;
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                iyVar.O = i8;
                iyVar.N = iArr2;
                iyVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                ss7[] ss7VarArr = (ss7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (ss7VarArr[0] != null) {
                    ws7.f(i9).n(ss7VarArr[0], 62);
                    ss7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                x51 x51Var = (x51) this.c;
                x51Var.b.add(this.b, (lnb) this.d);
                ws7.f(x51Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                sy0[] sy0VarArr2 = (sy0[]) this.d;
                f2c f2cVar = new f2c();
                Uri parse = Uri.parse(str3);
                f2cVar.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                pei.g(LaunchActivity.N1, i10, f2cVar, false, null, null);
                sy0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                wu1 wu1Var = (wu1) this.c;
                int i11 = this.b;
                l00 l00Var = (l00) this.d;
                wu1Var.E0.C0(0, i11, null);
                if (!pm.J3(l00Var)) {
                    l00Var.clearFocus();
                    l00Var.requestFocus();
                }
                pm.i3(new hp1(l00Var, b2), 100L);
                break;
            case 13:
                ht1 ht1Var = (ht1) this.c;
                wl1 wl1Var = (wl1) this.d;
                int i12 = this.b;
                z77 messageObject = wl1Var.getMessageObject();
                wu1 wu1Var2 = ht1Var.a.U;
                wu1Var2.k(i12, messageObject.j1(), true, z77.E0(messageObject.k) == wu1Var2.i7 ? 1 : 0, true, 0);
                break;
            case 14:
                m22 m22Var = (m22) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof odd) {
                    odd oddVar = (odd) tLObject;
                    m22Var.Q = oddVar.query_id;
                    m22Var.M.q(i13, oddVar.url, oddVar.same_origin);
                    pm.h3(m22Var.k0);
                    break;
                }
                break;
            case 15:
                wzf.Y0(this.b, (wue) this.d, ((j42) this.c).getContext());
                break;
            case 16:
                i72 i72Var = (i72) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                i72Var.n0 = 0;
                i72Var.m0 = i14;
                if (view instanceof rre) {
                    i72Var.i0((rre) view, true);
                    break;
                } else {
                    i72Var.N.g(i72Var.X0);
                    break;
                }
            case 17:
                f92 f92Var = (f92) this.c;
                pn pnVar = (pn) this.d;
                int i15 = this.b;
                Editable text = f92Var.h.getText();
                int spanStart = text.getSpanStart(pnVar);
                int spanEnd = text.getSpanEnd(pnVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    f92Var.h.getText().delete(spanStart, spanEnd);
                    c92 c92Var = f92Var.h;
                    c92Var.setSelection(Math.min(i15 - i16, c92Var.getText().length()));
                    break;
                }
                break;
            case 18:
                rs1 rs1Var = (rs1) this.c;
                int i17 = this.b;
                qub qubVar = (qub) this.d;
                jl3 jl3Var = (jl3) rs1Var.o0;
                ArrayList arrayList2 = jl3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    jl3Var.W1.add(i17, qubVar);
                    jl3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                hl3 hl3Var = (hl3) this.c;
                qub qubVar2 = (qub) this.d;
                int i18 = this.b;
                il3 il3Var = hl3Var.h;
                jl3 jl3Var2 = hl3Var.i;
                jl3Var2.X1 = true;
                jl3Var2.getMessagesController().b(0, i18, qubVar2.id);
                jl3Var2.X1 = false;
                ArrayList Y0 = jl3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(qubVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = jl3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        jl3Var2.c5(true, true);
                        il3Var.y.D();
                        il3Var.b(true);
                        jl3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            jl3Var2.c5(true, true);
                            il3Var.b(true);
                            jl3Var2.P2();
                            break;
                        } else {
                            if (!jl3Var2.W1.isEmpty()) {
                                jl3Var2.W1.remove(0);
                            }
                            il3Var.y.D();
                            il3Var.b(true);
                            break;
                        }
                    }
                } else {
                    il3Var.b(false);
                    break;
                }
                break;
            case 20:
                in3 in3Var = (in3) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = in3Var.w0;
                in3Var.r = null;
                if (i19 == in3Var.h0) {
                    if (in3Var.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(in3Var.n, true);
                    }
                    h3e h3eVar = new h3e();
                    h3eVar.flags |= 1;
                    h3eVar.hashtag = str4;
                    h3eVar.limit = 3;
                    h3eVar.offset_peer = new p4c();
                    in3Var.n = ConnectionsManager.getInstance(i20).sendRequest(h3eVar, new ue7((Object) in3Var, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                lp3 lp3Var = (lp3) this.d;
                ws7 f = ws7.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(lp3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                ls3 ls3Var = (ls3) this.c;
                z77 z77Var = (z77) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = ls3Var.K;
                TLRPC.Document I0 = z77Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((z77) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        ls3Var.getNotificationCenter().k(ws7.k5, new Object[0]);
                        if (i22 == 0) {
                            ws7.e().k(ws7.Y4, 1, rf6.a0("MessageNotFound", null, 2131748158, new Object[0]));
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
                bm6 bm6Var = (bm6) this.d;
                int i24 = this.b;
                e eVar = ((l04) vVar.U2).l1;
                if (eVar instanceof wu1) {
                    wu1 wu1Var3 = (wu1) eVar;
                    wu1Var3.o6();
                    undoView = wu1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (bm6Var.m() == 1) {
                        undoView2.m(((qub) bm6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(bm6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                uw1 uw1Var = (uw1) this.c;
                bf[] bfVarArr = (bf[]) this.d;
                int i25 = this.b;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new mu0(uw1Var, i25, b));
                    bfVarArr[0].show();
                    break;
                }
                break;
            case 25:
                ug ugVar = (ug) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((yc4) ugVar.c).a(ugVar.b, i26, (ArrayList) ugVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) sc4.g.remove(Long.valueOf(((vc4) obj).c));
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
                yjf yjfVar = (yjf) this.d;
                i4e i4eVar = new i4e();
                q0c q0cVar = new q0c();
                i4eVar.chatlist = q0cVar;
                q0cVar.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(i4eVar, new ue7((Object) eVar2, i27, (Object) yjfVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new w03(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ rg7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ rg7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ rg7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
