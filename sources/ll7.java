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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ll7(my myVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = myVar;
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
                xl7 xl7Var = (xl7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (xa7.n4(message)) {
                        i2 = 5;
                    } else if (xa7.q5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + xa7.E0(message)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + xa7.M1(xl7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        xl7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + xa7.E0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    xl7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                String str = (String) gj7.w1(i3).r4.p3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                e21.u(context, str);
                dz0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                cf7 cf7Var = (cf7) this.d;
                iArr[0] = i4;
                cf7Var.run();
                break;
            case 3:
                l lVar = (l) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new qd7((Object) lVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                tad tadVar = (tad) this.c;
                tub tubVar = (tub) this.d;
                gj7.w1(i6).q4(tadVar.users, false);
                xr0.b(i6).c(-tubVar.id, tadVar.bot_id, tadVar.query_id, false);
                break;
            case 5:
                l lVar2 = (l) this.c;
                int i7 = this.b;
                ev evVar = (ev) this.d;
                if (lVar2.M0 == i7 && lVar2.K0 != 0) {
                    ConnectionsManager.getInstance(lVar2.b0).cancelRequest(lVar2.K0, false);
                    lVar2.K0 = 0;
                }
                if (lVar2.R0 == evVar) {
                    lVar2.R0 = null;
                    break;
                }
                break;
            case 6:
                my myVar = (my) this.c;
                int i8 = this.b;
                int[] iArr2 = (int[]) this.d;
                myVar.O = i8;
                myVar.N = iArr2;
                myVar.Q.d0();
                break;
            case 7:
                int[] iArr3 = (int[]) this.c;
                int i9 = this.b;
                uv7[] uv7VarArr = (uv7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (uv7VarArr[0] != null) {
                    yv7.f(i9).n(uv7VarArr[0], 62);
                    uv7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                i61 i61Var = (i61) this.c;
                i61Var.b.add(this.b, (wrb) this.d);
                yv7.f(i61Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                dz0[] dz0VarArr2 = (dz0[]) this.d;
                k4c k4cVar = new k4c();
                Uri parse = Uri.parse(str3);
                k4cVar.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                yhf.g(LaunchActivity.N1, i10, k4cVar, false, null, null);
                dz0VarArr2[0].dismiss();
                break;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                break;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                break;
            case 12:
                yv1 yv1Var = (yv1) this.c;
                int i11 = this.b;
                p00 p00Var = (p00) this.d;
                yv1Var.E0.C0(0, i11, null);
                if (!nm.J3(p00Var)) {
                    p00Var.clearFocus();
                    p00Var.requestFocus();
                }
                nm.i3(new yp1(p00Var, b2), 100L);
                break;
            case 13:
                eu1 eu1Var = (eu1) this.c;
                om1 om1Var = (om1) this.d;
                int i12 = this.b;
                xa7 messageObject = om1Var.getMessageObject();
                yv1 yv1Var2 = eu1Var.a.U;
                yv1Var2.l(i12, messageObject.j1(), true, xa7.E0(messageObject.k) == yv1Var2.i7 ? 1 : 0, true, 0);
                break;
            case 14:
                p32 p32Var = (p32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof s2d) {
                    s2d s2dVar = (s2d) tLObject;
                    p32Var.Q = s2dVar.query_id;
                    p32Var.M.q(i13, s2dVar.url, s2dVar.same_origin);
                    nm.h3(p32Var.k0);
                    break;
                }
                break;
            case 15:
                cof.Y0(this.b, (wie) this.d, ((m52) this.c).getContext());
                break;
            case 16:
                o82 o82Var = (o82) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                o82Var.n0 = 0;
                o82Var.m0 = i14;
                if (view instanceof tfe) {
                    o82Var.j0((tfe) view, true);
                    break;
                } else {
                    o82Var.N.g(o82Var.X0);
                    break;
                }
            case 17:
                la2 la2Var = (la2) this.c;
                nn nnVar = (nn) this.d;
                int i15 = this.b;
                Editable text = la2Var.h.getText();
                int spanStart = text.getSpanStart(nnVar);
                int spanEnd = text.getSpanEnd(nnVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    la2Var.h.getText().delete(spanStart, spanEnd);
                    ia2 ia2Var = la2Var.h;
                    ia2Var.setSelection(Math.min(i15 - i16, ia2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                nt1 nt1Var = (nt1) this.c;
                int i17 = this.b;
                yxb yxbVar = (yxb) this.d;
                zm3 zm3Var = (zm3) nt1Var.o0;
                ArrayList arrayList2 = zm3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    zm3Var.W1.add(i17, yxbVar);
                    zm3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                xm3 xm3Var = (xm3) this.c;
                yxb yxbVar2 = (yxb) this.d;
                int i18 = this.b;
                ym3 ym3Var = xm3Var.h;
                zm3 zm3Var2 = xm3Var.i;
                zm3Var2.X1 = true;
                zm3Var2.getMessagesController().b(0, i18, yxbVar2.id);
                zm3Var2.X1 = false;
                ArrayList Y0 = zm3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(yxbVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = zm3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        zm3Var2.c5(true, true);
                        ym3Var.y.D();
                        ym3Var.b(true);
                        zm3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            zm3Var2.c5(true, true);
                            ym3Var.b(true);
                            zm3Var2.P2();
                            break;
                        } else {
                            if (!zm3Var2.W1.isEmpty()) {
                                zm3Var2.W1.remove(0);
                            }
                            ym3Var.y.D();
                            ym3Var.b(true);
                            break;
                        }
                    }
                } else {
                    ym3Var.b(false);
                    break;
                }
                break;
            case 20:
                i5a i5aVar = (i5a) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = i5aVar.w0;
                i5aVar.r = null;
                if (i19 == i5aVar.h0) {
                    if (i5aVar.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(i5aVar.n, true);
                    }
                    krd krdVar = new krd();
                    krdVar.flags |= 1;
                    krdVar.hashtag = str4;
                    krdVar.limit = 3;
                    krdVar.offset_peer = new x5c();
                    i5aVar.n = ConnectionsManager.getInstance(i20).sendRequest(krdVar, new uh7((Object) i5aVar, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                ar3 ar3Var = (ar3) this.d;
                yv7 f = yv7.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(ar3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                au3 au3Var = (au3) this.c;
                xa7 xa7Var = (xa7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = au3Var.K;
                TLRPC.Document I0 = xa7Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((xa7) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        au3Var.getNotificationCenter().k(yv7.k5, new Object[0]);
                        if (i22 == 0) {
                            yv7.e().k(yv7.Y4, 1, ki6.a0("MessageNotFound", null, 2131748191, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                u14 u14Var = (u14) this.c;
                xo6 xo6Var = (xo6) this.d;
                int i24 = this.b;
                e eVar = u14Var.T2.l1;
                if (eVar instanceof yv1) {
                    yv1 yv1Var3 = (yv1) eVar;
                    yv1Var3.o6();
                    undoView = yv1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (xo6Var.m() == 1) {
                        undoView2.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(xo6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                r44 r44Var = (r44) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i25 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(r44Var, i25, b));
                    zeVarArr[0].show();
                    break;
                }
                break;
            case 25:
                tg tgVar = (tg) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((af4) tgVar.c).a(tgVar.b, i26, (ArrayList) tgVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) ue4.g.remove(Long.valueOf(((xe4) obj).c));
                        if (runnable != null) {
                            nm.h3(runnable);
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
                d8f d8fVar = (d8f) this.d;
                lsd lsdVar = new lsd();
                v2c v2cVar = new v2c();
                lsdVar.chatlist = v2cVar;
                v2cVar.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(lsdVar, new uh7((Object) eVar2, i27, (Object) d8fVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new k23(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ ll7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ ll7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ll7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
