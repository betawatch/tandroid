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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qm7(my myVar, int i, int[] iArr, int[] iArr2) {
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
                cn7 cn7Var = (cn7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (dc7.o4(message)) {
                        i2 = 5;
                    } else if (dc7.r5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + dc7.E0(message)).stepThis().dispose();
                        break;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + dc7.M1(cn7Var.currentAccount, message)).stepThis().dispose();
                        break;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        break;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        cn7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + dc7.E0(message)).stepThis().dispose();
                        break;
                    }
                } catch (Exception e) {
                    cn7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                String str = (String) mk7.w1(i3).r4.r3.g;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                f21.u(context, str);
                dz0VarArr[0].dismiss();
                break;
            case 2:
                int[] iArr = (int[]) this.c;
                int i4 = this.b;
                jg7 jg7Var = (jg7) this.d;
                iArr[0] = i4;
                jg7Var.run();
                break;
            case 3:
                l lVar = (l) this.c;
                String str2 = (String) this.d;
                int i5 = this.b;
                HashMap hashMap = new HashMap(lVar.y0[0].c.x);
                ArrayList arrayList = new ArrayList(lVar.y0[0].c.y);
                lVar.a1 = null;
                Utilities.g.b(new xe7((Object) lVar, (Object) arrayList, (Object) hashMap, (Object) str2, i5, (byte) 4));
                break;
            case 4:
                int i6 = this.b;
                ndd nddVar = (ndd) this.c;
                bxb bxbVar = (bxb) this.d;
                mk7.w1(i6).o4(nddVar.users, false);
                xr0.b(i6).c(-bxbVar.id, nddVar.bot_id, nddVar.query_id, false);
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
                ax7[] ax7VarArr = (ax7[]) this.d;
                if (iArr3[0] >= 0) {
                    ConnectionsManager.getInstance(i9).cancelRequest(iArr3[0], true);
                    iArr3[0] = -1;
                }
                if (ax7VarArr[0] != null) {
                    ex7.f(i9).n(ax7VarArr[0], 62);
                    ax7VarArr[0] = null;
                    break;
                }
                break;
            case 8:
                j61 j61Var = (j61) this.c;
                j61Var.b.add(this.b, (eub) this.d);
                ex7.f(j61Var.a).k(128, new Object[0]);
                break;
            case 9:
                String str3 = (String) this.c;
                int i10 = this.b;
                dz0[] dz0VarArr2 = (dz0[]) this.d;
                b7c b7cVar = new b7c();
                Uri parse = Uri.parse(str3);
                b7cVar.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                ulf.g(LaunchActivity.N1, i10, b7cVar, false, null, null);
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
                nm.i3(new aq1(p00Var, b2), 100L);
                break;
            case 13:
                fu1 fu1Var = (fu1) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i12 = this.b;
                dc7 messageObject = pm1Var.getMessageObject();
                yv1 yv1Var2 = fu1Var.a.U;
                yv1Var2.l(i12, messageObject.j1(), true, dc7.E0(messageObject.k) == yv1Var2.i7 ? 1 : 0, true, 0);
                break;
            case 14:
                q32 q32Var = (q32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i13 = this.b;
                if (tLObject instanceof m5d) {
                    m5d m5dVar = (m5d) tLObject;
                    q32Var.Q = m5dVar.query_id;
                    q32Var.M.q(i13, m5dVar.url, m5dVar.same_origin);
                    nm.h3(q32Var.k0);
                    break;
                }
                break;
            case 15:
                wrf.Y0(this.b, (ule) this.d, ((n52) this.c).getContext());
                break;
            case 16:
                p82 p82Var = (p82) this.c;
                int i14 = this.b;
                View view = (View) this.d;
                p82Var.n0 = 0;
                p82Var.m0 = i14;
                if (view instanceof pie) {
                    p82Var.j0((pie) view, true);
                    break;
                } else {
                    p82Var.N.g(p82Var.X0);
                    break;
                }
            case 17:
                ma2 ma2Var = (ma2) this.c;
                nn nnVar = (nn) this.d;
                int i15 = this.b;
                Editable text = ma2Var.h.getText();
                int spanStart = text.getSpanStart(nnVar);
                int spanEnd = text.getSpanEnd(nnVar);
                int i16 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ma2Var.h.getText().delete(spanStart, spanEnd);
                    ja2 ja2Var = ma2Var.h;
                    ja2Var.setSelection(Math.min(i15 - i16, ja2Var.getText().length()));
                    break;
                }
                break;
            case 18:
                pt1 pt1Var = (pt1) this.c;
                int i17 = this.b;
                g0c g0cVar = (g0c) this.d;
                an3 an3Var = (an3) pt1Var.o0;
                ArrayList arrayList2 = an3Var.W1;
                if (arrayList2 != null && i17 >= 0 && i17 < arrayList2.size()) {
                    an3Var.W1.add(i17, g0cVar);
                    an3Var.i0[0].b(true);
                    break;
                }
                break;
            case 19:
                ym3 ym3Var = (ym3) this.c;
                g0c g0cVar2 = (g0c) this.d;
                int i18 = this.b;
                zm3 zm3Var = ym3Var.h;
                an3 an3Var2 = ym3Var.i;
                an3Var2.X1 = true;
                an3Var2.getMessagesController().b(0, i18, g0cVar2.id);
                an3Var2.X1 = false;
                ArrayList Y0 = an3Var2.getMessagesController().Y0(0);
                int indexOf = Y0.indexOf(g0cVar2);
                if (indexOf >= 0) {
                    ArrayList Y02 = an3Var2.getMessagesController().Y0(1);
                    if (!Y02.isEmpty() || indexOf != 1) {
                        an3Var2.c5(true, true);
                        zm3Var.y.D();
                        zm3Var.b(true);
                        an3Var2.P2();
                    }
                    if (Y02.isEmpty()) {
                        Y0.remove(0);
                        if (indexOf == 1) {
                            an3Var2.c5(true, true);
                            zm3Var.b(true);
                            an3Var2.P2();
                            break;
                        } else {
                            if (!an3Var2.W1.isEmpty()) {
                                an3Var2.W1.remove(0);
                            }
                            zm3Var.y.D();
                            zm3Var.b(true);
                            break;
                        }
                    }
                } else {
                    zm3Var.b(false);
                    break;
                }
                break;
            case 20:
                e7a e7aVar = (e7a) this.c;
                int i19 = this.b;
                String str4 = (String) this.d;
                int i20 = e7aVar.w0;
                e7aVar.r = null;
                if (i19 == e7aVar.h0) {
                    if (e7aVar.n >= 0) {
                        ConnectionsManager.getInstance(i20).cancelRequest(e7aVar.n, true);
                    }
                    fud fudVar = new fud();
                    fudVar.flags |= 1;
                    fudVar.hashtag = str4;
                    fudVar.limit = 3;
                    fudVar.offset_peer = new o8c();
                    e7aVar.n = ConnectionsManager.getInstance(i20).sendRequest(fudVar, new zi7((Object) e7aVar, i19, (Object) str4, (byte) 4));
                    break;
                }
                break;
            case 21:
                int i21 = this.b;
                int[] iArr4 = (int[]) this.c;
                br3 br3Var = (br3) this.d;
                ex7 f = ex7.f(i21);
                int length = iArr4.length;
                while (b2 < length) {
                    f.n(br3Var, iArr4[b2]);
                    b2++;
                }
                break;
            case 22:
                bu3 bu3Var = (bu3) this.c;
                dc7 dc7Var = (dc7) this.d;
                int i22 = this.b;
                ArrayList arrayList3 = bu3Var.K;
                TLRPC.Document I0 = dc7Var.I0();
                for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                    TLRPC.Document I02 = ((dc7) arrayList3.get(i23)).I0();
                    if (I02 == null || (I0 != null && I02.id == I0.id)) {
                        arrayList3.remove(i23);
                        bu3Var.getNotificationCenter().k(ex7.k5, new Object[0]);
                        if (i22 == 0) {
                            ex7.e().k(ex7.Y4, 1, fj6.a0("MessageNotFound", null, 2131748158, new Object[0]));
                            break;
                        } else if (i22 == -1) {
                            LaunchActivity.E(2);
                            break;
                        }
                    }
                }
                break;
            case 23:
                v14 v14Var = (v14) this.c;
                sp6 sp6Var = (sp6) this.d;
                int i24 = this.b;
                e eVar = v14Var.T2.l1;
                if (eVar instanceof yv1) {
                    yv1 yv1Var3 = (yv1) eVar;
                    yv1Var3.o6();
                    undoView = yv1Var3.R3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).P;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (sp6Var.m() == 1) {
                        undoView2.m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i24), 53);
                        break;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(sp6Var.m()), null, null);
                        break;
                    }
                }
                break;
            case 24:
                s44 s44Var = (s44) this.c;
                ze[] zeVarArr = (ze[]) this.d;
                int i25 = this.b;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new xu0(s44Var, i25, b));
                    zeVarArr[0].show();
                    break;
                }
                break;
            case 25:
                tg tgVar = (tg) this.c;
                int i26 = this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ((bf4) tgVar.c).a(tgVar.b, i26, (ArrayList) tgVar.d);
                if (i26 != -4 && i26 < 0) {
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        Runnable runnable = (Runnable) ve4.g.remove(Long.valueOf(((ye4) obj).c));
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
                ubf ubfVar = (ubf) this.d;
                gvd gvdVar = new gvd();
                m5c m5cVar = new m5c();
                gvdVar.chatlist = m5cVar;
                m5cVar.filter_id = i27;
                eVar2.getConnectionsManager().sendRequest(gvdVar, new zi7((Object) eVar2, i27, (Object) ubfVar, (byte) 7));
                break;
            default:
                ((View) this.d).postOnAnimation(new l23(this.c, this.b, (byte) 10));
                break;
        }
    }

    public /* synthetic */ qm7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ qm7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ qm7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
