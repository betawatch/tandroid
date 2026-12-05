// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class icb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ icb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lcb) obj).b();
                break;
            case 1:
                dt3 dt3Var = (dt3) obj;
                dt3Var.c(dt3Var.b);
                dt3Var.c = false;
                break;
            case 2:
                ((rgb) obj).run();
                break;
            case 3:
                il9 il9Var = (il9) obj;
                il9Var.c();
                il9Var.a(true);
                break;
            case 4:
                ((rcb) obj).a(null);
                break;
            case 5:
                ((zdb) obj).K();
                break;
            case 6:
                geb gebVar = (geb) obj;
                ArrayList arrayList3 = gebVar.c;
                if (arrayList3 != null) {
                    gebVar.a.t1 = arrayList3;
                }
                wc8 wc8Var = gebVar.a;
                long j = gebVar.b;
                if (wc8Var.v1 != j || wc8Var.t1 != null) {
                    wc8Var.v1 = j;
                    wc8Var.j1();
                    wc8Var.h1();
                    wc8Var.e1(true);
                    TL_stories.PeerStories peerStories = wc8Var.D0.Q0;
                    mdb mdbVar = wc8Var.M1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = mdbVar.x(j);
                        if (x == null) {
                            x = mdbVar.y(j);
                            z = true;
                        }
                        mdbVar.U(x, z);
                        break;
                    } else {
                        mdbVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 7:
                ((va6) obj).e(true);
                break;
            case 8:
                ((dfb) obj).requestLayout();
                break;
            case 9:
                dgb dgbVar = (dgb) obj;
                ok5 ok5Var = dgbVar.c;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    dgbVar.c = null;
                }
                dgbVar.b(false);
                break;
            case 10:
                bgb bgbVar = (bgb) obj;
                if (bgbVar.w) {
                    bgbVar.F = true;
                    bgbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    bgbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    bgbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    bgbVar.invalidate();
                    break;
                }
                break;
            case 11:
                b61 b61Var = (b61) obj;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                    break;
                }
                break;
            case 12:
                ((chb) ((s9a) obj).n).fullScroll(rt7.N1);
                break;
            case 13:
                ajb ajbVar = (ajb) obj;
                ajbVar.r0.onTouchEvent(pl.S());
                ajbVar.q0.E(pl.S());
                break;
            case 14:
                bjb bjbVar = (bjb) ((jx4) obj).o0;
                bjbVar.u(true);
                bjbVar.B0.setCameraThumb(bjbVar.z());
                break;
            case 15:
                gib gibVar = (gib) obj;
                bjb bjbVar2 = gibVar.c0;
                if (!bjbVar2.R1 && !bjbVar2.Q1 && bjbVar2.C0 != null && bjbVar2.g0 == 0 && bjbVar2.n1 != null) {
                    String M0 = ag6.M0(gibVar.isFrontface() ? 2131744308 : 2131744307, null);
                    ok5 ok5Var2 = bjbVar2.n1;
                    ok5Var2.h = ok5.a(M0, ok5Var2.getTextPaint());
                    bjbVar2.n1.u(M0);
                    bjbVar2.n1.w();
                    kh7.e1().edit().putInt("storysvddualhint", kh7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 16:
                ((bf0) obj).setVisibility(8);
                break;
            case 17:
                ujb ujbVar = ((djb) obj).b;
                try {
                    ijb ijbVar = ujbVar.s;
                    if (ijbVar != null) {
                        if (ujbVar.b) {
                            pl.D2(ijbVar);
                        } else {
                            ujbVar.n.removeView(ijbVar);
                        }
                        ujbVar.s = null;
                        ujbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 18:
                ((ijb) obj).C0.O(true);
                break;
            case 19:
                jmb jmbVar = (jmb) obj;
                int i = jmbVar.a;
                jmbVar.I = null;
                hmb hmbVar = jmbVar.c;
                if (hmbVar != null && hmbVar.getEditField() != null && jmbVar.c.getFieldText() != null) {
                    if (!jmbVar.c.a()) {
                        int selectionStart = jmbVar.c.getEditField().getSelectionStart();
                        int selectionEnd = jmbVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = jmbVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            rx3[] rx3VarArr = z2 ? (rx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, rx3.class) : null;
                            if (rx3VarArr != null && rx3VarArr.length > 0 && tla.D && nic.h(i).p()) {
                                rx3 rx3Var = rx3VarArr[rx3VarArr.length - 1];
                                if (rx3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(rx3Var);
                                    int spanEnd = spanned.getSpanEnd(rx3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        jmbVar.s = true;
                                        jmbVar.b();
                                        jmbVar.W = rx3Var;
                                        jmbVar.c0 = null;
                                        jmbVar.b0 = null;
                                        String str = jmbVar.K;
                                        if (str == null || jmbVar.J != 2 || !str.equals(substring) || jmbVar.y || (arrayList2 = jmbVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = jmbVar.L + 1;
                                            jmbVar.L = i2;
                                            Runnable runnable = jmbVar.N;
                                            if (runnable != null) {
                                                pl.r(runnable);
                                            }
                                            jmbVar.N = new a69((Object) jmbVar, (Object) substring, i2, (byte) 23);
                                            ArrayList arrayList4 = jmbVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                pl.f3(jmbVar.N, 600L);
                                            } else {
                                                jmbVar.N.run();
                                            }
                                        } else {
                                            jmbVar.w = false;
                                            jmbVar.b();
                                            qfb qfbVar = jmbVar.d;
                                            if (qfbVar != null) {
                                                qfbVar.setVisibility(0);
                                                jmbVar.d.invalidate();
                                            }
                                        }
                                        qfb qfbVar2 = jmbVar.d;
                                        if (qfbVar2 != null) {
                                            qfbVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                pm[] pmVarArr = z2 ? (pm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, pm.class) : null;
                                if ((pmVarArr == null || pmVarArr.length == 0) && selectionEnd < 52) {
                                    jmbVar.s = true;
                                    jmbVar.b();
                                    jmbVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = jmbVar.K;
                                    if (str2 == null || jmbVar.J != 1 || !str2.equals(substring2) || jmbVar.y || (arrayList = jmbVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = jmbVar.L + 1;
                                        jmbVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (jmbVar.M == null || Math.abs(currentTimeMillis - jmbVar.O) > 360) {
                                            jmbVar.O = currentTimeMillis;
                                            G0 = pl.G0();
                                        } else {
                                            jmbVar.O = currentTimeMillis;
                                            G0 = jmbVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = jmbVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            sw6.d0(i).O(strArr, false);
                                        }
                                        jmbVar.M = strArr;
                                        Runnable runnable2 = jmbVar.N;
                                        if (runnable2 != null) {
                                            pl.r(runnable2);
                                            jmbVar.N = null;
                                        }
                                        jmbVar.N = new ama((Object) jmbVar, (Object) strArr, (Object) substring2, i3, (byte) 7);
                                        ArrayList arrayList5 = jmbVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            pl.f3(jmbVar.N, 600L);
                                        } else {
                                            jmbVar.N.run();
                                        }
                                    } else {
                                        jmbVar.w = false;
                                        jmbVar.b();
                                        jmbVar.d.setVisibility(0);
                                        jmbVar.a0 = pl.M(10.0f);
                                        jmbVar.d.invalidate();
                                    }
                                    qfb qfbVar3 = jmbVar.d;
                                    if (qfbVar3 != null) {
                                        qfbVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = jmbVar.N;
                            if (runnable3 != null) {
                                pl.r(runnable3);
                                jmbVar.N = null;
                            }
                            jmbVar.s = false;
                            qfb qfbVar4 = jmbVar.d;
                            if (qfbVar4 != null) {
                                qfbVar4.invalidate();
                                break;
                            }
                        } else {
                            jmbVar.s = false;
                            qfb qfbVar5 = jmbVar.d;
                            if (qfbVar5 != null) {
                                qfbVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        jmbVar.s = false;
                        qfb qfbVar6 = jmbVar.d;
                        if (qfbVar6 != null) {
                            qfbVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    jmbVar.s = false;
                    jmbVar.w = true;
                    qfb qfbVar7 = jmbVar.d;
                    if (qfbVar7 != null) {
                        qfbVar7.invalidate();
                        break;
                    }
                }
                break;
            case 20:
                unb unbVar = (unb) obj;
                unbVar.L = null;
                unbVar.b();
                break;
            case 21:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            case 22:
                cpb cpbVar = (cpb) obj;
                tra traVar = cpbVar.V;
                if (traVar != null && cpbVar.b0 != -1) {
                    traVar.a();
                    break;
                }
                break;
            case 23:
                orb orbVar = (orb) obj;
                z17 z17Var = orbVar.b;
                int i4 = nic.t0;
                orbVar.c = i4;
                orbVar.d = pl.c1(kh7.s1(i4).Z3, "auto_lastSelectedDialog", 0L);
                orbVar.e = false;
                orbVar.f = false;
                orbVar.g.clear();
                orbVar.h.b();
                orbVar.i.b();
                orbVar.j.b();
                orbVar.k.b();
                orbVar.l.b();
                try {
                    z17Var.v0(null);
                    ((m17) z17Var.b).a.setQueueTitle(null);
                    break;
                } catch (Throwable unused2) {
                    return;
                }
            case 24:
                rt7.f(((nrb) obj).g.c).k(rt7.i2, 0);
                break;
            case 25:
                pl.G3(((dtb) obj).s0);
                break;
            case 26:
                ytb ytbVar = (ytb) obj;
                ytbVar.C.invalidate();
                ytbVar.R();
                break;
            case 27:
                ((ytb) ((yv3) obj).c).R();
                break;
            case 28:
                ((aub) obj).a();
                break;
            default:
                lub lubVar = (lub) obj;
                lubVar.P = true;
                lubVar.M.onFirstFrameRendered();
                break;
        }
    }
}
